package com.centaline.hdc.entity.dto.request.house;

import lombok.Data;

import java.io.Serializable;
import java.util.List;

/**
*房间列表集合
**/
@Data
public class SearchHouseListRequest implements Serializable {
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
}
