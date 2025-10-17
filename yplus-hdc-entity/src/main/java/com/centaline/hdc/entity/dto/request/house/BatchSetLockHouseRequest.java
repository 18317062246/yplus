package com.centaline.hdc.entity.dto.request.house;

import io.swagger.annotations.ApiModelProperty;
import lombok.Data;

import java.io.Serializable;
import java.util.List;

/**
*根据房间id集合批量锁定房间
**/
@Data
public class BatchSetLockHouseRequest implements Serializable {
    /**
     * 是否锁定
     **/
    public Boolean isLock;
    /**
     * 房间ID集合
     **/
    @ApiModelProperty(value = "房间ID集合", required = true)
    public List<Long> houseIds;
}
