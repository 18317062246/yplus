package com.centaline.hdc.entity.dto.request.businessDistrict;

import lombok.Data;

import java.io.Serializable;

/**
 * 检查业务行政区名称是否存在
 * */
@Data
public class CheckBusinessDistrictNameRequest implements Serializable {
    /**
     * 片区名字匹配
     */
    public String businessDistrictName;
}
