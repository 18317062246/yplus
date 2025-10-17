package com.centaline.hdc.entity.po.baseInfo;

import com.fasterxml.jackson.annotation.JsonFormat;
import com.centaline.hdc.entity.constants.JwtConstants;
import lombok.Data;
import org.springframework.format.annotation.DateTimeFormat;

import java.io.Serializable;
import java.util.Date;

/**
*街道
**/
@Data
public class StreetPo implements Serializable {
    public Integer streetID;
    public Integer cityID;
    public Integer districtID;
    public String districtName;
    /**
     * 名称
     **/
    public String streetName;
    /**
     * 全拼音
     **/
    public String streetNameFullPY;
    public Integer sequence;
    public String createUserNo;
    public String createUserName;
    public String updateUserNo;
    public String updateUserName;
    /**
     * 创建时间(时间戳)
     **/
    @DateTimeFormat(pattern = JwtConstants.DATE_TIME_FORMAT)
    @JsonFormat(pattern = JwtConstants.DATE_TIME_FORMAT)
    public Date createTime;

    /**
     * 更新时间(时间戳)
     **/
    @DateTimeFormat(pattern = JwtConstants.DATE_TIME_FORMAT)
    @JsonFormat(pattern = JwtConstants.DATE_TIME_FORMAT)
    public Date updateTime;
    public Boolean isDelete = false;

    /**
     * 地图围栏坐标
     */
    public String mapPoints;

}
