package com.centaline.hdc.entity.dto.request.estate;

import lombok.Data;

import java.io.Serializable;

/**
 * 获取楼盘优势
 **/
@Data
public class GetEstateAdvantageRequest implements Serializable {
    /**
     * 楼盘ID
     **/
    public Integer estateId;
}
