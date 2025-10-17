package com.centaline.hdc.entity.dto.request.school;

import io.swagger.annotations.ApiModelProperty;
import lombok.Data;

import java.io.Serializable;

/**
*根据Id获取学校信息
**/
@Data
public class GetSchoolByIdRequest implements Serializable {

    /**
     * 学校Id
     **/
    @ApiModelProperty(value = "学校ID", required = true)
    public Integer schoolId;
}