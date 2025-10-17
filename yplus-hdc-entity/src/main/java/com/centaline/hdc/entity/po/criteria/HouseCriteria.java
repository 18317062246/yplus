package com.centaline.hdc.entity.po.criteria;

import lombok.Data;

import java.io.Serializable;
import java.util.List;

/**
*房间列表分页查询
**/
@Data
public class HouseCriteria extends BaseCriteria implements Serializable {

    /**
     * 栋座id
     **/
    public Long buildingID;

    /**
     * 楼盘id
     **/
    public Integer estateID;

    /**
     * 楼盘id集合
     **/
    public List<Integer> includedEstateId;

    /**
     * 房间id 集合
     **/
    public List<Long> includedHouseId;

    /**
     * 房间号
     **/
    public String roomNo;
    public String orderBySQL=orderBySQL();

    @Override
    public String orderBySQL() {
        return  "RoomNo ASC";
    }
}