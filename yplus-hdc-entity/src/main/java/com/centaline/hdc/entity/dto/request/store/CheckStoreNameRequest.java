package com.centaline.hdc.entity.dto.request.store;

import io.swagger.annotations.ApiModelProperty;
import lombok.Data;

import java.io.Serializable;

/**
*判断门店名是否重复
**/
@Data
public class CheckStoreNameRequest implements Serializable {
    /**
     * 门店名
     **/
    @ApiModelProperty(value = "门店名", required = true)
    public String storeName;

    /**
     * 门店id
     **/
    public Integer storeId;

    /**
     * 城市ID
     **/
    public Integer cityID;
}