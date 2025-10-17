package com.centaline.hdc.entity.po.criteria;

import lombok.Data;

import java.io.Serializable;

/**
 *房源搜索条件
 **/
@Data
public class HouseByThirdCriteria extends  BaseCriteria implements Serializable {

    @Override
    public String orderBySQL() {
        return " RoomNo ASC ";
    }

    /**
     * 房源code
     **/
    public String houseCode;
    /**
     * 楼盘名
     **/
    public String estateName;
    /**
     * 栋座名
     **/
    public String buildingName;
    /**
     * 房间号
     **/
    public String roomNo;
    /**
     * 房间号
     **/
    public String orderBySQL = orderBySQL();
}