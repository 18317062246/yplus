package com.centaline.hdc.entity.dto.request.gscope;

import lombok.Data;

import java.io.Serializable;

/**
*根据板块ID删除板块
**/
@Data
public class DeleteGscopeByIdRequest implements Serializable {
    /**
     * 板块ID
     **/
    public Integer gscopeId;
}
