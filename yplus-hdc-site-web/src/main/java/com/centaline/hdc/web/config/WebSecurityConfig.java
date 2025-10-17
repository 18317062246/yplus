package com.centaline.hdc.web.config;

import com.centaline.hdc.web.handler.MyInterceptor;
import org.springframework.context.annotation.Bean;
import org.springframework.context.annotation.Configuration;
import org.springframework.web.servlet.config.annotation.InterceptorRegistry;
import org.springframework.web.servlet.config.annotation.ViewControllerRegistry;
import org.springframework.web.servlet.config.annotation.WebMvcConfigurer;

@Configuration
public class WebSecurityConfig implements WebMvcConfigurer {
    @Bean
    public MyInterceptor getSessionInterceptor()
    {
        return new MyInterceptor();
    }

    @Override
    public void addInterceptors(InterceptorRegistry registry) {
        //addPathPattern后跟拦截地址，excludePathPatterns后跟排除拦截地址
        registry.addInterceptor(getSessionInterceptor())
                .addPathPatterns("/**")
                //登录页面
                .excludePathPatterns("/login")
                .excludePathPatterns("/User/Login")
                .excludePathPatterns("/error")
                .excludePathPatterns("/static/**")
                .excludePathPatterns("/**/favicon.ico")
                .excludePathPatterns("/error");
    }
    @Override
    public void addViewControllers(ViewControllerRegistry reg) {
    }
}
