package com.centaline.hdc.entity.dto.request.aplus;

import lombok.Data;

import java.io.Serializable;
import java.util.List;

/**
 * 批量恢复房源接口
 * */
@Data
public class BatchRecoverHouseRequest implements Serializable {
    public List<String> aplusIds;
    public String employeeNo;
}