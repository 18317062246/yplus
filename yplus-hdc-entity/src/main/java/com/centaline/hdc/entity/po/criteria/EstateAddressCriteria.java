package com.centaline.hdc.entity.po.criteria;

import lombok.Data;

import java.io.Serializable;
import java.util.List;

/**
*楼盘地址搜索条件
**/
@Data
public class EstateAddressCriteria implements Serializable {
    /**
     * 数量
     **/
    public Integer count;

    /**
     * 父盘ID
     **/
    public Integer parentEstateID;

    /**
     * 子盘ID集合
     **/
    public List<Integer> estateIds;
    /**
     * 地址
     **/
    public String address;
}
