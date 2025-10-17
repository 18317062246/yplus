package com.centaline.hdc.entity.po.school;

import com.fasterxml.jackson.annotation.JsonFormat;
import com.centaline.hdc.entity.constants.JwtConstants;
import lombok.Data;
import org.springframework.format.annotation.DateTimeFormat;

import java.io.Serializable;
import java.util.Date;

@Data
public class SchoolImagePo implements Serializable {

    /**
     * ImageID
     **/
    public Integer imageID;
    /**
     * 学校Id
     **/
    public Integer schoolID;

    /**
     * 图片地址
     **/
    public String imagePath;

    /**
     * 图片地址
     **/
    public String imagePath120;
    /**
     * 图片地址
     **/
    public String imagePath920;

    /**
     * 是否默认
     **/
    public Boolean isDefault;

    /**
     * 是否标记删除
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