package com.centaline.hdc.entity.dto.request.recycleBin;

import io.swagger.annotations.ApiModelProperty;
import lombok.Data;

import java.io.Serializable;
import java.util.List;

/**
*批量恢复房源
**/
@Data
public class BatchRestoreHouseRequest implements Serializable {

    /**
     * 房源id列表
     **/
    @ApiModelProperty(value = "房源id列表", required = true)
    public List<Long> houseIdList;
}
