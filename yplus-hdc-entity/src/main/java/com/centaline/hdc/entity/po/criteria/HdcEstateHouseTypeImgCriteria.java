package com.centaline.hdc.entity.po.criteria;

import lombok.Data;

import java.io.Serializable;

/**
 *户型图搜索条件
 **/
@Data
public class HdcEstateHouseTypeImgCriteria implements Serializable {

    /**
     * 楼盘ID
     **/
    public Integer estateID;

    /**
     * 户型图名称 模糊匹配
     **/
    public String houseTypeName;
    /**
     * 户型
     **/
    public Integer roomNumber;
}