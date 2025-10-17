package com.centaline.hdc.service.handler;

import cn.hutool.extra.spring.SpringUtil;
import com.alibaba.dubbo.common.Constants;
import com.alibaba.fastjson.JSON;
import com.centaline.hdc.config.JwtInitProperties;
import com.centaline.hdc.entity.dto.ResultCode;
import com.centaline.hdc.entity.po.baseInfo.AuthorizedUserPo;
import com.centaline.hdc.entity.po.baseInfo.ErrorLogPo;
import com.centaline.hdc.entity.po.baseInfo.InterfaceVisitPo;
import com.centaline.hdc.service.config.ServiceAppConfig;
import com.centaline.hdc.service.service.baseInfo.ErrorLogService;
import com.centaline.hdc.service.utils.AuthUserUtils;
import com.centaline.hdc.utils.ConstantUtils;
import lombok.extern.slf4j.Slf4j;
import org.apache.commons.lang3.StringUtils;
import org.apache.dubbo.common.extension.Activate;
import org.apache.dubbo.rpc.*;
import org.apache.dubbo.rpc.service.GenericService;

import java.util.Arrays;
import java.util.List;

/**
 * 获取用户登录token 给与dubbo服务
 * */
@Slf4j
@Activate(group = {Constants.PROVIDER}, order = -30000)
public class DubboArgsFilter implements Filter {
    /**
     * 无需验证URL
     */
    private static List<String> returnUrl = Arrays.asList("IAuthorizedUserDubboService.login");
    private static JwtInitProperties jwtInitProperties;
    private static ServiceAppConfig serviceAppConfig;
    private static ErrorLogService errorLogService;
    private static AuthUserUtils authUserUtils;


    private static Object object = new Object();

    @Override
    public Result invoke(Invoker<?> invoker, Invocation invocation) throws RpcException {
        if (jwtInitProperties == null) {
            synchronized (object) {
                jwtInitProperties = (JwtInitProperties) SpringUtil.getBean(JwtInitProperties.class);
            }
        }
        if (serviceAppConfig == null) {
            synchronized (object) {
                serviceAppConfig = (ServiceAppConfig) SpringUtil.getBean(ServiceAppConfig.class);
            }
        }
        if (errorLogService == null) {
            synchronized (object) {
                errorLogService = (ErrorLogService) SpringUtil.getBean(ErrorLogService.class);
            }
        }
        if (authUserUtils == null) {
            synchronized (object) {
                authUserUtils = (AuthUserUtils) SpringUtil.getBean(AuthUserUtils.class);
            }
        }
        String serviceInterface = invoker.getUrl().getServiceInterface();
        String methodName = invocation.getMethodName();
        RpcContext rpcContext = RpcContext.getContext();
        //A+
        String atoken = rpcContext.getAttachment(ConstantUtils.ADUBBO_TOKEN);
        //hdc
        String token = rpcContext.getAttachment(ConstantUtils.WEB_TOKEN);
        //A+ dubbo 调用 无需验证
        if (serviceInterface.contains("IHdcDubboService")
                || serviceInterface.contains("IHdcThirdDubboService")) {
            return invokerHandler(invoker.invoke(invocation), invoker, invocation);
        }
        try {
            log.info("DubboArgsFikter atoken ： " + atoken);
            //无需验证URL 登录方法
            for (String str : returnUrl) {
                if ((serviceInterface + "." + methodName).contains(str)) {
                    return invokerHandler(invoker.invoke(invocation), invoker, invocation);
                }
            }
            //A+验证
            if (!StringUtils.isEmpty(atoken) && atoken.startsWith(jwtInitProperties.A_JWT_TOKEN_PREFIX)) {
                log.info("A+ token:" + atoken);
                if (authUserUtils.checkAplusUserToken(atoken)) {
                    return invokerHandler(invoker.invoke(invocation), invoker, invocation);
                }
            }
            //本项目验证
            if (!StringUtils.isEmpty(token)) {
                if (authUserUtils.checkUserInfo(token)) {
                    return invokerHandler(invoker.invoke(invocation), invoker, invocation);
                }
            }
            //其他都异常处理
            throw new RpcException(ResultCode.TokenIsNull.getMessage());
        } catch (Exception ex) {
            throw ex;
        }
    }

    private Result invokerHandler(Result result, Invoker<?> invoker, Invocation invocation) {
        try {
            InterfaceVisitPo visitPo = new InterfaceVisitPo();
            String serviceInterface = invoker.getUrl().getServiceInterface();
            String methodName = invocation.getMethodName();
            visitPo.setFullName(serviceInterface);
            visitPo.setMethodName(methodName);
            try {
                visitPo.setRequest(JSON.toJSONString(invocation.getArguments()));
                AuthorizedUserPo userInfo = null;
                //非a+直接调用
                if (!(serviceInterface.contains("IHdcDubboService") ||
                        serviceInterface.contains("IHdcThirdDubboService") || methodName.equals("login"))) {
                    userInfo = authUserUtils.getCurrentUserInfo();
                }
                if (userInfo != null) {
                    visitPo.setCreateUserNo(userInfo.getUserNo());
                    visitPo.setCreateUserName(userInfo.getUserName());
                }
                if (result.getValue() == null) {
                    visitPo.setMessage(result.getException().toString());
                    visitPo.setStatus("500");
                } else {
                    visitPo.setStatus("200");
                    try {
                        visitPo.setResponse(JSON.toJSONString(result.getValue()));
                    } catch (Exception ex) {
                        visitPo.setResponse(result.getValue().toString());
                    }
                }
            } catch (Exception ex) {
                visitPo.setResponse(ex.getMessage());
                log.error("visitPoInitError：" + ex.getMessage());
            }
            try {
                errorLogService.addInterfaceVisit(visitPo);
            } catch (Exception ex) {
                log.error("addInterfaceVisit" + ex.getMessage());
            }
            if (result.hasException() && GenericService.class != invoker.getInterface()) {
                //记录错误日志
                Throwable exception = result.getException();
                ErrorLogPo po = new ErrorLogPo();
                po.setException(exception.getMessage());
                StringBuilder builder = new StringBuilder();
                for (StackTraceElement info : exception.getStackTrace()) {
                    builder.append(info.toString() + "\r\n");
                }
                po.setStacktrace(builder.toString());
                try {
                    po.setRequest(JSON.toJSONString(invocation.getArguments()));
                } catch (Exception eee) {
                    po.setRequest("不可识别");
                }
                po.setOperationName(serviceInterface + "." + methodName);
                try {
                    //正常返回的验证异常不纪录
                    Integer.parseInt(po.getException());
                } catch (Exception ex2) {
                    errorLogService.addErrorLog(po);
                }
            }
        } catch (Exception ex1) {
            log.error("addErrorLog" + ex1.getMessage());
        }
        return result;
    }
}