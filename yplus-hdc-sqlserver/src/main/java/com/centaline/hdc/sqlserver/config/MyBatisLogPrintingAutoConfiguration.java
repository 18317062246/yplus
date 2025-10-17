package com.centaline.hdc.sqlserver.config;

import com.centaline.hdc.sqlserver.properties.DbPrintSqlProperties;
import com.github.pagehelper.autoconfigure.PageHelperAutoConfiguration;
import org.apache.ibatis.session.SqlSessionFactory;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.boot.autoconfigure.AutoConfigureAfter;
import org.springframework.boot.autoconfigure.condition.ConditionalOnBean;
import org.springframework.boot.context.properties.EnableConfigurationProperties;
import org.springframework.context.ConfigurableApplicationContext;
import org.springframework.context.annotation.Configuration;

import javax.annotation.PostConstruct;
import java.util.List;

@Configuration
@ConditionalOnBean(SqlSessionFactory.class)
@EnableConfigurationProperties(DbPrintSqlProperties.class)
@AutoConfigureAfter(PageHelperAutoConfiguration.class)
public class MyBatisLogPrintingAutoConfiguration {
    @Autowired
    private DbPrintSqlProperties dbPrintSqlProperties;

    @Autowired
    private List<SqlSessionFactory> sqlSessionFactoryList;

    @Autowired
    private ConfigurableApplicationContext applicationContext;

    @PostConstruct
    public void addPageInterceptor() {
        return;
//        if (dbPrintSqlProperties.getPrintSqlForceType() == PrintSqlForceType.OFF) {
//            return;
//        }
      /*  ZyBaseDbInterceptor.setDbPrintSqlProperties(dbPrintSqlProperties);
        var receivers = applicationContext.getBeansOfType(IMyBatisExecutingElapsedReceiver.class).values();
        ZyBaseDbInterceptor.setMyBatisExecutingElapsedReceivers(receivers);
        var interceptor = new ZyBaseDbInterceptor();
        for (SqlSessionFactory sqlSessionFactory : sqlSessionFactoryList) {
            sqlSessionFactory.getConfiguration().addInterceptor(interceptor);
        }*/
    }
}
