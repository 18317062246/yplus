package com.centaline.hdc.sqlserver.annotation;


import java.lang.annotation.*;

/**
 * 添加本注解的DAO层类或方法，将在SQL语句运行完毕后打印SQL运行日志。
 *
 * @author xupp 2021-07-14
 */
@Inherited
@Target({ElementType.TYPE, ElementType.METHOD})
@Retention(RetentionPolicy.RUNTIME)
public @interface PrintSql {

    /**
     * 是否转换参数到具体的值。
     *
     * @return groupId
     */
    boolean replaceParamsToValue() default false;

}
