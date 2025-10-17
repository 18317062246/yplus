package com.centaline.hdc.entity.dto.request.businessZone;

import com.centaline.hdc.entity.po.baseInfo.BusinessZonePo;
import lombok.Data;

import java.io.Serializable;

/**
 * 添加地理片区
 * */
@Data
public class AddBusinessZoneRequest implements Serializable {
    public BusinessZonePo model;
}
