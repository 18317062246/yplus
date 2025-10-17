package com.centaline.hdc.entity.po.criteria;

import lombok.Data;

import java.io.Serializable;

/**
 * DB 搜索实体
 * */
@Data
public class OfficeDistrictCriteria extends BaseCriteria implements Serializable {

    public Integer cityID;
    /**
     * 写字楼片区名字匹配
     */
    public String officeDistrictName;
    /**
     * 写字楼战区id
     */
    public Integer officeDistrictID;
    
    public String orderBySQL = orderBySQL();

    @Override
    public String orderBySQL() {
        return " Sequence ASC ,UpdateTime DESC ";
    }
}