package com.centaline.hdc.service.handler;

import org.springframework.aop.support.DefaultPointcutAdvisor;
import org.springframework.aop.support.annotation.AnnotationMatchingPointcut;
import org.springframework.context.annotation.Bean;
import org.springframework.context.annotation.Configuration;

@Configuration
public class VerifyAPlusPermissionsInterceptorConfig {
    @Bean
    public DefaultPointcutAdvisor defaultPointcutAdvisor2() {
        VerifyAPlusPermissionsInterceptor methodVerifyInterceptor = new VerifyAPlusPermissionsInterceptor();
        AnnotationMatchingPointcut pointcut = new AnnotationMatchingPointcut(null, VerifyAPlusPermissions.class);
        // 配置增强类advisor
        DefaultPointcutAdvisor advisor = new DefaultPointcutAdvisor();
        advisor.setPointcut(pointcut);
        advisor.setAdvice(methodVerifyInterceptor);
        return advisor;
    }
}
