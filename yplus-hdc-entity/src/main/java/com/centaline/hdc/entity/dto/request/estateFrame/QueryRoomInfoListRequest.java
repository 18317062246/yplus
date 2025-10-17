package com.centaline.hdc.entity.dto.request.estateFrame;

import lombok.Data;

import java.io.Serializable;

@Data
public class QueryRoomInfoListRequest implements Serializable {
    private Integer pageIndex;
    private Integer pageSize;
    private Integer buildingID;
}
