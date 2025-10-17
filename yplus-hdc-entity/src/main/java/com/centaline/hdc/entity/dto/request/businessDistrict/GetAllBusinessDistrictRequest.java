package com.centaline.hdc.entity.dto.request.businessDistrict;

import lombok.Data;

import java.io.Serializable;

/**
 * 业务行政区
 * */
@Data
public class GetAllBusinessDistrictRequest implements Serializable {

    /**
     * 业务行政区名字
     */
    public String businessDistrictName;
    /**
     * 行政区id
     */
    public Integer businessDistrictID;
    /**
     * 城市ID
     */
    public  Integer cityID;
}
