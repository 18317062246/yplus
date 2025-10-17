package com.centaline.hdc.entity.dto.request.shopZone;

import com.centaline.hdc.entity.po.baseInfo.ShopZonePo;
import lombok.Data;

import java.io.Serializable;

/**
 *
 * @author wbluokang
 */
@Data
public class AddOrUpdateShopZoneRequest implements Serializable {

    public ShopZonePo model;

}
