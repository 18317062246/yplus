package com.centaline.hdc.entity.po.enumItem;

import com.fasterxml.jackson.annotation.JsonFormat;
import com.centaline.hdc.entity.constants.JwtConstants;
import lombok.Data;
import org.springframework.format.annotation.DateTimeFormat;

import java.io.Serializable;
import java.util.Date;

/**
*枚举实体 CFG_Enum
**/
@Data
public class EnumPo implements Serializable {
    /**
    *枚举类型ID
    **/
    public Integer enumID ;

    /**
    *枚举英文名
    **/
    public String enumName ;

    /**
    *枚举名称
    **/
    public String enumDescription ;

    /**
    *是否在官网显示
    **/
    public Boolean isShow ;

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
}
