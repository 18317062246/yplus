package com.centaline.hdc.entity.dto.request.clean;

import lombok.Data;

import java.io.Serializable;

/**
*通过楼盘id获取楼盘详细信息
**/
@Data
public class GetCleanEstateByEstateIDRequest implements Serializable {
    /**
     * 楼盘id
     **/
    public Integer estateId;
}