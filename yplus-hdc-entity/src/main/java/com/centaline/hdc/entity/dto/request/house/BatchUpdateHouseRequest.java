package com.centaline.hdc.entity.dto.request.house;

import lombok.Data;

import java.io.Serializable;
import java.math.BigDecimal;
import java.util.List;

/**
*批量修改房间信息
**/
@Data
public class BatchUpdateHouseRequest implements Serializable {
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
     * 房间id 集合
     **/
    public List<Long> houseIds;
    /**
     * 禁止开售
     */
    public Boolean noPublicSale;
    /**
     * 禁止开租
     */
    public Boolean noPublicRent;
}