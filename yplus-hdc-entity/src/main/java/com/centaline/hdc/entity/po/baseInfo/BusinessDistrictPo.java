package com.centaline.hdc.entity.po.baseInfo;

import com.centaline.hdc.entity.constants.Compare;
import com.fasterxml.jackson.annotation.JsonFormat;
import com.centaline.hdc.entity.constants.JwtConstants;
import lombok.Data;
import org.springframework.format.annotation.DateTimeFormat;

import java.io.Serializable;
import java.math.BigDecimal;
import java.util.Date;
import java.util.List;

/**
 * 业务行政区 Table
 * */
@Data
public class BusinessDistrictPo implements Serializable {
    /**
     * 行政区id
     */
    public Integer businessDistrictID;
    /**
     * 城市id
     */
    public Integer cityID;
    /**
     * 行政区名称
     */
    @Compare("住宅战区名称")
    public String businessDistrictName;
    /**
     * 片区名字全拼
     */
    public String fullPY;

    /**
     * 片区名字拼音首字母
     */
    public String firstPY;
    /**
     * 经度
     */
    public BigDecimal longitudes = BigDecimal.ZERO;

    /**
     * 纬度
     */
    public BigDecimal latitudes = BigDecimal.ZERO;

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
     * 创建用户工号
     */
    public String createUserNo;
    /**
     * 创建用户名
     */
    public String createUserName;
    /**
     * 更新时间
     */
    @DateTimeFormat(pattern = JwtConstants.DATE_TIME_FORMAT)
    @JsonFormat(pattern = JwtConstants.DATE_TIME_FORMAT)
    public Date updateTime;
    /**
     * 更新用户工号
     */
    public String updateUserNo;
    /**
     * 更新用户名
     */
    public String updateUserName;

    /**
     * 房源类型
     * */
    @Compare(value = "房源类型",enumName = "DistrictType")
    public List<Integer> districtTypes;
}
