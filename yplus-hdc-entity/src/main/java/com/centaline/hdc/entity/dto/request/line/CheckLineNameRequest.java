package com.centaline.hdc.entity.dto.request.line;

import io.swagger.annotations.ApiModelProperty;
import lombok.Data;

import java.io.Serializable;

/**
*检查地铁线名字是否存在
**/
@Data
public class CheckLineNameRequest implements Serializable {

    /**
     * 地铁线名
     **/
    @ApiModelProperty(value = "地铁线名", required = true)
    public String lineName;

    /**
     * 地铁线id
     **/
    public Integer lineId;

    /**
     * 城市ID
     */
    public Integer cityId;
}
