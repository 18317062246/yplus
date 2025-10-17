package com.centaline.hdc.entity.po.building;

import com.centaline.hdc.entity.constants.Compare;
import com.fasterxml.jackson.annotation.JsonFormat;
import com.centaline.hdc.entity.constants.JwtConstants;
import lombok.Data;
import org.springframework.format.annotation.DateTimeFormat;

import java.io.Serializable;
import java.math.BigDecimal;
import java.util.Date;

/**
 *栋座楼层实体
 **/
@Data
public class BuildingFloorPo implements Serializable {
    /**
     * 栋座楼层ID
     **/
    public Long floorID;
    /**
     * 栋座ID
     **/
    public Long buildingID;
    /**
     * 楼层名称
     **/
    @Compare("楼层名称")
    public String floorName;
    /**
     * 楼层字典 searchFloor
     **/
    public String searchFloor;
    /**
     * 楼层字典 FloorName
     **/
    public String searchFloorName;

    /**
     * MappingFloorID
     **/
    public Long mappingFloorID;
    /**
     * 物业用途
     **/
    @Compare(value = "物业用途",enumName = "PropertyUsage")
    public Integer propertyUsage;
    /**
     * 物业用途
     **/
    public String propertyUsageStr;

    /**
     * 房号规则
     **/
    @Compare(value = "房号规则",enumName = "RoomNoRule")
    public Integer roomNoRule;
    /**
     * 房号规则
     **/

    public String roomNoRuleStr;
    /**
     * 产权年限
     **/
    @Compare("产权年限")
    public Integer propertyRightYears;
    /**
     * 用电类型
     **/
    @Compare("用电类型")
    public String electricityType;
    /**
     * 用水类型
     **/
    @Compare("用水类型")
    public String waterType;
    /**
     * 物业管理费
     **/
    @Compare("管理费")
    public String propertyManagementFeeDesc;
    /**
     * 梯数
     **/
    public Integer elevatorNumber;
    /**
     * 梯户数
     **/
    @Compare("梯户数")
    public Integer elevatorRoomNumber;
    /**
     * 层高
     **/
    @Compare("层高")
    public BigDecimal floorHight;
    /**
     * 楼层面积
     **/
    public BigDecimal floorArea;
    /**
     * 空调开放时间
     **/
    @Compare("空调开放时间")
    public String airConditioningOpenTime;
    /**
     * 空调费
     **/
    @Compare("空调费")
    public String airFeeDesc;
    /**
     * 楼层描述
     **/
    public String floorDESC;
    /**
     * 只租不售
     **/
    @Compare("只租不售")
    public Boolean isOnlyRent;
    /**
     * 禁止放盘
     **/
    @Compare("禁止放盘")
    public Boolean noPublic;
    /**
     * 删除状态
     **/
    public Boolean isDelete = false;
    /**
     * 创建人工号
     **/
    public String createUserNo;
    /**
     * 创建人名称
     **/
    public String createUserName;
    /**
     * 创建时间
     **/
    @DateTimeFormat(pattern = JwtConstants.DATE_TIME_FORMAT)
    @JsonFormat(pattern = JwtConstants.DATE_TIME_FORMAT)
    public Date createTime;
    /**
     * 修改人工号
     **/
    public String updateUserNo;
    /**
     * 修改人名称
     **/
    public String updateUserName;
    /**
     * 修改时间
     **/
    @DateTimeFormat(pattern = JwtConstants.DATE_TIME_FORMAT)
    @JsonFormat(pattern = JwtConstants.DATE_TIME_FORMAT)
    public Date updateTime;
    /**
     * 楼盘业务类型1：住宅，2：写字楼，3：商铺
     **/
    @Compare(value = "划盘用途",enumName = "EstateBusinessType")
    public Integer estateBusinessType;
    /**
     * 楼盘业务类型1：住宅，2：写字楼，3：商铺
     **/
    public String estateBusinessTypeStr;

    /**
     * 空调计费方式
     **/
    @Compare(value = "空调计费方式",enumName = "AirFeeType")
    public Integer airFeeType;
}