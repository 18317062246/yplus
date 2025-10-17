package com.centaline.hdc.entity.po.criteria;

import lombok.Data;

import java.io.Serializable;

/**
 * DB 搜索实体
 * */
@Data
public class ShopZoneCriteria extends BaseCriteria implements Serializable {
    /**
     * 片区名字匹配
     */
    public String shopZoneNameMatch;

    /**
     * 工商铺战区名字匹配
     */
    public String shopDistrictNameMatch;

    /**
     * 城市iD
     */
    public Integer cityID;

    /**
     * 工商铺战区id
     */
    public Integer shopDistrictID;
    /**
     * 工商铺战区id
     */
    public String orderBySQL = orderBySQL();

    @Override
    public String orderBySQL() {
        return " Sequence ASC ,UpdateTime DESC ";
    }
}