package com.centaline.hdc.service.handler;

import com.centaline.hdc.config.JwtInitProperties;
import com.centaline.hdc.entity.dto.ResultCode;
import com.centaline.hdc.service.config.ServiceAppConfig;
import com.centaline.hdc.service.utils.AuthUserUtils;
import com.centaline.hdc.utils.ConstantUtils;
import com.centaline.hdc.service.service.dubbo.JwtAService;
import lombok.ToString;
import lombok.extern.slf4j.Slf4j;
import org.apache.commons.lang3.StringUtils;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.context.annotation.Configuration;
import org.springframework.web.servlet.HandlerInterceptor;

import javax.servlet.http.HttpServletRequest;
import javax.servlet.http.HttpServletResponse;
import java.util.Arrays;
import java.util.List;
import java.util.Locale;

@Configuration
@ToString
@Slf4j
public   class MyInterceptor implements HandlerInterceptor {
    @Autowired
    private JwtInitProperties properties;
    @Autowired
    private ServiceAppConfig serviceAppConfig;
    @Autowired
    private JwtAService jwtAService;
    @Autowired
    private AuthUserUtils authUserUtils;
    //无需验证URL
    private static List<String> returnUrl = Arrays.asList("/authorizeduser/login");

    /**
     * 在请求处理之前进行调用（Controller方法调用之前
     */
    @Override
    public boolean preHandle(HttpServletRequest request, HttpServletResponse httpServletResponse, Object o) throws Exception {
        if (request.getRequestURI().equals("/common/docker-service-status-check"))
        {
            return true;
        }
        //服务端调用使用dubbo rest请求全部拒绝
        return false;
    }

    @Override
    public void afterCompletion(HttpServletRequest request, HttpServletResponse response, Object handler, Exception ex) {

    }

}