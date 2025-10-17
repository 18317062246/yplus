package com.centaline.hdc.entity.po.estate;

import com.fasterxml.jackson.annotation.JsonFormat;
import com.centaline.hdc.entity.constants.JwtConstants;
import lombok.Data;
import org.springframework.format.annotation.DateTimeFormat;

import java.io.Serializable;
import java.util.Date;

/**
*楼盘和街道关系表
**/
@Data
public class EstateStreetPo implements Serializable {
    public Integer id;
    public Integer estateID;
    public Integer streetID;
    public String streetNoFrom;
    public String streetNoTo;
    public Boolean isPrimary;
    public Integer sequence;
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
}