package com.centaline.hdc.entity.dto.request.businessZone;

import lombok.Data;

import java.io.Serializable;
import java.math.BigDecimal;

/**
 * 根据经纬度获取片区和城区
 * */
@Data
public class GetBusinessZoneByLatLongRequest implements Serializable {

    /**
     *经度
     **/
    public BigDecimal longitudes = BigDecimal.ZERO;

    /**
     *纬度
     **/
    public BigDecimal latitudes = BigDecimal.ZERO;
}
