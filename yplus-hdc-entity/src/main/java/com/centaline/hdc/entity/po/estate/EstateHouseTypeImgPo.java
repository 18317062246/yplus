package com.centaline.hdc.entity.po.estate;

import lombok.Data;

import java.io.Serializable;

/**
 *查看关联户型图
 **/
@Data
public class EstateHouseTypeImgPo implements Serializable {
    /**
     * 户型图id
     **/
    public Integer houseTypeImgID;
    /**
     * 房间id
     **/
    public Long houseID;
    /**
     * 图片路径
     **/
    public String imgPath;
}