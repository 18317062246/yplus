package com.centaline.hdc.entity.po.building;

import com.centaline.hdc.entity.constants.JwtConstants;
import com.fasterxml.jackson.annotation.JsonFormat;
import lombok.Data;
import org.springframework.format.annotation.DateTimeFormat;

import java.io.Serializable;
import java.util.Date;

/**
 * 栋座映射表
 * */
@Data
public class ORMBuildingID implements Serializable {

    /**
     * 栋座ID
     */
    public Long buildingID;


    /**
     * 栋座code
     */
    public String buildingCode;

    /**
     * 栋座keyid
     */
    public String aPlusID;

    /**
     * 创建日期
     */
    @DateTimeFormat(pattern = JwtConstants.DATE_TIME_FORMAT)
    @JsonFormat(pattern = JwtConstants.DATE_TIME_FORMAT)
    public Date createTime;

    /**
     * 更新日期
     */
    @DateTimeFormat(pattern = JwtConstants.DATE_TIME_FORMAT)
    @JsonFormat(pattern = JwtConstants.DATE_TIME_FORMAT)
    public Date updateTime;
}
