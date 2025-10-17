package com.centaline.hdc.entity.dto.request.building;

import com.centaline.hdc.entity.po.building.GenerateBuildingPo;
import lombok.Data;

import java.io.Serializable;

/**
*批量生成栋座请求信息
**/
@Data
public class BatchGenerateBuildingRequest implements Serializable {
    /**
     * 批量生成栋座信息
     **/
    public GenerateBuildingPo model;
}
