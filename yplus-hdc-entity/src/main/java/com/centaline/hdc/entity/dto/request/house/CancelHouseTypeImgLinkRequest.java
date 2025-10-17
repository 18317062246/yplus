package com.centaline.hdc.entity.dto.request.house;

import lombok.Data;

import java.io.Serializable;
import java.util.List;

/**
*取消户型图关联
**/
@Data
public class CancelHouseTypeImgLinkRequest implements Serializable {
    /**
     * 房间id 集合
     **/
    public List<Long> houseIds;
}