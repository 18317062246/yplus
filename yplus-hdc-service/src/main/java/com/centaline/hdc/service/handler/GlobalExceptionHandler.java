package com.centaline.hdc.service.handler;

import com.centaline.hdc.entity.dto.DataResult;
import com.centaline.hdc.entity.dto.ResultCode;
import com.centaline.hdc.entity.po.baseInfo.ErrorLogPo;
import com.centaline.hdc.service.service.baseInfo.ErrorLogService;
import lombok.extern.slf4j.Slf4j;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.ControllerAdvice;
import org.springframework.web.bind.annotation.ExceptionHandler;
import org.springframework.web.bind.annotation.ResponseBody;

import javax.servlet.http.HttpServletRequest;
import javax.servlet.http.HttpServletResponse;
import java.io.BufferedReader;
import java.io.IOException;
import java.io.InputStreamReader;

@Slf4j
@ControllerAdvice
public class GlobalExceptionHandler {

    @Autowired
    private ErrorLogService errorLogService;

    @ResponseBody
    @ExceptionHandler(Exception.class)
    public DataResult<Object> globalException(HttpServletResponse response, Exception ex, HttpServletRequest req) {
        try {
            ErrorLogPo po = new ErrorLogPo();
            po.setException(ex.getMessage());
            StringBuilder builder = new StringBuilder();
            for (StackTraceElement info : ex.getStackTrace()) {
                builder.append(info.toString() + "\r\n");
            }
            po.setStacktrace(builder.toString());
            try {
                po.setRequest(json(req));
            } catch (Exception eee) {
                po.setRequest("不可识别" + req.getContentType());
            }
            po.setOperationName(req.getRequestURI());
            errorLogService.addErrorLog(po);
        } catch (Exception ex1) {
            log.info(ex1.getMessage());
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

    public String json(HttpServletRequest request) throws IOException {
        BufferedReader streamReader = null;
        StringBuilder sb = new StringBuilder();
        try {
            streamReader = new BufferedReader(new InputStreamReader(request.getInputStream(), "UTF-8"));

            String inputStr;
            while ((inputStr = streamReader.readLine()) != null) {
                sb.append(inputStr);
            }
        } catch (Exception exception) {

        } finally {
            if (streamReader != null) {
                streamReader.close();
            }
        }
        return sb.toString();
    }
}