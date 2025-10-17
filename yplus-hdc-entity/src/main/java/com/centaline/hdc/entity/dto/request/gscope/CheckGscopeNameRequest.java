package com.centaline.hdc.entity.dto.request.gscope;

import io.swagger.annotations.ApiModelProperty;
import lombok.Data;

import java.io.Serializable;

/**
*检查板块名字是否重复
**/
@Data
public class CheckGscopeNameRequest implements Serializable {

    /**
     * 板块名字
     **/
    @ApiModelProperty(value = "板块名字", required = true)
    public String gscopeName;

    /**
     * 板块id
     **/
    public Integer gscopeId;

    /**
     * 行政区ID
     **/
    public Integer districtId;
}