package com.centaline.hdc.entity.po.operationLog;

import com.fasterxml.jackson.annotation.JsonFormat;
import com.centaline.hdc.entity.constants.JwtConstants;
import lombok.Data;
import org.springframework.format.annotation.DateTimeFormat;

import java.io.Serializable;
import java.util.Date;

/**
 * 操作日志实体
 * */
@Data
public class OperationLogPo implements Serializable {
    /**
     * 操作日志id
     * */
    public Long operationID;

    /**
     * 功能模块id
     * */
    public Integer moduleType;

    /**
     * 功能模块名
     * */
    public String moduleTypeDesc;

    /**
     * 操作项id
     * */
    public Integer operationItem;

    /**
     * 操作项名
     * */
    public String operationItemDesc;

    /**
     * 操作类型
     * */
    public Integer operationType;

    /**
     * 操作类型名
     * */
    public String operationTypeDesc;

    /**
     * 操作日志正文
     * */
    public String operationContent;

    /**
     * 操作用户
     * */
    public String createUser;

    /**
     * 操作日期
     * */
    @DateTimeFormat(pattern = JwtConstants.DATE_TIME_FORMAT)
    @JsonFormat(pattern = JwtConstants.DATE_TIME_FORMAT)
    public Date createTime;
}
