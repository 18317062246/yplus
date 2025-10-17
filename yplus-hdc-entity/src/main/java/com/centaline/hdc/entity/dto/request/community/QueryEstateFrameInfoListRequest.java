package com.centaline.hdc.entity.dto.request.community;

import lombok.Data;

import java.io.Serializable;

@Data
public class QueryEstateFrameInfoListRequest implements Serializable {
    private Integer pageIndex;
    private Integer pageSize;
    private Integer districtID;
    private Integer zoneID;
    private Integer gscopeID;
    private Integer cityID;
    private String communityName;
    private Integer lockID;
    private Integer propertyUsageID;
}
