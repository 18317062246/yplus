package com.centaline.hdc.entity.dto.response.clean;

import lombok.Data;

import java.io.Serializable;

/**
*导入数据操作类型返回值Dto定义
**/
@Data
public class OperateResult implements Serializable {
    /**
     * 操作结果
     **/
    public Boolean result;

    /**
     * 失败原因
     **/
    public String faildReason;
}
