package com.centaline.hdc.entity.po.school;

import com.fasterxml.jackson.annotation.JsonFormat;
import com.centaline.hdc.entity.constants.JwtConstants;
import lombok.Data;
import org.springframework.format.annotation.DateTimeFormat;

import java.io.Serializable;
import java.util.Date;

/**
*招生简章
**/
@Data
public class SchoolAdmissionsPo implements Serializable {
    /**
     * AdmissionsID
     **/
    public Integer admissionsID;
    /**
     * 学校ID
     **/
    public Integer schoolID;
    /**
     * 年份
     **/
    public Integer guideYear;
    /**
     * 年份
     **/
    public String guide;
    /**
     * 详情
     **/
    public String description;

    /**
     * 是否删除
     **/
    public Boolean isDelete = false;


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
}
