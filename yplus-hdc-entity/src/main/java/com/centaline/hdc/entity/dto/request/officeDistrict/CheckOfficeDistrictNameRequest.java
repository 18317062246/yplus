package com.centaline.hdc.entity.dto.request.officeDistrict;

import lombok.Data;

import java.io.Serializable;

/**
 * 检查写字楼战区名称是否存在
 * */
@Data
public class CheckOfficeDistrictNameRequest implements Serializable {

    /**
     * 写字楼战区名字匹配
     */
    public String officeDistrictName;
}
