package com.centaline.hdc.entity.dto.request.school;

import io.swagger.annotations.ApiModelProperty;
import lombok.Data;

import java.io.Serializable;

/**
*获取学校图片信息
**/
@Data
public class GetSchoolImageBySchoolIdRequest implements Serializable {
    /**
     * 学校ID
     **/
    @ApiModelProperty(value = "学校ID", required = true)
    public Integer schoolID;
}