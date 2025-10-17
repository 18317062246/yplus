package com.centaline.hdc.entity.dto.request.officeDistrict;

import lombok.Data;

import java.io.Serializable;

/**
 * 写字楼战区
 * */
@Data
public class GetAllOfficeDistrictRequest implements Serializable {

    /**
     * 写字楼战区名字
     */
    public String officeDistrictName;
    /**
     * 写字楼战区id
     */
    public Integer officeDistrictID;
    /**
     * 城市ID
     */
    public Integer cityID;
}
