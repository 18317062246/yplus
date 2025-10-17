package com.centaline.hdc.entity.po.house;

import com.fasterxml.jackson.annotation.JsonFormat;
import com.centaline.hdc.entity.constants.JwtConstants;
import lombok.Data;
import org.springframework.format.annotation.DateTimeFormat;

import java.io.Serializable;
import java.math.BigDecimal;
import java.util.Date;

/**
* 户型图实体
**/
@Data
public class HouseTypeImgPo implements Serializable {
    /**
     * 户型图id
     **/
    public Long houseTypeImgID;

    /**
     * 楼盘id
     **/
    public Integer estateID;

    /**
     * 户型图名称
     **/
    public String houseTypeName;
    /**
     * 户型图实勘推送标识
     **/
    public String houseTypePrimary;
    /**
     * 实勘优先级 HdcHouseTypeImgGradeEnum
     **/
    public Integer grade;

    /**
     * 室数
     **/
    public Integer roomNumber;

    /**
     * 厅数
     **/
    public Integer hallNumber;

    /**
     * 卫数
     **/
    public Integer toiletNumber;

    /**
     * 阳台数
     **/
    public Integer balconyNumber;

    /**
     * 厨房数
     **/
    public Integer kitchenNumber;

    /**
     * 花园数
     **/
    public Integer gardenNumber;

    /**
     * 建筑面积
     **/
    public BigDecimal buildingArea;

    /**
     * 实用面积
     **/
    public BigDecimal actualArea;

    /**
     * 分摊面积
     **/
    public BigDecimal shareArea;

    /**
     * 图片地址
     **/
    public String imgPath;

    /**
     * 户型说明
     **/
    public String houseTypeDESC;

    /**
     * 是否主力户型
     **/
    public Boolean isMain= false;


    /**
     * 是否标记删除
     **/
    public Boolean isDelete = false;

    /**
     * 创建时间
     **/
    @DateTimeFormat(pattern = JwtConstants.DATE_TIME_FORMAT)
    @JsonFormat(pattern = JwtConstants.DATE_TIME_FORMAT)
    public Date createTime;

    /**
     * 更新时间
     **/
    @DateTimeFormat(pattern = JwtConstants.DATE_TIME_FORMAT)
    @JsonFormat(pattern = JwtConstants.DATE_TIME_FORMAT)
    public Date updateTime;

    /**
     * 用户编号
     **/
    public String userNo;

    /**
     * 用户名称
     **/
    public String userName;
}