package com.centaline.hdc.entity.po.criteria;

import lombok.Data;

import java.io.Serializable;

/**
*板块搜索
**/
@Data
public class GscopeCriteria extends BaseCriteria implements Serializable {
    /**
     * 板块名字匹配
     **/
    public String gscopeNameMatch;

    /**
     * 行政区名字匹配
     **/
    public String districtNameMatch;

    /**
     * 行政区Id
     **/
    public Integer districtID;

    public String orderBySQL = orderBySQL();
    @Override
    public String orderBySQL() {
        return " Sequence ASC ,UpdateTime DESC ";
    }
}