package com.centaline.hdc.entity.dto.request.house;

import lombok.Data;

import java.io.Serializable;

/**
 * 根据栋座获取简单的房间信息
 **/
@Data
public class GetAllSimpleHouseByBuildingIdRequest implements Serializable {
    /**
     * 栋座id
     **/
    public Long buildingID;
}
