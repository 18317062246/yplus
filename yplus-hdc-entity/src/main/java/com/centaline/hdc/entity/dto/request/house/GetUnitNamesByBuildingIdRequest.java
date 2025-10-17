package com.centaline.hdc.entity.dto.request.house;

import lombok.Data;

import java.io.Serializable;

/**
*根据栋座id获取所有房源单元名
**/
@Data
public class GetUnitNamesByBuildingIdRequest implements Serializable {
    /**
     * 栋座id
     **/
    public Long buildingId;
}