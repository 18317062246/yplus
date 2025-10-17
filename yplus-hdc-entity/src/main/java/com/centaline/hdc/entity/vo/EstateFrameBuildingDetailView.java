package com.centaline.hdc.entity.vo;

import com.fasterxml.jackson.annotation.JsonFormat;
import lombok.Data;
import lombok.NoArgsConstructor;
import org.springframework.format.annotation.DateTimeFormat;

import java.util.Date;

@Data
@NoArgsConstructor
public class EstateFrameBuildingDetailView {

    public EstateFrameBuildingDetailView(String _buildingName, String _floorNum, String _propertyUsage){
        buildingName=_buildingName;
        floorNum=_floorNum;
        propertyUsage=_propertyUsage;

    }

    private Long buildingID;

    private String districtName;

    private String zoneName;

    private String gscopeName;

    private String estateName;

    private Integer estateID;

    private String buildingName;

    private String buildingCarportName;

    private Integer roomCount;

    private String floorNum;

    /**
     * 房号规则
     **/
    public Integer roomNoRule;

    /**
     * 总层数
     **/
    public Integer totalFloors;

    /**
     * 竣工年份
     **/
    @DateTimeFormat(pattern = "yyyy-MM-dd")
    @JsonFormat(pattern = "yyyy")
    public Date completeYear;

    /**
     * 起始层
     **/
    public Integer startFloor;

    private String propertyUsage;

    private String buildingType;

    /**
     * 栋座产权名
     **/
    public String certName;

    /**
     * 禁止新增
     **/
    public String cbxDenyAdd;



    /**
     * 禁止删除
     **/
    public String cbxDenyDelete;

    /**
     * 电梯对应的户数
     **/
    public Integer elevatorRoomNumber;

    /**
     * 楼梯类型
     **/
    public Integer stairType;

    /**
     * 地址
     **/
    public String address;

    private Integer selectStairType;

    /**
     * 电梯数
     **/
    public Integer elevatorNumber;

    /**
     * 房间数
     **/
    public Integer roomNumber;

    /**
     * 禁止开售
     */
    public String noPublicSale;
    /**
     * 禁止开租
     */
    public String noPublicRent;

}
