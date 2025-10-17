package com.centaline.hdc.entity.po.baseInfo;

import com.fasterxml.jackson.annotation.JsonFormat;
import com.centaline.hdc.entity.constants.JwtConstants;
import lombok.Data;
import org.springframework.format.annotation.DateTimeFormat;

import java.io.Serializable;
import java.math.BigDecimal;
import java.util.Date;

/**
*地铁站实体
**/
@Data
public class StationPo implements Serializable {
    /**
     * 地铁站ID
     **/
    public Integer stationID;

    /**
     * 地铁线ID
     **/
    public Integer lineID;

    /**
     * 地铁线名称
     **/
    public String lineName;

    /**
     * 地铁站名称
     **/
    public String stationName;

    /**
     * 行政区ID
     **/
    public Integer districtID;

    /**
     * 行政区名称
     **/
    public String districtName;

    /**
     * 板块id
     **/
    public Integer gscopeID;

    /**
     * 板块名称
     **/
    public String gscopeName;

    /**
     * 顺序
     **/
    public Integer sequence;

    /**
     * 经度
     **/
    public BigDecimal longitudes = BigDecimal.ZERO;

    /**
     * 纬度
     **/
    public BigDecimal latitudes= BigDecimal.ZERO;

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