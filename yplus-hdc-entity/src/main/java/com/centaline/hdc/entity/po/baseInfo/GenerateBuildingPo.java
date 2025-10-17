package com.centaline.hdc.entity.po.baseInfo;

import lombok.Data;

import java.io.Serializable;
import java.math.BigDecimal;
import java.util.List;

/**
*批量生成栋座DTO
**/
@Data
public class GenerateBuildingPo implements Serializable {
    /**
     * 楼盘id
     **/
    public Integer estateID;

    /**
     * 是否继承修改
     **/
    public Boolean isInheritUpdate;

    /**
     * 栋座类型
     **/
    public Integer buildingType;

    /**
     * 总层数
     **/
    public Integer totalFloors;

    /**
     * 起始层
     **/
    public Integer startFloor;

    /**
     * 楼梯类型
     **/
    public Integer stairType;

    /**
     * 梯数
     **/
    public Integer elevatorNumber;

    /**
     * 户数
     **/
    public Integer elevatorRoomNumber;

    /**
     * 物业类型
     **/
    public Integer propertyUsage;

    /**
     * 物业管理费
     **/
    public BigDecimal propertyManagementFee;

    /**
     * 建筑类型
     **/
    public Integer architectureType;

    /**
     * 地下层层数
     **/
    public Integer basementFloor;

    /**
     * 栋座名前缀
     **/
    public String buildingNamePrefix;

    /**
     * 新增栋座名后缀
     **/
    public String buildingNamePostfix;

    /**
     * 新增栋座号起始
     **/
    public Integer buildingNoFrom;

    /**
     * 新增栋座号结束
     **/
    public Integer buildingNoTO;

    /**
     * 用户编号
     **/
    public String userNo;

    /**
     * 用户名称
     **/
    public String userName;

    /**
     * 建筑结构
     **/
    public Integer architecturalStructure;

    /**
     * 供暖类型
     **/
    public Integer heatingType;

    /**
     * 竣工年代
     **/
    public Long completeYear;

    /**
     * 房号规则
     **/
    public Integer roomNoRule;

    /**
     * 用电类型
     **/
    public String electricityType;

    /**
     * 用水类型
     **/
    public String waterType;

    /**
     * 产权年限
     **/
    public Integer propertyRightYears;

    /**
     * 是否公租房
     **/
    public Boolean isPublicHouse;

    /**
     * 学校楼盘对应关系
     **/
    public List<Integer> schoolIds;

    /**
     * 名称全拼音
     **/
    public String buildingNameFullPY;
    /**
     * 占用面积
     **/
    public Integer buildingArea;
    /**
     * 禁止修改
     **/
    public Boolean denyUpdateFloor;
}