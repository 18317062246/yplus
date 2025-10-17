package com.centaline.hdc.service.utils;

import com.centaline.aplus.securitycenter.user.dto.LoginUserRpcDto;
import com.centaline.hdc.config.JwtInitProperties;
import com.centaline.hdc.entity.dto.ResultCode;
import com.centaline.hdc.entity.po.baseInfo.AuthorizedUserPo;
import com.centaline.hdc.service.service.dubbo.JwtAService;
import com.centaline.hdc.utils.ConstantUtils;
import com.centaline.hdc.utils.JwtUtils;
import org.apache.commons.lang3.StringUtils;
import org.apache.dubbo.rpc.RpcContext;
import org.springframework.beans.BeanUtils;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Component;
import org.springframework.util.ObjectUtils;
import org.springframework.web.context.request.RequestContextHolder;
import org.springframework.web.context.request.ServletRequestAttributes;

import javax.servlet.http.Cookie;
import javax.servlet.http.HttpServletRequest;

/*
 * 获取当前用户
 * */
@Component
public class AuthUserUtils {
    @Autowired
    private JwtInitProperties properties;
    @Autowired
    private JwtAService jwtAService;

    public  String getTokenForHeader() {
        ServletRequestAttributes requestAttributes = (ServletRequestAttributes) RequestContextHolder.getRequestAttributes();
        String atoken = null;
        if (requestAttributes != null) {
            HttpServletRequest request = requestAttributes.getRequest();
            atoken = request.getHeader(ConstantUtils.A_TOKEN);
        } else {
            atoken = RpcContext.getContext().getAttachment(ConstantUtils.ADUBBO_TOKEN);
        }
        if (!StringUtils.isEmpty(atoken)) {
            return properties.A_JWT_TOKEN_PREFIX_REPLACE+" "+replaceAPlusToken(atoken);
        }
        //数据为空标识不是从A+登录
        return null;
    }
    /**
     * 获取当前用户信息
     */
    public AuthorizedUserPo getCurrentUserInfo() {
        String token = null;
        String atoken = null;
        ServletRequestAttributes requestAttributes = (ServletRequestAttributes) RequestContextHolder.getRequestAttributes();
        if (requestAttributes != null) {
            HttpServletRequest request = requestAttributes.getRequest();
            token = request.getHeader(ConstantUtils.WEB_TOKEN);
            atoken = request.getHeader(ConstantUtils.A_TOKEN);
            if (StringUtils.isEmpty(token) && StringUtils.isEmpty(atoken)) {
                token = request.getParameter(ConstantUtils.WEB_TOKEN);
            }
            if (StringUtils.isEmpty(token)) {
                Cookie[] cookies = request.getCookies();
                if (cookies != null) {
                    for (Cookie cookie : cookies) {
                        if (cookie.getName().equals(ConstantUtils.WEB_TOKEN)) {
                            token = cookie.getValue();
                        }
                        if (cookie.getName().equals(ConstantUtils.A_TOKEN)) {
                            atoken = cookie.getValue();
                        }
                    }
                }
            }
            if (StringUtils.isEmpty(token)) {
                token = request.getParameter(ConstantUtils.WEB_TOKEN);
            }
        } else {
            token = RpcContext.getContext().getAttachment(ConstantUtils.WEB_TOKEN);
            atoken = RpcContext.getContext().getAttachment(ConstantUtils.ADUBBO_TOKEN);
        }
        if (StringUtils.isEmpty(token) && StringUtils.isEmpty(atoken)) {
            if (StringUtils.isEmpty(token) && StringUtils.isEmpty(atoken)) {
                throw new RuntimeException(ResultCode.TokenIsNull.getCode().toString());
            }
        }
        AuthorizedUserPo infoFromToken = null;
        try {
            if (!StringUtils.isEmpty(atoken)) {
                LoginUserRpcDto loginUser = jwtAService.getUserFromToken(replaceAPlusToken(atoken));
                if (loginUser != null) {
                    infoFromToken = new AuthorizedUserPo();
                    BeanUtils.copyProperties(loginUser,infoFromToken);
                    infoFromToken.setUserNo(loginUser.getEmployeeNo());
                    infoFromToken.setUserName(loginUser.getEmployeeName());
                    if (!ObjectUtils.isEmpty(loginUser.getBusinessType())) {
                        infoFromToken.setBusinessType(loginUser.getBusinessType().getCode());
                    }
                    return infoFromToken;
                }
            }
            if (!StringUtils.isEmpty(token)) {
                infoFromToken = JwtUtils.getInfoFromToken(token, properties.getSecret());
            }
            if (infoFromToken == null) {
                throw new RuntimeException(ResultCode.Unauthorized.getCode().toString());
            }
        } catch (Exception ex) {
            throw new RuntimeException(ResultCode.Unauthorized.getCode().toString());
        }
        return infoFromToken;
    }

    private String replaceAPlusToken(String token)
    {
        if(StringUtils.isEmpty(token))
        {
            return  token;
        }
        return token.replace(properties.A_JWT_TOKEN_PREFIX, "").replace(properties.A_JWT_TOKEN_PREFIX_REPLACE+" ","");
    }
    /**
     * 验证A+用户是否有效
     */
    public boolean checkAplusUserToken(String atoken) {
        try {
            return jwtAService.checkAplusUserToken(replaceAPlusToken(atoken));
        } catch (Exception ex) {
            throw new RuntimeException(ResultCode.Unauthorized.getCode().toString());
        }
    }
    /**
     * 验证HDC用户是否有效
     */
    public boolean checkUserInfo(String token) {
        try {
            if (!StringUtils.isEmpty(token)) {
                AuthorizedUserPo infoFromToken = JwtUtils.getInfoFromToken(token, properties.getSecret());
                if(infoFromToken != null)
                {
                    return true;
                }
                throw new RuntimeException(ResultCode.Unauthorized.getCode().toString());
            }
        } catch (Exception ex) {
            throw new RuntimeException(ResultCode.Unauthorized.getCode().toString());
        }
        throw new RuntimeException(ResultCode.Unauthorized.getCode().toString());
    }

}
