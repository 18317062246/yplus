package com.centaline.hdc.entity.dto.request.businessDistrict;

import lombok.Data;

import java.io.Serializable;

/**
 * 根据id删除业务行政区
 * */
@Data
public class DeleteBusinessDistrictRequest implements Serializable {
    public Integer businessDistrictId;
}
