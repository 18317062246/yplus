package com.centaline.hdc.entity.dto.request.gscope;

import lombok.Data;

import java.io.Serializable;

/**
*根据城市ID和板块ID查找板块信息
**/
@Data
public class GetGscopeByIdRequest implements Serializable {
    /**
     * 板块iD
     **/
    public Integer gscopeId;
}