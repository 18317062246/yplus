package com.centaline.hdc.entity.dto.request.gscope;

import lombok.Data;

import java.io.Serializable;

/**
*
**/
@Data
public class GetGscopeByDistrictIdRequest implements Serializable {
    /**
     * 行政区Id
     **/
    public Integer districtID;
}