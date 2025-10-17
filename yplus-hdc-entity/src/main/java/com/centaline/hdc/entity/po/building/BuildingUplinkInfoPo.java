package com.centaline.hdc.entity.po.building;

import com.centaline.hdc.entity.constants.Compare;
import lombok.Data;

import java.io.Serializable;
import java.math.BigDecimal;

/**
*栋座表附加工商写字楼信息
**/
@Data
public class BuildingUplinkInfoPo implements Serializable {
    public Long buildingID;
    /**
     * 最低楼层
     */
    public Integer lowestMappingFloorID;
    /**
     * 最高楼层
     */
    public Integer highestMappingFloorID;
    /**
     * 物业等级
     **/
    public Integer propertyLevel;
    /**
     * 标准层高
     **/
    public BigDecimal floorHight;
    /**
     * 标准层面积
     **/
    public BigDecimal floorArea;

    /**
     * 实用率
     **/
    public BigDecimal areaNetRate;

    /**
     * 大厦布局
     **/
    public String layout;
    /**
     * 外墙
     **/
    public String wallOut;
    /**
     * 电梯品牌
     **/
    public String elevatorBrand;
    /**
     * 空调计费方式
     **/
    public String airConditioning;
    /**
     * 空调费
     **/
    public String airFeeDesc;
    /**
     * 网络
     **/
    public String network;
    /**
     * 可注册公司
     **/
    public Boolean isRegisterCompany;
    /**
     * 知名公司
     **/
    public String wellKnownCompany;
    /**
     * 注册地址
     **/
    public String registerAddress;
    /**
     * 电梯总数量
     **/
    public String elevatorTotal;
    /**
     * 停车位
     **/
    public String parking;
    /**
     * 房企名称
     **/
    public String developer;
    /**
     * 物业公司
     **/
    public String propertyCompany;
    /**
     * 地址
     **/
    @Compare("栋座地址")
    public String address;
    /**
     * 停车费
     **/
    public String parkingFee;
    /**
     * 基础设施
     **/
    public String infrastructure;
    /**
     * 配套设施
     **/
    public String supportingFacilities;

    /**
     * 安防系统
     **/
    public String securitySystems;
    /**
     * 安防系统
     **/
    public String propertyCompanyTel;
    /**
     * 销售公司
     **/
    public String saleCompany;
    /**
     * 销售电话
     **/
    public String saleTEL;

    /**
     * 空调类型
     **/
    public Integer airConditioningType;
    /**
     * 空调计费方式
     **/
    public String airFeeType;
    /**
     * 空调开放时间
     **/
    public String airConditioningOpenTime;
}