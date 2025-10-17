package com.centaline.hdc.entity.dto.request.file;

import lombok.Data;

import java.io.Serializable;

/**
*上传图片
**/
@Data
public class ImgRequest implements Serializable {
    /**
     * 文件名
     * {path1}/{path2}/{filename}
     * 示例：“/post/201703/xxxxxx.jpg”
     */
    public String fileName;

    /**
     * 文件流
     **/
    public Byte[] fileContent;
}
