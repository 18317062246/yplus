package com.centaline.hdc.entity.dto.request.building;

import lombok.Data;

import java.io.Serializable;

@Data
public class GetBuildingByIdRequest implements Serializable {
    /**
     * 栋座ID
     **/
    public Long buildingId;
}