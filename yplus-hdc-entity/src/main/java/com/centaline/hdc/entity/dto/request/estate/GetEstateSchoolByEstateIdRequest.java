package com.centaline.hdc.entity.dto.request.estate;

import lombok.Data;

import java.io.Serializable;

/**
*根据楼盘id获取小区图 栋座图
**/
@Data
public class GetEstateSchoolByEstateIdRequest implements Serializable {
    /**
     * 楼盘ID
     **/
    public Integer estateId;
}