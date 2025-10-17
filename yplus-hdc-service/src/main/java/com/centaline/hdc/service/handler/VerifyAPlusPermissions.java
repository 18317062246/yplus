package com.centaline.hdc.service.handler;

import java.lang.annotation.*;

/***
 * 用于验证A+权限
 * */
@Target({  ElementType.METHOD })
@Retention(RetentionPolicy.RUNTIME)
@Documented
public @interface VerifyAPlusPermissions {
    String code() default "";
}