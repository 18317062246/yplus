package com.centaline.hdc.entity.dto.request.district;

import lombok.Data;

import java.io.Serializable;

/**
 * 根据行政区ID删除行政区信息
 * */
@Data
public class DeleteDistrictByIdRequest implements Serializable {
    public Integer districtId;
}
