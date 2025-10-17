package com.centaline.hdc.entity.po.building;

import lombok.Data;

import java.io.Serializable;

/**
 *栋座端口映射
 **/
@Data
public class BuildingPeerCompanyEstatePo implements Serializable {
    /**
     * 栋座id
     **/
    public Long buildingID;

    /**
     * 端口枚举项id
     **/
    public Integer enumItemID;

    /**
     * 端口值
     **/
    public String peerEstate;
}