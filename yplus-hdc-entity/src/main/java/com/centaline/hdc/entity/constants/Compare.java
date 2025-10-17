package com.centaline.hdc.entity.constants;

import java.lang.annotation.ElementType;
import java.lang.annotation.Retention;
import java.lang.annotation.RetentionPolicy;
import java.lang.annotation.Target;

/*
 * @Author huzq
 * @Description  字段标记注解
 * @Date 10:34 2022/8/23
 * @Param
 * @return
 **/
@Target(ElementType.FIELD)
@Retention(RetentionPolicy.RUNTIME)
public @interface Compare {

    /**
     * 字段名称
     */
    String value();
    // 配置数据中得字典类型
    String enumName() default "";
    // 时间格式
    String pattern() default "";
}