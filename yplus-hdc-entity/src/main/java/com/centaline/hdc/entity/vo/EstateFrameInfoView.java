package com.centaline.hdc.entity.vo;

import lombok.Data;

import java.io.Serializable;

@Data
public class EstateFrameInfoView implements Serializable {
    public EstateFrameInfoView(Integer _estateID,String _estateName){
        estateID=_estateID;
        estateName=_estateName;
    }

    /**
     * 楼盘id
     */
    private Integer estateID ;

    /**
     * 楼盘编号
     */
    private String estateCode;


    /**
     * 楼盘名称
     */
    private String estateName ;

    /**
     * 行政区
     */
    private String districtName;

    /**
     * 地理片区
     */
    private String businessZoneName;

    /**
     * 板块
     */
    private String gscopeName;


    /**
     * 地址
     */
    private String detailAddress;

    /**
     * 栋座数
     */
    private Integer buildingNum ;

    /**
     * 房间数
     */
    private Integer roomNumber;

    /**
     * 锁定
     */
    private String isLock;

    /**
     * 楼盘图/户型图
     */
    private String estateImgHouseTypeImg;

    /**
     * 竣工年代
     */
    private Long completeYear;
}
