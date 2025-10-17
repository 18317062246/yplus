package com.centaline.hdc.entity.dto.request.officeDistrict;

import io.swagger.annotations.ApiModelProperty;
import lombok.Data;

import java.io.Serializable;

/**
 *
 * @author wbluokang
 */
@Data
public class GetOfficeDistrictByIdRequest implements Serializable {

    @ApiModelProperty(value = "写字楼战区id", required = true)
    public Integer officeDistrictId;

}
