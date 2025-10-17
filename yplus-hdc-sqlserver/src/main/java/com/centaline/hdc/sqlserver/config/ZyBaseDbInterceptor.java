package com.centaline.hdc.sqlserver.config;

import com.baomidou.dynamic.datasource.toolkit.DynamicDataSourceContextHolder;
import com.centaline.hdc.sqlserver.enums.PrintSqlForceType;
import com.centaline.hdc.sqlserver.properties.DbPrintSqlProperties;
import com.github.pagehelper.PageHelper;
import com.centaline.hdc.sqlserver.annotation.PrintSql;
import lombok.AccessLevel;
import lombok.Setter;
import lombok.extern.slf4j.Slf4j;
import lombok.var;
import org.apache.commons.lang3.BooleanUtils;
import org.apache.commons.lang3.ObjectUtils;
import org.apache.commons.lang3.StringUtils;
import org.apache.commons.lang3.time.DateFormatUtils;
import org.apache.ibatis.cache.CacheKey;
import org.apache.ibatis.mapping.BoundSql;
import org.apache.ibatis.mapping.MappedStatement;
import org.apache.ibatis.plugin.*;
import org.apache.ibatis.session.Configuration;
import org.apache.ibatis.session.ResultHandler;
import org.apache.ibatis.session.RowBounds;
import org.springframework.core.annotation.AnnotationUtils;
import org.springframework.util.CollectionUtils;

import java.util.*;
import java.util.concurrent.ConcurrentHashMap;
import java.util.concurrent.Executor;

/**
 * 自定义拦截器，实现打印SQL与执行时间通知的功能。
 *
 * @author xupp 2021-07-14
 */
@Slf4j
@Intercepts({
        @Signature(type = Executor.class, method = "update", args = {MappedStatement.class, Object.class}),
        @Signature(type = Executor.class, method = "query", args = {MappedStatement.class, Object.class, RowBounds.class, ResultHandler.class}),
        @Signature(type = Executor.class, method = "query", args = {MappedStatement.class, Object.class, RowBounds.class, ResultHandler.class, CacheKey.class, BoundSql.class}),
})
public class ZyBaseDbInterceptor implements Interceptor {

    /**
     * 暂存SqlId是否需要打印的判定结果，避免每次都用反射获取，影响性能。
     */
    private final static Map<String, Boolean> IF_NEED_PRINT_SQL_MAP = new ConcurrentHashMap<>();

    /**
     * 暂存SqlId是否需要替换参数的配置。
     */
    private final static Map<String, Boolean> IF_NEED_REPLACE_PARAMS_MAP = new ConcurrentHashMap<>();

    @Setter(AccessLevel.PACKAGE)
    private static DbPrintSqlProperties dbPrintSqlProperties;

    @Setter(AccessLevel.PACKAGE)
    private static Collection<IMyBatisExecutingElapsedReceiver> myBatisExecutingElapsedReceivers;

    @Override
    public Object intercept(final Invocation invocation) throws Throwable {
        var mappedStatement = (MappedStatement) invocation.getArgs()[0];
        Object parameter = null;
        if (invocation.getArgs().length > 1) {
            parameter = invocation.getArgs()[1];
        }
        var sqlId = mappedStatement.getId();
        if (!judgeIfNeedToPrintSql(sqlId)) {
            var start = System.currentTimeMillis();
            var result = invocation.proceed();
            var time = System.currentTimeMillis() - start;
            notifyExecutingElapsedTime(sqlId, time);
            return result;
        }
        var boundSql = mappedStatement.getBoundSql(parameter);
        var configuration = mappedStatement.getConfiguration();
        var start = System.currentTimeMillis();
        var pageString = new StringBuilder();
        var page = PageHelper.getLocalPage();
        if (page == null) {
            pageString.append("关");
        } else {
            var pageNum = page.getPageNum();
            var pageSize = page.getPageSize();
            pageString.append(String.format("%d, %d", pageNum, pageSize));
        }
        var returnValue = invocation.proceed();
        var end = System.currentTimeMillis();
        var time = (end - start);
        var sql = getSql(configuration, boundSql, sqlId, time,
                BooleanUtils.isTrue(IF_NEED_REPLACE_PARAMS_MAP.get(sqlId)),
                pageString.toString());
        notifyExecutingElapsedTime(sqlId, time);
        log.info("[SQL] " + sql);
        return returnValue;
    }

    private static void notifyExecutingElapsedTime(final String sqlId, final long millis) {
        if (CollectionUtils.isEmpty(myBatisExecutingElapsedReceivers)) {
            return;
        }
        for (var receiver : myBatisExecutingElapsedReceivers) {
            receiver.notifyExecutingElapsedTime(sqlId, millis);
        }
    }

