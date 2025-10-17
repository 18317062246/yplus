package com.centaline.hdc.entity.vo;

import lombok.Data;
import lombok.NoArgsConstructor;

import java.io.Serializable;
import java.math.BigDecimal;

@Data
@NoArgsConstructor
public class RoomInfoView implements Serializable {

    private Integer column;

    private Boolean isJump;

    private String jumpUrl;

    private Long roomCode;


    private String roomNo;
    /**
     * 所在楼层
     **/
    public Integer floor;

    /**
     * 建筑面积
     **/
    public BigDecimal buildingArea;
    /**
     * 是否关联户型图
     **/
    public Boolean isHouseTypeImgLinked;

    /**
     * 房号产证名
     **/
    public String houseRightName;

    /**
     * 户型结构
     **/
    public String houseType;

    /**
     * 是否锁定
     **/
    public String isLock;

    /**
     * A+对应housekeyid Guid类型
     **/
    public String aplusID;

    public String houseCode;
}
