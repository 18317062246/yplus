package com.centaline.hdc.entity.dto.request.house;

import lombok.Data;

import java.io.Serializable;
import java.util.List;

/**
 *根据房间号获取对应的A+房间信息
 **/
@Data
public class GetAPlusHouseMappingRequest  implements Serializable {
    /**
     * 房间id 集合
     **/
    public List<Long> houseId;
}