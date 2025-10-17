package com.centaline.hdc.entity.dto.request.house;

import com.centaline.hdc.entity.po.house.SimpleHousePo;
import lombok.Data;

import java.io.Serializable;
import java.util.List;

/**
 *批量修改房间名称
 **/
@Data
public class BatchUpdateHouseRoomNoRequest implements Serializable {
    /**
     * 栋座id
     **/
    public Long buildingID;
    public List<SimpleHousePo> roomNoPos;
}
