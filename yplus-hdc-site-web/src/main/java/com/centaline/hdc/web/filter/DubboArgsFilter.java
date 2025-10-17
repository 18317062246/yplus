package com.centaline.hdc.web.filter;


import com.alibaba.fastjson.JSONObject;
import com.centaline.hdc.utils.ConstantUtils;
import lombok.extern.slf4j.Slf4j;
import org.apache.commons.lang3.StringUtils;
import com.alibaba.dubbo.common.Constants;
import org.apache.dubbo.common.extension.Activate;
import org.apache.dubbo.rpc.*;
import org.springframework.web.context.request.RequestContextHolder;
import org.springframework.web.context.request.ServletRequestAttributes;

import javax.servlet.http.Cookie;
import javax.servlet.http.HttpServletRequest;
/**
 * 获取用户登录token 给与dubbo服务
 * */
@Slf4j
@Activate(group = {Constants.CONSUMER, Constants.PROVIDER}, order = -30000)
public class DubboArgsFilter implements Filter, Filter.Listener {
    @Override
    public Result invoke(Invoker<?> invoker, Invocation invocation) throws RpcException {
        Object[] objects = invocation.getArguments();
        if(objects!=null){
            log.info("request: " +invoker.getInterface() + "." + invocation.getMethodName()+"\r\n"+JSONObject.toJSON(objects).toString());
        }

        HttpServletRequest request = ((ServletRequestAttributes) RequestContextHolder.getRequestAttributes()).getRequest();
        Cookie[] cookies = request.getCookies();
        String token = null;
        String atoken = null;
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
        if (!StringUtils.isEmpty(atoken)) {
            //A+ token
            RpcContext.getContext().setAttachment(ConstantUtils.ADUBBO_TOKEN, atoken);
        }else
        {
            RpcContext.getContext().setAttachment(ConstantUtils.ADUBBO_TOKEN,  request.getHeader(ConstantUtils.A_TOKEN));
        }
        if (!StringUtils.isEmpty(token)) {
            //hdc token
            RpcContext.getContext().setAttachment(ConstantUtils.WEB_TOKEN, token);
        }else
        {
            RpcContext.getContext().setAttachment(ConstantUtils.WEB_TOKEN,  request.getHeader(ConstantUtils.WEB_TOKEN));
        }
        return invoker.invoke(invocation);
    }

    @Override
    public void onResponse(Result appResponse, Invoker<?> invoker, Invocation invocation) {
        Object object = appResponse.getValue();
        if (object != null) {
            log.info("response: " +invoker.getInterface() + "." + invocation.getMethodName() + "\r\n" + JSONObject.toJSON(object).toString());
        }
    }

    @Override
    public void onError(Throwable t, Invoker<?> invoker, Invocation invocation) {

    }
}