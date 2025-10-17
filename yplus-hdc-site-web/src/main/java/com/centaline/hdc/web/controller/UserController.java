package com.centaline.hdc.web.controller;

import com.centaline.hdc.dubbo.impl.baseinfo.IAuthorizedUserDubboService;
import com.centaline.hdc.entity.dto.DataResult;
import com.centaline.hdc.entity.dto.request.authorizedUser.AuthorizeUserLoginRequest;
import com.centaline.hdc.utils.ConstantUtils;
import com.centaline.hdc.web.config.AppConfig;
import org.apache.commons.lang3.StringUtils;
import org.apache.dubbo.config.annotation.DubboReference;
import org.springframework.stereotype.Controller;
import org.springframework.web.bind.annotation.*;

import javax.annotation.Resource;
import javax.servlet.http.Cookie;
import javax.servlet.http.HttpServletRequest;
import javax.servlet.http.HttpServletResponse;
import java.util.Arrays;
import java.util.List;

@Controller
@RequestMapping("User")
public class UserController {
    @DubboReference(interfaceClass = IAuthorizedUserDubboService.class, registry = ConstantUtils.DUBBO_HDC)
    private IAuthorizedUserDubboService authorizedUserDubboService;

    @Resource
    private AppConfig appConfig;

    /**
     * 用户登录
     *
     * @return
     */
    @PostMapping("/Login")
    @ResponseBody
    public DataResult<String> UserLogin(@RequestBody AuthorizeUserLoginRequest request, HttpServletResponse response) {
        DataResult<String> result = authorizedUserDubboService.login(request);
        if (result.getResultNo() == 0 && StringUtils.isNotEmpty(result.getResult())) {
            Cookie cookie = new Cookie(ConstantUtils.WEB_TOKEN, result.getResult());
            cookie.setMaxAge(appConfig.getCookieMaxAge());
            cookie.setPath("/");
            cookie.setHttpOnly(true);
            cookie.setSecure(appConfig.isCookieSecure());
            response.addCookie(cookie);
        }
        return result;
    }

    @PostMapping("/logout")
    @ResponseBody
    public DataResult<String> logout(HttpServletRequest request, HttpServletResponse response) {
        DataResult<String> result = new DataResult<String>();
        // 获取配置文件退出登录的URL
        result.setResult(appConfig.getLoginUrl());
        // 获取配置文件需要删除的cookieNames
        List<String> cookieNames = Arrays.asList(appConfig.getCookieName().split(","));
        Cookie[] cookies = request.getCookies();
        if (cookies != null) {
            for (int i = 0; i < cookies.length; i++) {
                if (cookieNames.contains(cookies[i].getName())) {
                    cookies[i].setMaxAge(0);
                    cookies[i].setPath("/");
                    response.addCookie(cookies[i]);
                }
            }
        }
        return result;
    }

}
