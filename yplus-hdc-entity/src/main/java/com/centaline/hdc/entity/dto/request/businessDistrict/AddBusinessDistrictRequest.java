package com.centaline.hdc.entity.dto.request.businessDistrict;

import com.centaline.hdc.entity.po.baseInfo.BusinessDistrictPo;
import lombok.Data;

import java.io.Serializable;

/**
 * 添加业务行政区
 * */
@Data
public class AddBusinessDistrictRequest implements Serializable {
    public BusinessDistrictPo model;
}
