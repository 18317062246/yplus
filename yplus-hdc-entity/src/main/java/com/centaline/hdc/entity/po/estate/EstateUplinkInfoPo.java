package com.centaline.hdc.entity.po.estate;

import com.centaline.hdc.entity.constants.Compare;
import lombok.Data;

import java.io.Serializable;
import java.math.BigDecimal;
import java.util.List;

/**
*楼盘表附加工商写字楼信息 楼层表
**/
@Data
public class EstateUplinkInfoPo implements Serializable {
    public Integer estateID;
    /**
     * 总层
     **/
    public Integer totalFloors;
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
    @Compare(value = "物业等级",enumName = "PropertyLevel")
    public Integer propertyLevel;
    /**
     * 商业总层
     **/
    @Compare("商业总层")
    public Integer businessFloorAll;
    /**
     * 标准层高
     **/
    @Compare("标准层高")
    public BigDecimal floorHight;
    /**
     * 标准层面积OLUMN
     **/
    @Compare("标准层面积")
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
    @Compare(value = "外墙",enumName = "WallOut")
    public String wallOut;
    /**
     * 电梯品牌
     **/
    @Compare("电梯品牌")
    public String elevatorBrand;

    /**
     * 空调系统
     **/
    public String airConditioning;
    /**
     * 空调费
     **/
    @Compare(value = "空调费")
    public String airFeeDesc;
    /**
     * 网络
     **/
    @Compare("网络")
    public String network;

    /**
     * 替代network
     */
    public List<String> networkArray;
    /**
     * 可注册公司
     **/
    @Compare("可注册公司")
    public Boolean isRegisterCompany= false;
    /**
     * 知名公司
     **/
    public String wellKnownCompany;
    /**
     * 通信设施
     **/
    public String communication;

    /**
     * 安防系统
     **/
    public String securitySystems;
    /**
     * 空调类型
     **/
    @Compare(value = "空调类型",enumName = "AirConditioningType")
    public Integer airConditioningType;

    /**
     * 空调计费方式
     **/
    @Compare(value = "空调计费方式",enumName = "AirFeeType")
    public Integer airFeeType;
    /**
     * 空调开放时间
     **/
    @Compare("空调开放时间")
    public String airConditioningOpenTime;
}