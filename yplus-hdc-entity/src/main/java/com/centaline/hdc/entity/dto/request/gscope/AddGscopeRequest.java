package com.centaline.hdc.entity.dto.request.gscope;

import com.centaline.hdc.entity.po.baseInfo.GscopePo;
import io.swagger.annotations.ApiModelProperty;
import lombok.Data;

import java.io.Serializable;

/**
*添加板块
**/
@Data
public class AddGscopeRequest implements Serializable {
    /**
     * 板块信息
     **/
    @ApiModelProperty(value = "板块信息", required = true)
    public GscopePo model;
}