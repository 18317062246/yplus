package com.centaline.hdc.entity.po.building;

import com.fasterxml.jackson.annotation.JsonFormat;
import com.centaline.hdc.entity.constants.JwtConstants;
import lombok.Data;
import org.springframework.format.annotation.DateTimeFormat;

import java.io.Serializable;
import java.util.Date;

/**
 * 栋座和街道关系表
 * */
@Data
public class BuildingStreetPo implements Serializable {
    public Integer id;
    public Integer estateID;
    public Long buildingID;
    public Integer streetID;
    /**
     * 街道号从
     * */
    public String streetNoFrom;
    /**
     * 街道号到
     * */
    public String streetNoTo;
    public Boolean isPrimary = false;
    public Integer sequence;
    /**
     *  街道号（数字）从
     * */
    public Integer streetNoNumFrom;
    /**
     *  街道号（数字）到
     * */
    public Integer streetNoNumTo;
    /**
     *  街道号奇偶
     * */
    public Integer streetNoIsOddOrEvenNum;
    /**
     * 创建时间(时间戳)
     * */
    @DateTimeFormat(pattern = JwtConstants.DATE_TIME_FORMAT)
    @JsonFormat(pattern = JwtConstants.DATE_TIME_FORMAT)
    public Date createTime;

    /**
     * 更新时间(时间戳)
     * */
    @DateTimeFormat(pattern = JwtConstants.DATE_TIME_FORMAT)
    @JsonFormat(pattern = JwtConstants.DATE_TIME_FORMAT)
    public Date updateTime;
    public Boolean isDelete = false;
}
