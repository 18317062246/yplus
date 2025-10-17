package com.centaline.hdc.entity.po.criteria;

import lombok.Data;

import java.io.Serializable;

/**
 * DB 搜索实体
 * */
@Data
public class BusinessZoneCriteria  extends BaseCriteria implements Serializable {
    /**
     * 片区名字匹配
     */
    public String zoneNameMatch;

    /**
     * 行政区名字匹配
     */
    public String districtNameMatch;

    /**
     * 城市iD
     */
    public Integer cityID;

    /**
     * 行政区id
     */
    public Integer businessDistrictID;
    /**
     * 行政区id
     */
    public String orderBySQL = orderBySQL();
    /**
     * 归属部门
     **/
    public String departmentNameMatch;

    @Override
    public String orderBySQL() {
        return " Sequence ASC ,UpdateTime DESC ";
    }
}