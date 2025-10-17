package com.centaline.hdc.entity.dto.request.estate;

import lombok.Data;

import java.io.Serializable;

/**
 *根据楼盘id 获取楼盘信息
 **/
@Data
public class GetEstateByIdRequest implements Serializable {
    /**
     * 楼盘ID
     **/
    public Integer estateId;
    /**
     * 是否包含栋座学校
     **/
    public Boolean containsBuildingSchool;
}
