package com.centaline.hdc.entity.dto.request.estateFrame;

import lombok.Data;

import java.io.Serializable;
import java.math.BigDecimal;
import java.util.List;

@Data
public class BatchEditRoomRequest implements Serializable {
    private List<Long> roomCodes;

    private BigDecimal buildingArea;

    private BigDecimal actualArea;
}
