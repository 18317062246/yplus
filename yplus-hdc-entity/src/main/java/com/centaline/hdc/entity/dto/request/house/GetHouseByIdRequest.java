package com.centaline.hdc.entity.dto.request.house;

import lombok.Data;

import java.io.Serializable;

/**
*根据房间id 获取房间信息
**/
@Data
public class GetHouseByIdRequest implements Serializable {
    /**
     * 栋座ID
     **/
    public Long houseId;
}