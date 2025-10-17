package com.centaline.hdc.entity.dto.request.businessDistrict;

import com.centaline.hdc.entity.po.baseInfo.BusinessDistrictPo;
import lombok.Data;

import java.io.Serializable;

/**
 * 更新业务行政区
 * */
@Data
public class UpdateBusinessDistrictRequest implements Serializable {
    public BusinessDistrictPo model;
}
