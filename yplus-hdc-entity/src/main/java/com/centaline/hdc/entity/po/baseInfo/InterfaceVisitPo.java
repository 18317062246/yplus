package com.centaline.hdc.entity.po.baseInfo;

import lombok.Data;

import java.io.Serializable;

/**
 * 请求日志
 * */
@Data
public class InterfaceVisitPo  implements Serializable {
    public String  fullName;
    public String  request;
    public String  response;
    public String  methodName;
    public String  executeTime;
    public String  status;
    public String  message;
    public String  clientIP;
    public String  machineName;
    public String  cityCode;
    public String  createUserNo;
    public String  createUserName;
}
