package com.centaline.hdc.entity.dto.request.store;

import io.swagger.annotations.ApiModelProperty;
import lombok.Data;

import java.io.Serializable;

/**
*判断街道名是否重复
**/
@Data
public class CheckStreetNameRequest implements Serializable {
    /**
     * 街道名
     **/
    @ApiModelProperty(value = "街道名", required = true)
    public String streetName;

    /**
     * 街道id
     **/
    public Integer streetId;

    /**
     * 城市ID
     **/
    public Integer cityID;
}