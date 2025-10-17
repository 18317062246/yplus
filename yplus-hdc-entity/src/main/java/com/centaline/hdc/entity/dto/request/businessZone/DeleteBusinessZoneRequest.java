package com.centaline.hdc.entity.dto.request.businessZone;

import lombok.Data;

import java.io.Serializable;

/**
 * 根据地理片区id删除地理片区信息
 * */
@Data
public class DeleteBusinessZoneRequest implements Serializable {
    public Integer zoneId;
}
