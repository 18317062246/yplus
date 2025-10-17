package com.centaline.hdc.entity.dto.request.school;

import com.centaline.hdc.entity.po.school.SchoolPo;
import io.swagger.annotations.ApiModelProperty;
import lombok.Data;

import java.io.Serializable;

/**
*根据SchoolId更新学校信息
**/
@Data
public class UpdateSchoolRequest implements Serializable {
    /**
     * 学校信息
     **/
    @ApiModelProperty(value = "学校信息", required = true)
    public SchoolPo model;
}