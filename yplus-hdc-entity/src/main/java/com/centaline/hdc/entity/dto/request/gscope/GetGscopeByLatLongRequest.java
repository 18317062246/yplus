package com.centaline.hdc.entity.dto.request.gscope;

import lombok.Data;

import java.io.Serializable;
import java.math.BigDecimal;

/**
 * 根据经纬度获取对应板块和行政区
 * */
@Data
public class GetGscopeByLatLongRequest implements Serializable {

    /**
     *经度
     **/
    public BigDecimal longitudes = BigDecimal.ZERO;

    /**
     *纬度
     **/
    public BigDecimal latitudes = BigDecimal.ZERO;
}