    private static boolean judgeIfNeedToPrintSql(final String id) {
        var value = IF_NEED_PRINT_SQL_MAP.get(id);
        if (BooleanUtils.isTrue(value)) {
            return true;
        }
        //false。
        if (value != null) {
            return false;
        }
        //其他情况为不确定，需要执行取具体类的注解的判断过程。
        synchronized (IF_NEED_PRINT_SQL_MAP) {
            //双检。
            value = IF_NEED_PRINT_SQL_MAP.get(id);
            if (BooleanUtils.isTrue(value)) {
                return true;
            }
            if (value != null) {
                return false;
            }
            var splitPoint = id.lastIndexOf(".");
            if (splitPoint == -1) {
                return false;
            }
            var className = id.substring(0, splitPoint);
            var methodName = id.substring(splitPoint + 1);
            if (StringUtils.isAnyBlank(className, methodName)) {
                return false;
            }
            try {
                var clazz = Class.forName(className);
                var printSqlOnType = AnnotationUtils.findAnnotation(clazz, PrintSql.class);
                var methodOptional = Arrays.stream(clazz.getDeclaredMethods()).filter(f -> StringUtils.equals(f.getName(), methodName)).findFirst();
                if (!methodOptional.isPresent()) {
                    return false;
                }
                var printSqlOnMethod = AnnotationUtils.findAnnotation(methodOptional.get(), PrintSql.class);
                var result = dbPrintSqlProperties.getPrintSqlForceType() == PrintSqlForceType.ON ||
                        printSqlOnMethod != null ||
                        printSqlOnType != null;
                var replaceParamsToValue = dbPrintSqlProperties.getReplaceParamsToValue() ||
                        (printSqlOnMethod != null && printSqlOnMethod.replaceParamsToValue()) ||
                        (printSqlOnType != null && printSqlOnType.replaceParamsToValue());
                IF_NEED_PRINT_SQL_MAP.put(id, result);
                if (replaceParamsToValue) {
                    IF_NEED_REPLACE_PARAMS_MAP.put(id, true);
                }
                return result;
            } catch (final Exception ignored) {

            }
        }
        return false;
    }

    private static String getCurrentDynamicDataSourceName() {
        var dataSourceName = DynamicDataSourceContextHolder.getDataSourceLookupKey();
        return StringUtils.defaultIfBlank(dataSourceName, "default");
    }

    private static String getSql(final Configuration configuration,
                                 final BoundSql boundSql,
                                 final String sqlId,
                                 final long time,
                                 final boolean replaceParamsToValue,
                                 final String pageString) {

        return String.format("[数据源: %s] [分页: %s] [Mapper: %s] [耗时: %d ms] %s",
                getCurrentDynamicDataSourceName(),
                pageString,
                sqlId,
                time,
                showSql(configuration, boundSql, replaceParamsToValue));
    }

    private static String getParameterValue(final Object obj) {
        String value;
        if (obj instanceof String) {
            value = "'" + obj.toString() + "'";
        } else if (obj instanceof Date) {
            var date = (Date) obj;
            value = DateFormatUtils.format(date, "yyyy-MM-dd HH:mm:ss");
        } else {
            value = ObjectUtils.defaultIfNull(obj, "").toString();
        }
        return value;
    }

    private static String showSql(final Configuration configuration, final BoundSql boundSql, final boolean replaceParamsToValue) {
        var parameterObject = boundSql.getParameterObject();
        var parameterMappings = boundSql.getParameterMappings();
        var sql = boundSql.getSql().replaceAll("[\\s]+", " ");
        if (parameterMappings.size() > 0 && parameterObject != null) {
            var typeHandlerRegistry = configuration.getTypeHandlerRegistry();
            if (typeHandlerRegistry.hasTypeHandler(parameterObject.getClass())) {
                sql = sql.replaceFirst("\\?", getParameterValue(parameterObject));
            } else if (replaceParamsToValue) {
                var metaObject = configuration.newMetaObject(parameterObject);
                for (var parameterMapping : parameterMappings) {
                    var propertyName = parameterMapping.getProperty();
                    if (metaObject.hasGetter(propertyName)) {
                        var obj = metaObject.getValue(propertyName);
                        sql = sql.replaceFirst("\\?", getParameterValue(obj));
                    } else if (boundSql.hasAdditionalParameter(propertyName)) {
                        var obj = boundSql.getAdditionalParameter(propertyName);
                        sql = sql.replaceFirst("\\?", getParameterValue(obj));
                    }
                }
            }
        }
        return sql;
    }

    @Override
    public Object plugin(final Object target) {
        return Plugin.wrap(target, this);
    }

    @Override
    public void setProperties(final Properties properties) {

    }
}