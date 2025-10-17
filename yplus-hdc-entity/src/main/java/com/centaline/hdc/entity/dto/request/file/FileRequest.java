package com.centaline.hdc.entity.dto.request.file;

import lombok.Data;

import java.io.Serializable;

/**
*上传文件
**/
@Data
public class FileRequest implements Serializable {
    /**
     * 文件名
     * {path1}/{path2}/{filename}
     * 示例：“/post/201703/xxxxxx.xxx”
     */
    public String fileName;

    /**
     * 文件流
     **/
    public Byte[] fileContent;
}