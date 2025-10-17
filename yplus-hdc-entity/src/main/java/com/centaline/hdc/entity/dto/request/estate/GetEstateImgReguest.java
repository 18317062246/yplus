package com.centaline.hdc.entity.dto.request.estate;


import lombok.Data;

/**
*根据楼盘id获取小区图 栋座图
**/
@Data
public class GetEstateImgReguest {
    /**
     * 楼盘ID
     **/
    public Integer estateId;

    /**
     * 39	FloorImgType	平层图
     * 25	EstateImgType	小区图
     * */
    public Integer imgType;
}