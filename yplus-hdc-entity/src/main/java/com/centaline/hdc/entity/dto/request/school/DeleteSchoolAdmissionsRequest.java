package com.centaline.hdc.entity.dto.request.school;

import io.swagger.annotations.ApiModelProperty;
import lombok.Data;

import java.io.Serializable;

/**
*根据ID删除招生简章
**/
@Data
public class DeleteSchoolAdmissionsRequest implements Serializable {
    /**
     * ID
     **/
    @ApiModelProperty(value = "ID", required = true)
    public Integer admissionsID;
}