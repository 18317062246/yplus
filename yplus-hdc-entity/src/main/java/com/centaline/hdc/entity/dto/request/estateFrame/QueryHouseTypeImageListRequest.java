package com.centaline.hdc.entity.dto.request.estateFrame;

import lombok.Data;

import java.io.Serializable;

@Data
public class QueryHouseTypeImageListRequest implements Serializable {
    public Integer estateId;

    private String houseTypeName;

    private String roomtype;
}
