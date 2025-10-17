package com.centaline.hdc.entity.vo;

import com.fasterxml.jackson.annotation.JsonFormat;
import lombok.Data;
import lombok.NoArgsConstructor;
import org.springframework.format.annotation.DateTimeFormat;

import java.util.Date;

@Data
@NoArgsConstructor
public class EstateFrameBuildingInfoView {


    private Long buildingID;

    private String buildingName;

    private String propertyUsage;

    /**
     * 起始层
     **/
    public Integer startFloor;

    /**
     * 总层数
     **/
    public Integer totalFloors;

    /**
     * 电梯数
     **/
    public Integer elevatorNumber;

    /**
     * 电梯对应的户数
     **/
    public Integer elevatorRoomNumber;

    /**
     * 竣工年份
     **/
    @DateTimeFormat(pattern = "yyyy-MM-dd")
    @JsonFormat(pattern = "yyyy")
    public Date completeYear;


    public String estateBusinessType;

    /**
     * 楼梯类型 名称
     **/
    public String stairTypeName;

    /**
     * 禁止新增
     **/
    public String denyAdd;



    /**
     * 禁止删除
     **/
    public String denyDelete;


    /**
     * 房间数
     **/
    public Integer roomNumber;

    /**
     * 栋座类型 名称
     **/
    public String buildingTypeName;

    /**
     * 栋座产证名
     */
    public String certName;
}
