package com.centaline.hdc.entity.dto.request.estate;

import lombok.Data;

import java.io.Serializable;
import java.util.List;

/**
 * 转移图库
 **/
@Data
public class TransferEstateImagesRequest  implements Serializable {

    /**
     * 枚举项id
     */
    public List<Integer> enumIdList;

    /**
     * 是否转移户型图
     */
    public Boolean transferHouseType = false;

    /**
     * 来源楼盘ID
     **/
    public Integer sourceEstateId;
    /**
     * 目标楼盘ID
     **/
    public Integer targetEstateId;
}