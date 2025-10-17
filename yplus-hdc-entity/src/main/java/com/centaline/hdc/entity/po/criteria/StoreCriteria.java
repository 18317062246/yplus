package com.centaline.hdc.entity.po.criteria;

import lombok.Data;

import java.io.Serializable;

/**
*门店搜索
**/
@Data
public class StoreCriteria extends BaseCriteria implements Serializable{
        /**
     * 门店名字模糊匹配
     **/
    public String storeNameMatch;

    /**
     * 板块名字匹配
     **/
    public String gscopeNameMatch;

    /**
     * 行政区名字匹配
     **/
    public String districtNameMatch;

    /**
     * 城市ID
     **/
    public Integer cityId;

    /**
     * 排序
     **/
    public String orderBySQL = orderBySQL();

    @Override
    public String orderBySQL() {
        return " Sequence ASC ,UpdateTime DESC ";
    }
}