package com.centaline.hdc.entity.dto.request.gscope;

import com.centaline.hdc.entity.po.baseInfo.GscopePo;
import io.swagger.annotations.ApiModelProperty;
import lombok.Data;

import java.io.Serializable;

/**
*根据城市id更新板块信息
**/
@Data
public class UpdateGscopeRequest implements Serializable {
    /**
     * 板块信息
     **/
    @ApiModelProperty(value = "板块信息", required = true)
    public GscopePo model;
}