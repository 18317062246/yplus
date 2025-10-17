package com.centaline.hdc.entity.po.estate;

import lombok.Data;

import java.io.Serializable;

/**
 *楼盘id与行家楼盘对应实体
 **/
@Data
public class EstatePeerCompanyEstatePo implements Serializable {
    /**
     * 楼盘id
     **/
    public Integer estateID;

    /**
     * 行家楼盘名称
     **/
    public Integer enumItemID;

    /**
     * EnumItemID对应name
     **/
    public String itemName;

    /**
     * 行家楼盘
     **/
    public String peerEstate;

    /**
     * 类型 1:行家 2:端口
     **/
    public Integer enumID;

    /// <summary>
    ///
    /// </summary>
    /**
     * EnumID 对应name
     **/
    public String enumDescription;
}