package com.centaline.hdc.entity.dto.request.school;

import io.swagger.annotations.ApiModelProperty;
import lombok.Data;

import java.io.Serializable;

/**
*检查学校名是否存在
**/
@Data
public class CheckSchoolNameRequest implements Serializable {
    /**
     * 学校名
     **/
    @ApiModelProperty(value = "学校名", required = true)
    public String schoolName;

    /**
     * 学校id
     **/
    public Integer schoolId;

    /**
     * 行政区id
     **/
    public Integer districtId;
}