package com.centaline.hdc.entity.dto.request.shopDistrict;

import lombok.Data;

import java.io.Serializable;

/**
 * 检查工商铺战区名称是否存在
 * */
@Data
public class CheckShopDistrictNameRequest implements Serializable {

    /**
     * 工商铺战区名字匹配
     */
    public String shopDistrictName;
}
