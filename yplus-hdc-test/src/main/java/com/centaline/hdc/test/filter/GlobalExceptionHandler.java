package com.centaline.hdc.test.filter;

import com.centaline.hdc.entity.dto.DataResult;
import com.centaline.hdc.entity.dto.ResultCode;
import lombok.extern.slf4j.Slf4j;
import org.apache.dubbo.rpc.RpcException;
import org.springframework.web.bind.annotation.ControllerAdvice;
import org.springframework.web.bind.annotation.ExceptionHandler;
import org.springframework.web.bind.annotation.ResponseBody;

import javax.servlet.http.HttpServletResponse;

@Slf4j
@ControllerAdvice
public class GlobalExceptionHandler {

    @ResponseBody
    @ExceptionHandler(Exception.class)
    public DataResult<Object> globalException(HttpServletResponse response, Exception ex) {
        if (ex instanceof RpcException) {
            //配合服务端过滤器校验
            if (ex.getMessage().contains(ResultCode.Unauthorized.getMessage())) {
                return DataResult.Fail(ResultCode.Unauthorized.getCode(), ResultCode.Unauthorized.getMessage());
            }
            if (ex.getMessage().contains(ResultCode.TokenIsNull.getMessage())) {
                return DataResult.Fail(ResultCode.TokenIsNull.getCode(), ResultCode.TokenIsNull.getMessage());
            }
        }
        if (ex instanceof RuntimeException) {
            log.info("RuntimeException" + ex.getMessage());
            log.info("错误代码：" + response.getStatus());
            int errCode = 0;
            boolean parseCode=true;
            try {
                errCode = Integer.parseInt(ex.getMessage());
            } catch (Exception exception) {
                parseCode=false;
            }
            if (parseCode) {
                if (ex.getCause() != null) {
                    return DataResult.Fail(errCode, ex.getCause().getMessage(), null);
                } else {
                    ResultCode message = ResultCode.getMsgByCode(errCode);
                    return DataResult.Fail(message, null);
                }
            }
            return DataResult.Fail(ResultCode.Fail.getCode(), ex.getMessage(), null);
        }
        log.info("GlobalExceptionHandler" + ex.getMessage());
        log.info("错误代码：" + response.getStatus());
        return DataResult.Fail(ResultCode.GlobalException, "GlobalExceptionHandler:" + ex.getMessage());
    }
}