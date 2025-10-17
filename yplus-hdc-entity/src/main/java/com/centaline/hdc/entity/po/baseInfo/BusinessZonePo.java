package com.centaline.hdc.entity.po.baseInfo;

import com.fasterxml.jackson.annotation.JsonFormat;
import com.centaline.hdc.entity.constants.JwtConstants;
import lombok.Data;
import org.springframework.format.annotation.DateTimeFormat;

import java.io.Serializable;
import java.util.Date;

/**
 * 片区实体 Table GEO_BusinessZone
 * */
@Data
public class BusinessZonePo implements Serializable {
    /**
     * 片区ID
     */
    public Integer zoneID;

    /**
     * 片区名称
     */
    public String zoneName;

    /**
     * 片区名字全拼
     */
    public String fullPY;

    /**
     * 片区名字拼音首字母
     */
    public String firstPY;

    /**
     * 城市id
     */
    public Integer cityID;

    /**
     * 城市名称
     */
    public String cityName;

    /**
     * 行政区id
     */
    public Integer businessDistrictID;

    /**
     * 行政区名称
     */
    public String businessDistrictName;

    /**
     * 顺序
     */
    public Integer sequence;

    /**
     * 是否标记删除
     */
    public Boolean isDelete = false;

    /**
     * 创建时间
     */
    @DateTimeFormat(pattern = JwtConstants.DATE_TIME_FORMAT)
    @JsonFormat(pattern = JwtConstants.DATE_TIME_FORMAT)
    public Date createTime;

    /**
     * 更新用户工号
     */
    public String userNo;
    /**
     * 更新用户名
     */
    public String userName;
    /**
     * 更新时间
     */
    @DateTimeFormat(pattern = JwtConstants.DATE_TIME_FORMAT)
    @JsonFormat(pattern = JwtConstants.DATE_TIME_FORMAT)
    public Date updateTime;

    /**
     * 地图围栏坐标 经度,纬度;经度,纬度;
     */
    public String mapPoints;
    /**
     * 归属部门
     */
    public String departmentName;
}
