package com.centaline.hdc.entity.dto.request.district;

import com.centaline.hdc.entity.po.baseInfo.DistrictPo;
import lombok.Data;

import java.io.Serializable;

/**
 * 添加行政区
 * */
@Data
public class AddDistrictRequest implements Serializable {
    public DistrictPo model;
}
