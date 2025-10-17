package com.centaline.hdc.entity.dto.request.officeZone;

import io.swagger.annotations.ApiModelProperty;
import lombok.Data;

import java.io.Serializable;

/**
 *
 * @author wbluokang
 */
@Data
public class GetOfficeZoneByIdRequest implements Serializable {

    @ApiModelProperty(value = "写字楼片区id", required = true)
    public Integer officeZoneId;

}
