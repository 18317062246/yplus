package com.centaline.hdc.entity.po.criteria;

import lombok.Data;

import java.io.Serializable;

/**
 * DB 搜索实体
 * */
@Data
public class OfficeZoneCriteria extends BaseCriteria implements Serializable {
    /**
     * 片区名字匹配
     */
    public String officeZoneNameMatch;

    /**
     * 写字楼战区名字匹配
     */
    public String officeDistrictNameMatch;

    /**
     * 城市iD
     */
    public Integer cityID;

    /**
     * 写字楼战区id
     */
    public Integer officeDistrictID;
    /**
     * 写字楼战区id
     */
    public String orderBySQL = orderBySQL();

    @Override
    public String orderBySQL() {
        return " Sequence ASC ,UpdateTime DESC ";
    }
}