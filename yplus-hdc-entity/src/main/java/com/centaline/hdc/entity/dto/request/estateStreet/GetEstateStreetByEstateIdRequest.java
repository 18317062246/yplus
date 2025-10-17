package com.centaline.hdc.entity.dto.request.estateStreet;

import lombok.Data;

import java.io.Serializable;

/**
*根据EstateId获取小区街道信息
**/
@Data
public class GetEstateStreetByEstateIdRequest implements Serializable {
    /**
     * 小区Id
     **/
    public Integer estateId;
}
