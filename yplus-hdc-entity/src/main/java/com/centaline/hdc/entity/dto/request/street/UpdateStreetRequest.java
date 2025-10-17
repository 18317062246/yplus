package com.centaline.hdc.entity.dto.request.street;

import com.centaline.hdc.entity.po.baseInfo.StreetPo;
import io.swagger.annotations.ApiModelProperty;
import lombok.Data;

import java.io.Serializable;

/**
*更新街道信息
**/
@Data
public class UpdateStreetRequest implements Serializable {
    /**
     * 街道信息
     **/
    @ApiModelProperty(value = "街道信息", required = true)
    public StreetPo model;
}
