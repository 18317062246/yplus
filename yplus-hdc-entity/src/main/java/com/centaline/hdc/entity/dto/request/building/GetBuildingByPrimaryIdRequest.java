package com.centaline.hdc.entity.dto.request.building;

import lombok.Data;

import java.io.Serializable;

@Data
public class GetBuildingByPrimaryIdRequest implements Serializable {
    /**
     * 获取id类型
     **/
    public String primaryId;
}
