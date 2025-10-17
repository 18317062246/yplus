package com.centaline.hdc.entity.dto.request.estate;

import lombok.Data;

import java.io.Serializable;

/**
 * 验证户型图是否被房间使用
 **/
@Data
public class CheckHouseTypeImageUseHouseRequest implements Serializable {
    /**
     * 户型图id
     **/
    public Long houseTypeImgID;
}