package com.centaline.hdc.entity.dto.request.buildingFloor;

import com.centaline.hdc.entity.constants.Compare;
import lombok.Data;

import java.io.Serializable;
import java.math.BigDecimal;
import java.util.List;

/**
 * 批量新增修改楼层基本信息信息
 * */
@Data
public class BatchGenerateBuildingFloorBaseRequest implements Serializable {
    /**
     * 栋座id
     **/
    public Long buildingID;
    /**
     * 栋座楼层ID list
     **/
    public List<Long> updateFloorIds;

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
     * 物业管理费
     **/
    @Compare("管理费")
    public String propertyManagementFeeDesc;
    /**
     * 层高
     **/
    @Compare("层高")
    public BigDecimal floorHight;
    /**
     * 产权年限
     **/
    @Compare("产权年限")
    public Integer propertyRightYears;
    /**
     * 用水类型
     **/
    @Compare("用水类型")
    public String waterType;
    /**
     * 用电类型
     **/
    @Compare("用电类型")
    public String electricityType;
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
     * 空调计费方式
     **/
    @Compare(value = "空调计费方式", enumName = "AirFeeType")
    public Integer airFeeType;
}
