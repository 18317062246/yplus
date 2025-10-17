package com.centaline.hdc.entity.dto.request.shopDistrict;

import lombok.Data;

import java.io.Serializable;

/**
 * 工商铺战区
 * */
@Data
public class GetAllShopDistrictRequest implements Serializable {

    /**
     * 工商铺战区名字
     */
    public String shopDistrictName;
    /**
     * 工商铺战区id
     */
    public Integer shopDistrictID;
    /**
     * 城市ID
     */
    public Integer cityID;
}
