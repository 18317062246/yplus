package com.centaline.hdc.entity.dto.request.line;

import com.centaline.hdc.entity.po.baseInfo.LinePo;
import io.swagger.annotations.ApiModelProperty;
import lombok.Data;

import java.io.Serializable;

/**
*根据Id更新地铁线信息
**/
@Data
public class UpdateLineRequest implements Serializable {

    /**
     * 地铁线信息
     **/
    @ApiModelProperty(value = "地铁线信息", required = true)
    public LinePo model;
}
