package com.centaline.hdc.entity.po.criteria;

import lombok.Data;

import java.io.Serializable;

/**
 * DB 搜索实体
 * */
@Data
public class BusinessDistrictCriteria extends BaseCriteria implements Serializable {

    public Integer cityID;
    /**
     * 片区名字匹配
     */
    public String businessDistrictName;
    /**
     * 行政区id
     */
    public Integer businessDistrictID;
    /**
     * 行政区id
     */
    public String orderBySQL = orderBySQL();

    @Override
    public String orderBySQL() {
        return " Sequence ASC ,UpdateTime DESC ";
    }
}