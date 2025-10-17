package com.centaline.hdc.entity.dto.request.house;

import lombok.Data;

import java.io.Serializable;
import java.util.List;

/**
*房源归属人请求信息
**/
@Data
public class HousePropertyChiefRequest implements Serializable {
    /**
     * 房间id 集合
     **/
    public List<Long> houseIds;
}