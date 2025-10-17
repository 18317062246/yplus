package com.centaline.hdc.entity.dto.request.school;

import com.centaline.hdc.entity.po.school.SchoolAdmissionsPo;
import io.swagger.annotations.ApiModelProperty;
import lombok.Data;

import java.io.Serializable;

/**
*新增学校招生简章
**/
@Data
public class AddSchoolAdmissionsRequest implements Serializable {
    /**
     * 招生简章信息
     **/
    @ApiModelProperty(value = "招生简章信息", required = true)
    public SchoolAdmissionsPo model;
}