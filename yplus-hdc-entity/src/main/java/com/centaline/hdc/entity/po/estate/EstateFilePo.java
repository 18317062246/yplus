package com.centaline.hdc.entity.po.estate;

import com.fasterxml.jackson.annotation.JsonFormat;
import com.centaline.hdc.entity.constants.JwtConstants;
import lombok.Data;
import org.springframework.format.annotation.DateTimeFormat;

import java.io.Serializable;
import java.util.Date;

/**
 * 楼盘文书
 **/
@Data
public class EstateFilePo implements Serializable {
    /**
     * 楼盘文书id
     **/
    public Long EstateFileID;
    /**
     * 楼盘id
     **/
    public Integer estateID;
    /**
     * 文件地址
     **/
    public String filePath;
    /**
     * 文件名称
     **/
    public String fileTitle;
    /**
     * 文件描述
     **/
    public String fileDesc;

    /**
     * 是否默认图
     **/
    public Boolean isDefault = false;

    /**
     * 图片顺序
     **/
    public Integer sequence = 1;

    /**
     * 是否标记删除
     **/
    public Boolean isDelete = false;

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

    /**
     * 用户编号
     **/
    public String userNo;

    /**
     * 用户名称
     **/
    public String userName;
}