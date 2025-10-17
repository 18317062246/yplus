package com.centaline.hdc.entity.po.criteria;

import lombok.Data;

import java.io.Serializable;

/**
*楼盘和栋座端口值相同的栋座搜索
**/
@Data
public class BuildingByEstatePeerCompanyCriteria extends BaseCriteria implements Serializable {
    /**
     * 楼盘id
     **/
    public Integer estateId;
    /**
     * 端口项id
     **/
    public Integer enumItemId;

    public String orderBySQL=orderBySQL();
    @Override
    public String orderBySQL() {
        return "LEN(BuildingName) asc,[BuildingName] ASC";
    }
}