package com.centaline.hdc.entity.po.baseInfo;

import com.fasterxml.jackson.annotation.JsonFormat;
import com.centaline.hdc.entity.constants.JwtConstants;
import lombok.Data;
import org.springframework.format.annotation.DateTimeFormat;

import java.io.Serializable;
import java.util.Date;

/**
*地铁线实体
**/
@Data
public class LinePo implements Serializable {

    /**
     * 地铁线ID
     **/
    public Integer lineID;

    /**
     * 城市ID
     **/
    public Integer cityID;

    /**
     * 城市名称
     **/
    public String cityName;

    /**
     * 地铁线名称
     **/
    public String lineName;

    /**
     * 顺序
     **/
    public Integer sequence;

    /**
     * 是否删除
     **/
    public Boolean isDelete = false;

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
}