package com.centaline.hdc.entity.po.baseInfo;

import lombok.Data;

import java.io.Serializable;

/**
 * 错误日志
 * */
@Data
public class ErrorLogPo implements Serializable {
    public String operationName;
    public String request;
    public String exception;
    public String stacktrace;
    public String clientIP;
    public String machineName;
    public String cityCode;
}
