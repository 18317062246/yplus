package com.centaline.hdc.entity.dto.request.street;

import lombok.Data;

import java.io.Serializable;

/**
*根据Id获取街道信息
**/
@Data
public class GetStreetByIdRequest implements Serializable {
    /**
     * 街道Id
     **/
    public Integer streetId;
}