package com.centaline.hdc.entity.dto.request.street;

import com.centaline.hdc.entity.po.baseInfo.StreetPo;
import io.swagger.annotations.ApiModelProperty;
import lombok.Data;

import java.io.Serializable;

/**
*添加街道
**/
@Data
public class AddStreetRequest implements Serializable {
    /**
     * 街道信息
     **/
    @ApiModelProperty(value = "街道信息", required = true)
    public StreetPo model;
}
