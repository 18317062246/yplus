package com.centaline.hdc.entity.dto.request.school;

import io.swagger.annotations.ApiModelProperty;
import lombok.Data;

import java.io.Serializable;

/**
*根据ID获取招生简章
**/
@Data
public class GetSchoolAdmissionsByIdRequest implements Serializable {
    /**
     * ID
     **/
    @ApiModelProperty(value = "ID", required = true)
    public Integer admissionsID;
}