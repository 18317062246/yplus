package com.centaline.hdc.entity.po.house;

import com.fasterxml.jackson.annotation.JsonFormat;
import com.centaline.hdc.entity.constants.JwtConstants;
import lombok.Data;
import org.springframework.format.annotation.DateTimeFormat;

import java.io.Serializable;
import java.util.Date;

/**
 * 房间映射表
 **/
@Data
public class ORMHouseIDPo implements Serializable {

    /**
     * 房间ID
     **/
    public Long houseID;


    /**
     * ///housecode
     **/
    public String houseCode;

    /**
     * 栋座keyid
     **/
    public String aPlusID;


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
