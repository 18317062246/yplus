package com.centaline.hdc.entity.dto.request.store;

import com.centaline.hdc.entity.po.baseInfo.StorePo;
import io.swagger.annotations.ApiModelProperty;
import lombok.Data;

import java.io.Serializable;

/**
*添加门店
**/
@Data
public class AddStoreRequest implements Serializable {
    /**
     * 门店信息
     **/
    @ApiModelProperty(value = "门店信息", required = true)
    public StorePo model;
}
