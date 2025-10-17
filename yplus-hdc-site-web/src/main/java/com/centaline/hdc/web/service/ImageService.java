package com.centaline.hdc.web.service;

import com.centaline.hdc.entity.dto.DataResult;
import com.centaline.hdc.entity.dto.ResultCode;
import com.centaline.hdc.entity.dto.response.file.FileResponse;
import com.centaline.hdc.web.config.UploadFileConfig;
import com.centaline.hdc.web.utils.RestTemplateUtils;
import org.apache.commons.lang3.ArrayUtils;
import org.apache.commons.lang3.StringUtils;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;
import org.springframework.util.ObjectUtils;
import org.springframework.web.multipart.MultipartFile;

import javax.imageio.ImageIO;
import java.awt.image.BufferedImage;
import java.io.IOException;

/**
 * 上传文件服务接
 * */
@Service
public class ImageService {
    @Autowired
    private RestTemplateUtils restTemplateUtils;
    @Autowired
    private UploadFileConfig uploadFileConfig;

    /**
     * 上传文件
     */
    public FileResponse uploadFile(MultipartFile file) throws IOException {
        FileResponse fileResponse = new FileResponse();
        String filePath = restTemplateUtils.uploadFile(uploadFileConfig.getUploadFilePath(), file);
        String fileUrl = uploadFileConfig.getImageUrl() + filePath;
        fileResponse.setFileUrl(fileUrl);
        return fileResponse;
    }

    /**
     * 上传图片【
     */
    public DataResult<FileResponse> uploadImg(MultipartFile file) throws IOException {
        BufferedImage imageIO = null;
        try {
            imageIO = ImageIO.read(file.getInputStream());
        } catch (IOException e) {
            e.printStackTrace();
        }
        if (file != null && file.getBytes().length > 0) {
            String originalFilename = file.getOriginalFilename();
            String suffix = "";
            if (!ObjectUtils.isEmpty(originalFilename)) {
                suffix = originalFilename.substring(originalFilename.lastIndexOf(".")).toLowerCase();
            }
            String[] imgSuffix = {".jpg", ".jpeg", ".png"};

            if (!ArrayUtils.contains(imgSuffix, suffix)) {
                return DataResult.Fail(ResultCode.Fail.getCode(), "上传图片不在限定范围内，请重新选择！");
            }

            if (file.getBytes().length > uploadFileConfig.getImageMaxSize()) {
                return DataResult.Fail(ResultCode.Fail.getCode(), "图片大小不能大于" + uploadFileConfig.getImageMaxSize() / 1024 / 1024 + "M!");
            }

            if (!ObjectUtils.isEmpty(imageIO)) {
                if (imageIO != null && imageIO.getWidth() < uploadFileConfig.getImageMinWidth()) {
                    return DataResult.Fail(ResultCode.Fail.getCode(), "图片宽度不能小于" + uploadFileConfig.getImageMinWidth() + "px!");
                }

                if (imageIO != null && imageIO.getHeight() < uploadFileConfig.getImageMinHeight()) {
                    return DataResult.Fail(ResultCode.Fail.getCode(), "图片高度不能小于" + uploadFileConfig.getImageMinHeight() + "px!");
                }
            }
            String filePath = restTemplateUtils.uploadFile(uploadFileConfig.getUploadImagePath(), file);
            if (StringUtils.isEmpty(filePath)) {
                return DataResult.Fail(ResultCode.Fail.getCode(), "上传异常");
            }
            FileResponse fileResponse = new FileResponse();
            String fileUrl = uploadFileConfig.getImageUrl() + filePath;
            fileResponse.setFileUrl(fileUrl);
            return DataResult.Success(fileResponse);
        } else {
            return DataResult.Fail(ResultCode.Fail.getCode(), "上传异常");
        }
    }
}