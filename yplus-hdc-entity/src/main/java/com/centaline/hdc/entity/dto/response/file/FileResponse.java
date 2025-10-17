package com.centaline.hdc.entity.dto.response.file;

import lombok.Data;

import java.io.Serializable;

/**
*文件上传结果
**/
@Data
public class FileResponse implements Serializable {
    /**
     * 文件地址
     **/
    public String fileUrl;
}
