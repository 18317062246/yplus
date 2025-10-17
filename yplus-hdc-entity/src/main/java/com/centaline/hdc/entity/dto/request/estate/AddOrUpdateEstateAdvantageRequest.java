package com.centaline.hdc.entity.dto.request.estate;

import lombok.Data;

import java.io.Serializable;

/**
 * 添加修改楼盘优势
 **/
@Data
public class AddOrUpdateEstateAdvantageRequest implements Serializable {
    /**
     * 楼盘ID
     **/
    public Integer estateId;
    /**
     * 楼盘优势
     **/
    public String estateAdvantage;
}
