package com.centaline.hdc.entity.dto.request.house;

import lombok.Data;

import java.io.Serializable;

/**
*根据房间id获取图片关联信息
**/
@Data
public class GetHouseTypeImgByIdRequest implements Serializable {
    /**
     * 房间ID
     **/
    public Long houseId;
}