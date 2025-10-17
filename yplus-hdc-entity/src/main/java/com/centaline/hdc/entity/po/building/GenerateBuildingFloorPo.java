package com.centaline.hdc.entity.po.building;

import com.fasterxml.jackson.annotation.JsonFormat;
import com.centaline.hdc.entity.constants.JwtConstants;
import lombok.Data;
import org.springframework.format.annotation.DateTimeFormat;

import java.io.Serializable;
import java.math.BigDecimal;
import java.util.Date;

/**
*批量生成栋座楼层DTO
**/
@Data
public class GenerateBuildingFloorPo implements Serializable {
    /**
     * 栋座id
     **/
    public Long buildingID;

    /**
     * 总层数
     **/
    public Integer totalFloors;

    /**
     * 起始层
     **/
    public Integer startFloor;

    /**
     * MappingFloorID
     **/
    public Long mappingFloorID;
    /**
     * 物业用途
     **/
    public Integer propertyUsage;
    /**
     * 房号规则
     **/
    public Integer roomNoRule;
    /**
     * 产权年限
     **/
    public Integer propertyRightYears;
    /**
     * 用电类型
     **/
    public String electricityType;
    /**
     * 用水类型
     **/
    public String waterType;
    /**
     * 物业管理费
     **/
    public String propertyManagementFeeDesc;
    /**
     * 梯数
     **/
    public Integer elevatorNumber;
    /**
     * 梯户数
     **/
    public Integer elevatorRoomNumber;
    /**
     * 层高
     **/
    public BigDecimal floorHight;
    /**
     * 楼层面积
     **/
    public BigDecimal floorArea;
    /**
     * 空调开放时间
     **/
    public String airConditioningOpenTime;
    /**
     * 空调费
     **/
    public String airFeeDesc;

    public Integer airFeeType;

    /**
     * 楼层描述
     **/
    public String floorDESC;
    /**
     * 只租不售
     **/
    public Boolean isOnlyRent= false;
    /**
     * 禁止放盘
     **/
    public Boolean noPublic= false;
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
    public Integer estateBusinessType;
}