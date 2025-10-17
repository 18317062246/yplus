package com.centaline.hdc.web.handler;

import com.centaline.hdc.config.JwtInitProperties;
import com.centaline.hdc.entity.dto.ResultCode;
import com.centaline.hdc.entity.po.baseInfo.AuthorizedUserPo;
import com.centaline.hdc.utils.ConstantUtils;
import com.centaline.hdc.utils.JwtUtils;
import com.centaline.hdc.web.config.AppConfig;
import lombok.ToString;
import lombok.extern.slf4j.Slf4j;
import org.apache.commons.lang3.StringUtils;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.context.annotation.Configuration;
import org.springframework.web.servlet.HandlerInterceptor;

import javax.servlet.http.Cookie;
import javax.servlet.http.HttpServletRequest;
import javax.servlet.http.HttpServletResponse;

@Configuration
@ToString
@Slf4j
public class MyInterceptor implements HandlerInterceptor {

    @Autowired
    private JwtInitProperties properties;
    @Autowired
    private AppConfig appConfig;

    /**
     * 在请求处理之前进行调用（Controller方法调用之前
     */
    @Override
    public boolean preHandle(HttpServletRequest request, HttpServletResponse httpServletResponse, Object o) throws Exception {

        Cookie[] cookies = request.getCookies();
        if (request.getRequestURI().equals("/common/docker-service-status-check"))
        {
            return true;
        }
        if (request.getRequestURI().equals("/") ) {
            httpServletResponse.sendRedirect("/login");
            return false;
        }
        if (request.getRequestURI().equals("/login"))
        {
            return true;
        }
        String token = null;
        //A+ token
        String atoken = request.getHeader(ConstantUtils.A_TOKEN);
        if (cookies != null) {
            for (Cookie cookie : cookies) {
                if (cookie.getName().equals(ConstantUtils.WEB_TOKEN)) {
                    token = cookie.getValue();
                }
                if (StringUtils.isEmpty(atoken)) {
                    if (cookie.getName().equals(ConstantUtils.A_TOKEN)) {
                        atoken = cookie.getValue();
                    }
                }
            }
        }
        log.info("atoken is :{}", StringUtils.isEmpty(atoken) ? "empty" : atoken);
        //判断是否为ajax请求，默认不是（axios请求默认没有x-requested-with属性，已通过axios请求拦截器添加）
        boolean isAjaxRequest = false;
        if(!StringUtils.isBlank(request.getHeader("x-requested-with")) && request.getHeader("x-requested-with").equals("XMLHttpRequest")){
            isAjaxRequest = true;
        }
        //hdc web 和 A+ token为空
        if (StringUtils.isEmpty(token) && StringUtils.isEmpty(atoken)) {
            // 如果是ajax请求则返回json数据，不是则跳转到登录页面
            if(isAjaxRequest){
                /*JSONObject jsonObject = new JSONObject();
                jsonObject.put("message","登录已失效，请刷新页面重新登录");
                httpServletResponse.setCharacterEncoding("UTF-8");
                httpServletResponse.setContentType("application/json; charset=utf-8");
                httpServletResponse.getWriter().append(jsonObject.toJSONString());*/
                throw  new RuntimeException(ResultCode.Fail.getCode().toString(),new Throwable("登录已失效，请刷新页面重新登录"));
            }else {
                httpServletResponse.sendRedirect("/login");
            }

            return false;
        }
        if (!StringUtils.isEmpty(atoken)) {
            if (atoken.startsWith(properties.A_JWT_TOKEN_PREFIX)) {
                return JwtUtils.checkAplusInfo(atoken, properties.A_JWT_TOKEN_PREFIX, properties.A_JWT_SECRET);
            }
        }
        if (!StringUtils.isEmpty(token)) {
            try {
                AuthorizedUserPo infoFromToken = JwtUtils.getInfoFromToken(token, properties.getSecret());
                if (infoFromToken != null) {
                    return true;
                }
            } catch (Exception ex) {

            }
        }
        //未登录自动跳转界面
        httpServletResponse.sendRedirect("/login");
        return false;
    }

    @Override
    public void afterCompletion(HttpServletRequest request, HttpServletResponse response, Object handler, Exception ex) {

    }
}