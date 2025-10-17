package com.centaline.hdc.entity.dto.request.district;

import com.centaline.hdc.entity.po.baseInfo.DistrictPo;
import lombok.Data;

import java.io.Serializable;

/**
 * 根据城市Id和行政区ID更新行政区信息
 * */
@Data
public class UpdateDistrictRequest implements Serializable {
    public DistrictPo model;
}
