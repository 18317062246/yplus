package com.centaline.hdc.entity.dto.request.line;

import com.centaline.hdc.entity.po.baseInfo.LinePo;
import io.swagger.annotations.ApiModelProperty;
import lombok.Data;

import java.io.Serializable;

/**
*添加地铁线
**/
@Data
public class AddLineRequest implements Serializable {
    /**
     * 地铁线信息
     **/
    @ApiModelProperty(value = "地铁线信息", required = true)
    public LinePo model;
}
