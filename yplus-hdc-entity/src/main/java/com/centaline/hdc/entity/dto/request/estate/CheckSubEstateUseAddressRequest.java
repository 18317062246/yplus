package com.centaline.hdc.entity.dto.request.estate;

import lombok.Data;

/**
 * 判断子盘是否使用过该地址
 * */
@Data
public class CheckSubEstateUseAddressRequest {
    /**
     * 楼盘ID
     **/
    public Integer estateID;
    /**
     * 地址ID
     **/
    public Integer addressID;
}
