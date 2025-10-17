package com.centaline.hdc.entity.po.baseInfo;

import com.fasterxml.jackson.annotation.JsonFormat;
import com.centaline.hdc.entity.constants.JwtConstants;
import lombok.Data;
import org.springframework.format.annotation.DateTimeFormat;

import java.io.Serializable;
import java.math.BigDecimal;
import java.util.Date;

/**
 * 行政区实体
 * */
@Data
public class DistrictPo implements Serializable {
    /**
     * 行政区id
     */
    public Integer districtID;

    /**
     * 行政区名字
     */
    public String districtName;

    /**
     * 经度
     */
    public BigDecimal longitudes = BigDecimal.ZERO;

    /**
     * 纬度
     */
    public BigDecimal latitudes= BigDecimal.ZERO;

    /**
     * 顺序
     */
    public Integer sequence;

    /**
     * 是否官网显示
     */
    public Boolean showInWeb;

    /**
     * 创建时间
     */
    @DateTimeFormat(pattern = JwtConstants.DATE_TIME_FORMAT)
    @JsonFormat(pattern = JwtConstants.DATE_TIME_FORMAT)
    public Date createTime;

    /**
     * 更新时间
     */
    @DateTimeFormat(pattern = JwtConstants.DATE_TIME_FORMAT)
    @JsonFormat(pattern = JwtConstants.DATE_TIME_FORMAT)
    public Date updateTime;

    /**
     * 城市ID
     */
    public Integer cityID;

    /**
     * 城市名称
     */
    public String cityName;

    /**
     * 行政区名字全拼
     */
    public String fullPY;

    /**
     * 行政区名字拼音首字母
     */
    public String firstPY;

    /**
     * 是否删除
     */
    public Boolean isDelete = false;

    /**
     * 更新用户工号
     */
    public String userNo;

    /**
     * 更新用户名
     */
    public String userName;
}
