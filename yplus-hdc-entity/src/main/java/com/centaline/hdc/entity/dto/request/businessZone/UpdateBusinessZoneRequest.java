package com.centaline.hdc.entity.dto.request.businessZone;

import com.centaline.hdc.entity.po.baseInfo.BusinessZonePo;
import lombok.Data;

import java.io.Serializable;

/**
 * 更新地理片区
 * */
@Data
public class UpdateBusinessZoneRequest implements Serializable {
    public BusinessZonePo model;
}
