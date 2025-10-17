package com.centaline.hdc.entity.vo;

import lombok.Data;
import lombok.NoArgsConstructor;

import java.io.Serializable;
import java.math.BigDecimal;

@Data
@NoArgsConstructor
public class RoomDetailView implements Serializable {


    /**
     * 起始楼层
     **/
    private Integer floorFrom;

    /**
     * 终止楼层
     **/
    private Integer floorTo;

    /**
     * 房号起始
     **/
    private String roomNoFrom;

    /**
     * 房号终止
     **/
    private String roomNoTo;



    private String roomSingle;

    /**
     * 房源id
     **/
    private Long houseId;
    private Long roomCode;

    private Long buildingID;

    private String roomNo;

    /**
     * 所在楼层
     **/
    private Integer floor;

    /**
     * 建筑面积
     **/
    private BigDecimal buildingArea;

    /**
     * 实用面积
     **/
    private BigDecimal actualArea;

    /**
     * 房号产证名
     **/
    private String houseRightName;

    /**
     * 室
     **/
    private Integer roomNumber;

    /**
     * 厅
     **/
    private Integer hallNumber;

    /**
     * 卫
     **/
    private Integer toiletNumber;

    /**
     * 阳台
     **/
    private Integer balconyNumber;

    public Integer kitchenNumber;


    /**
     * 是否锁定
     **/
    private String isLock;

    /**
     * 是否一手
     **/
    private String isNewHouse;


    /**
     * 是否特殊房号
     **/
    private String isSpecialRoomNo;


    /**
     * 是否双拼
     **/
    private String isDuplexHouse;

    /**
     * 朝向
     **/
    private Integer direction;

    private Integer directionBatch;

    /**
     * 前缀
     **/
    private String namePrefix;

    private Boolean isNotUpdateRoomNo;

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
    public String noPublicSale;
    /**
     * 禁止开租
     */
    public String noPublicRent;
}
