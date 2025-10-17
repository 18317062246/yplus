package com.centaline.hdc.entity.po.school;

import com.fasterxml.jackson.annotation.JsonFormat;
import com.centaline.hdc.entity.constants.JwtConstants;
import lombok.Data;
import org.springframework.format.annotation.DateTimeFormat;

import java.io.Serializable;
import java.math.BigDecimal;
import java.util.Date;
import java.util.List;

/**
*学校实体
**/
@Data
public class SchoolPo implements Serializable {
    /**
     * 城市Id
     **/
    public Integer cityID;

    /**
     * 城市名称
     **/
    public String cityName;

    /**
     * 学校Id
     **/
    public Integer schoolID;

    /**
     * 学校名称
     **/
    public String schoolName;

    /**
     * 学校简称
     **/
    public String schoolShortName;

    /**
     * 学校地址
     **/
    public String schoolAddress;

    /**
     * 学校电话
     **/
    public String schoolTEL;

    /**
     * 板块ID
     **/
    public Integer gscopeID;

    /**
     * 板块名称
     **/
    public String gscopeName;

    /**
     * 行政区id
     **/
    public Integer districtID;

    /**
     * 行政区名称
     **/
    public String districtName;

    /**
     * 学校类型
     **/
    public Integer schoolType;
    /**
     * 学校类型
     **/
    public String schoolTypeName;

    /**
     * 学校等级
     **/
    public Integer schoolGrade;

    public String schoolGradeStr;
    /**
     * 学校等级
     **/
    public String schoolGradeName;

    /**
     * 学校属性
     **/
    public Integer schoolProperty;
    /**
     * 学校属性
     **/
    public String schoolPropertyName;

    /**
     * 学校特色
     **/
    public String schoolFeature;

    /**
     * 学校信息
     **/
    public String schoolInfo;

    /**
     * 学校图片路径
     **/
    public String schoolImgPath;

    /**
     * 学校图片路径
     **/
    public List<SchoolImagePo> schoolImgs;

    /**
     * 经度
     **/
    public BigDecimal longitudes = BigDecimal.ZERO;

    /**
     * 纬度
     **/
    public BigDecimal latitudes = BigDecimal.ZERO;

    /**
     * 创建时间（时间戳）
     **/
    @DateTimeFormat(pattern = JwtConstants.DATE_TIME_FORMAT)
    @JsonFormat(pattern = JwtConstants.DATE_TIME_FORMAT)
    public Date createTime;

    /**
     * 更新时间（时间戳）
     **/
    @DateTimeFormat(pattern = JwtConstants.DATE_TIME_FORMAT)
    @JsonFormat(pattern = JwtConstants.DATE_TIME_FORMAT)
    public Date updateTime;


    /**
     * 学校政策
     **/
    public String schoolPolicy;
    /**
     * 特殊政策
     **/
    public String specialPolicy;
    /**
     * 学校状态 1有效,0,无效
     **/
    public Boolean schoolStatus;
    /**
     * 学校户口限制
     **/
    public String schoolLimit;
    /**
     * 招生电话
     **/
    public String enrollmentTel;
    /**
     * 排序
     **/
    public Integer sequence;
    /**
     * 推荐标签
     **/
    public String recommendLabel;
    /**
     * 交通情况
     **/
    public String trafficInfo;
    /**
     * 所获奖项
     **/
    public String awardsInfo;
    /**
     * 硬件设施
     **/
    public String facilitiesInfo;
    /**
     * 校长介绍
     **/
    public String headMasterInfo;
    /**
     * 师资力量
     **/
    public String teachersInfo;
    /**
     * 特色标签
     **/
    public String featureLabel;
    /**
     * 招生时间
     **/
    public Integer enrollmentYear;
    /**
     * 招生分数
     **/
    public String enrollmentScore;


    public String[] estateNames;
}