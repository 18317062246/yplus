package com.centaline.hdc.entity.po.house;

import lombok.Data;

import java.io.Serializable;
import java.math.BigDecimal;
import java.util.List;

/**
*批量生成房间DTO
**/
@Data
public class GenerateHousePo implements Serializable {
    /**
     * 前缀
     **/
    public String namePrefix;
    /**
     * 楼盘id
     **/
    public Integer estateID;

    /**
     * 栋座id
     **/
    public Long buildingID;

    /**
     * 是否二手房
     **/
    public Boolean isNewHouse;

    /**
     * 总层数
     **/
    public Integer totalFloor;

    /**
     * 户型图id
     **/
    public Long houseTypeImgID;

    /**
     * 分摊面积
     **/
    public BigDecimal shareArea;

    /**
     * 建筑面积
     **/
    public BigDecimal buildingArea;

    /**
     * 实用面积
     **/
    public BigDecimal actualArea;

    /**
     * 是否锁定
     **/
    public Boolean isLock;

    /**
     * 楼层
     **/
    public Integer floor;

    /**
     * 起始楼层
     **/
    public Integer floorFrom;

    /**
     * 终止楼层
     **/
    public Integer floorTo;

    /**
     * 房号起始
     **/
    public String roomNoFrom;

    /**
     * 房号终止
     **/
    public String roomNoTo;

    /**
     * 朝向
     **/
    public Integer direction;

    /**
     * 室
     **/
    public Integer roomNumber;

    /**
     * 厅
     **/
    public Integer hallNumber;

    /**
     * 卫
     **/
    public Integer toiletNumber;

    /**
     * 阳台
     **/
    public Integer balconyNumber;

    /**
     * 厨房
     **/
    public Integer kitchenNumber;

    /**
     * 花园数
     **/
    public Integer gardenNumber;

    /**
     * 是否公租房
     **/
    public Boolean isPublicHouse;

    /**
     * 用户编号
     **/
    public String userNo;

    /**
     * 用户名称
     **/
    public String userName;

    /**
     * 得房率
     **/
    public BigDecimal areaNetRate;
    /**
     * 层高
     **/
    public BigDecimal floorHeight;
    /**
     * 楼层ID
     **/
    public Integer floorID;

    /**
     * 跳过以下房号
     **/
    public Integer excludeRoomNumber;
    /**
     * 跳过以下楼层
     **/
    public Integer excludeFloorNumber;

    /**
     * 禁止开售
     */
    public Boolean noPublicSale;
    /**
     * 禁止开租
     */
    public Boolean noPublicRent;
}
