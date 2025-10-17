package com.centaline.hdc.entity.po.baseInfo;

import com.fasterxml.jackson.annotation.JsonFormat;
import com.centaline.hdc.entity.constants.JwtConstants;
import lombok.Data;
import org.springframework.format.annotation.DateTimeFormat;

import java.io.Serializable;
import java.math.BigDecimal;
import java.util.Date;

/**
*板块实体
**/
@Data
public class GscopePo implements Serializable {

    /**
    *板块ID
    **/
    public Integer gscopeID ;

    /**
    *行政区ID
    **/
    public Integer districtID ;

    /**
    *行政区名字
    **/
    public String districtName ;

    /**
    *板块名字
    **/
    public String gscopeName ;

    /**
    *经度
    **/
    public BigDecimal longitudes = BigDecimal.ZERO;

    /**
    *纬度
    **/
    public BigDecimal latitudes = BigDecimal.ZERO;

    /**
    *顺序
    **/
    public Integer sequence ;

    /**
    *是否官网显示
    **/
    public Boolean showInWeb ;

    /**
    *创建时间（时间戳）
    **/
    @DateTimeFormat(pattern = JwtConstants.DATE_TIME_FORMAT)
    @JsonFormat(pattern = JwtConstants.DATE_TIME_FORMAT)
    public Date createTime ;

    /**
    *更新时间（时间戳）
    **/
    @DateTimeFormat(pattern = JwtConstants.DATE_TIME_FORMAT)
    @JsonFormat(pattern = JwtConstants.DATE_TIME_FORMAT)
    public Date updateTime ;

    public String userNo;
    public String userName;
    public String fullPY;
    public String firstPY;
    /**
     * 地图围栏坐标
     **/
    public String mapPoints;
}