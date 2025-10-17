package com.centaline.hdc.web.handler;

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
            if(ex.getMessage().contains(ResultCode.Unauthorized.getMessage()))
            {
                return DataResult.Fail(ResultCode.Unauthorized.getCode(), ResultCode.Unauthorized.getMessage());
            }
            if(ex.getMessage().contains(ResultCode.TokenIsNull.getMessage()))
            {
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
                    /**
                     * 自定义异常
                     * Throwable throwable = new Throwable("导入楼盘数据为空");
                     * throw new RuntimeException(ResultCode.Fail.getCode().toString(), throwable);
                     */
                    return DataResult.Fail(errCode, ex.getCause().getMessage(), null);
                } else {
                    /**
                     * 通用异常
                     * throw new RuntimeException(ResultCode.ParameterVerificationFailed.getCode().toString());
                     */
                    ResultCode message = ResultCode.getMsgByCode(errCode);
                    return DataResult.Fail(message, null);
                }
            }

            /**
             * 系统运行异常
             *  by zero NULL 等
             */
            String errorMessage=ex.getMessage();
            if(ex!=null && ex.getMessage().contains("java.lang.Throwable:"))
            {
                errorMessage=errorMessage.replace("java.lang.Throwable:","");
            }
            return DataResult.Fail(ResultCode.Fail.getCode(),errorMessage, null);
        }
        log.info("GlobalExceptionHandler" + ex.getMessage());
        log.info("错误代码：" + response.getStatus());
        return DataResult.Fail(ResultCode.GlobalException, "GlobalExceptionHandler:" + ex.getMessage());
    }
}