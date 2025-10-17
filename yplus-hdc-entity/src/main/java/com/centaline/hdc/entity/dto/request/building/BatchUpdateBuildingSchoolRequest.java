package com.centaline.hdc.entity.dto.request.building;

import io.swagger.annotations.ApiModelProperty;
import lombok.Data;

import java.io.Serializable;
import java.util.List;

/**
*批量更新栋座学校
**/
@Data
public class BatchUpdateBuildingSchoolRequest implements Serializable {
    /**
     * 学校列表
     **/
    @ApiModelProperty(value = "学校列表", required = true)
    public List<Integer> schoolIds;
    /**
     * 栋座列表
     **/
    @ApiModelProperty(value = "栋座列表", required = true)
    public List<Long> buildingIds;
}
