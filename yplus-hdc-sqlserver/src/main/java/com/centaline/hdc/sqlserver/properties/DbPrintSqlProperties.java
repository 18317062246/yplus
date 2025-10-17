package com.centaline.hdc.sqlserver.properties;


import com.centaline.hdc.sqlserver.config.Consts;
import com.centaline.hdc.sqlserver.enums.PrintSqlForceType;
import lombok.Data;
import org.apache.commons.lang3.BooleanUtils;
import org.apache.commons.lang3.StringUtils;
import org.springframework.beans.factory.InitializingBean;
import org.springframework.boot.context.properties.ConfigurationProperties;
import org.springframework.stereotype.Component;

/**
 * 数据库支持配置项。
 *
 * @author xupp 2021-07-14
 */
@Data
@ConfigurationProperties(prefix = Consts.PROPERTY_PREFIX + "db.print-sql")
@Component
public class DbPrintSqlProperties implements InitializingBean {

    /**
     * 日志打印强制模式。
     */
    private String force;

    /**
     * 是否转换参数到具体的值。
     */
    private Boolean replaceParamsToValue;

    /**
     * 日志打印强制模式枚举型。
     */
    private PrintSqlForceType printSqlForceType;

    @Override
    public void afterPropertiesSet() throws Exception {
        if (StringUtils.isBlank(force)) {
            printSqlForceType = PrintSqlForceType.DEFAULT;
        } else {
            printSqlForceType = PrintSqlForceType.fromString(force);
        }
        replaceParamsToValue = BooleanUtils.isTrue(replaceParamsToValue);
    }
}