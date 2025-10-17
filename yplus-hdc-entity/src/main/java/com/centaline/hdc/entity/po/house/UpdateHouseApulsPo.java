package com.centaline.hdc.entity.po.house;

import lombok.Data;

import java.io.Serializable;
import java.math.BigDecimal;

/**
 *修改房间面积信息
 **/
@Data
public class UpdateHouseApulsPo implements Serializable {

    /**
     * 建筑面积
     **/
    public BigDecimal buildingArea;

    /**
     * 实用面积
     **/
    public BigDecimal actualArea;

    /**
     * 室
     **/
    public Integer roomNumber;

    /**
     * 厅
     **/
    public Integer hallNumber;

    /**
     * 卫
     **/
    public Integer toiletNumber;

    /**
     * 朝向
     **/
    public Integer direction;

    /**
     * 阳台
     **/
    public Integer balconyNumber;

    /**
     * 房间id
     **/
    public Long houseId;
}