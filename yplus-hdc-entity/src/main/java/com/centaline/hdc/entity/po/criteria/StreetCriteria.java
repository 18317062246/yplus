package com.centaline.hdc.entity.po.criteria;

import lombok.Data;

import java.io.Serializable;

@Data
public class StreetCriteria extends BaseCriteria implements Serializable {
    public Integer streetID;
    public Integer cityID;
    public Integer districtID;
    public Integer gscopeID;
    /**
     * 名称
     **/
    public String streetName;
    /**
     * 全拼音
     **/
    public String streetNameFullPY;

    public String orderBySQL = orderBySQL();
    @Override
    public String orderBySQL() {
        return " Sequence ASC ,UpdateTime DESC ";
    }
}