package com.centaline.hdc.entity.po.estate;

import com.fasterxml.jackson.annotation.JsonFormat;
import com.centaline.hdc.entity.constants.JwtConstants;
import lombok.Data;
import org.springframework.format.annotation.DateTimeFormat;

import java.io.Serializable;
import java.util.Date;
import java.util.UUID;

/**
 *楼盘关联
 **/
@Data
public class EstateMappingPlusIDPo implements Serializable {

    /**
     * 楼盘ID
     **/
    public Integer estateID;


    /**
     * 楼盘code
     **/
    public String estateCode;

    /**
     * 栋座keyid
     **/
    public UUID aPlusID;

    /**
     * 创建日期
     **/
    @DateTimeFormat(pattern = JwtConstants.DATE_TIME_FORMAT)
    @JsonFormat(pattern = JwtConstants.DATE_TIME_FORMAT)
    public Date createTime;

    /**
     * 更新日期
     **/
    @DateTimeFormat(pattern = JwtConstants.DATE_TIME_FORMAT)
    @JsonFormat(pattern = JwtConstants.DATE_TIME_FORMAT)
    public Date updateTime;
}
