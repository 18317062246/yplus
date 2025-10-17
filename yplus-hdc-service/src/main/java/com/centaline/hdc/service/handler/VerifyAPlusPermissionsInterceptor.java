package com.centaline.hdc.service.handler;


import cn.hutool.extra.spring.SpringUtil;
import com.centaline.hdc.entity.dto.ResultCode;
import com.centaline.hdc.service.service.dubbo.APermissionService;
import org.springframework.aop.MethodBeforeAdvice;

import java.lang.reflect.Method;

public class VerifyAPlusPermissionsInterceptor implements MethodBeforeAdvice {

    private static APermissionService aPermissionService;
    private static Object object = new Object();


    @Override
    public void before(Method method, Object[] args, Object target) throws Throwable {
        VerifyAPlusPermissions declaredMethod = method.getAnnotation(VerifyAPlusPermissions.class);
        if (declaredMethod != null) {
            if (aPermissionService == null) {
                synchronized (object) {
                    aPermissionService = (APermissionService) SpringUtil.getBean(APermissionService.class);
                }
            }
            if (aPermissionService.verifyPermissions(declaredMethod.code()) == false) {
                throw new RuntimeException(ResultCode.APlusUnauthorized.getCode().toString());
            }
        }
    }
}