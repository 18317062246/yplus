package com.centaline.hdc.entity.dto.request.district;

import lombok.Data;

import java.io.Serializable;

/**
 * 根据行政区ID和城市ID查找行政区信息
 * */
@Data
public class GetDistrictByIdRequest implements Serializable {
    /**
     * 行政区ID
     * */
    public Integer districtId;
}
