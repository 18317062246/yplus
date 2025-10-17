package com.centaline.hdc.entity.po.estate;

import com.centaline.hdc.entity.po.baseInfo.StationPo;
import com.fasterxml.jackson.annotation.JsonFormat;
import com.centaline.hdc.entity.constants.JwtConstants;
import lombok.Data;
import org.springframework.format.annotation.DateTimeFormat;

import java.io.Serializable;
import java.util.Date;
import java.util.List;

/**
 *楼盘对应地铁站实体
 **/
@Data
public class EstateStationPo implements Serializable {

    /**
     * 楼盘id
     **/
    public Integer estateID;

    /**
     * 线路id
     **/
    public Integer lineID;

    /**
     * 线路名称
     **/
    public String lineName;

    /**
     * 地铁站id
     **/
    public Integer stationID;

    /**
     * 地铁站点名称
     **/
    public String stationName;

    public List<StationPo> stationOptions;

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
}