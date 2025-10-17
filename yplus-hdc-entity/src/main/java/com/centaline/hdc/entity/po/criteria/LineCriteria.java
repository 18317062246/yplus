package com.centaline.hdc.entity.po.criteria;

import lombok.Data;

import java.io.Serializable;

/**
*地铁线数据分页显示
**/
@Data
public class LineCriteria extends BaseCriteria implements Serializable {

    /**
     * 城市id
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
