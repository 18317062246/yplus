package com.centaline.hdc.entity.dto.request.building;

import lombok.Data;

import java.io.Serializable;

@Data
public class GetBuildingByIDTypeRequest implements Serializable {
    /**
     * 获取id类型 Estate,Building,House
     **/
    public String idType;
}
