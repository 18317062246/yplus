package com.centaline.hdc.entity.po.house;

import lombok.Data;

import java.io.Serializable;

/**
* 户型图实体
**/
@Data
public class HouseTypeAPlusImgPo implements Serializable {
    /**
     * 户型图id
     **/
    public Long houseTypeImgID;

    /**
     * 楼盘id
     **/
    public String aPlusHouseTypeImgKeyID;
}