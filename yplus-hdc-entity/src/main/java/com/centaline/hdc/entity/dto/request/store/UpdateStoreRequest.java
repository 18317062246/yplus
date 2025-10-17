package com.centaline.hdc.entity.dto.request.store;


import com.centaline.hdc.entity.po.baseInfo.StorePo;
import io.swagger.annotations.ApiModelProperty;
import lombok.Data;

import java.io.Serializable;

/**
*根据门店id修改门店信息
**/
@Data
public class UpdateStoreRequest implements Serializable {
    /**
     * 门店信息
     **/
    @ApiModelProperty(value = "门店信息", required = true)
    public StorePo model;
}
