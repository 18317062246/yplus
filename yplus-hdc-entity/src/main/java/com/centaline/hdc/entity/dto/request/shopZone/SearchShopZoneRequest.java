package com.centaline.hdc.entity.dto.request.shopZone;

import com.centaline.hdc.entity.dto.BaseSearch;
import lombok.Data;

import java.io.Serializable;

/**
 *
 * @author wbluokang
 */
@Data
public class SearchShopZoneRequest extends BaseSearch implements Serializable {

    /**
     * 工商铺片区名字匹配
     **/
    public String shopZoneNameMatch;

    /**
     * 工商铺战区名字匹配
     **/
    public String shopDistrictNameMatch;

    /**
     * 城市iD
     **/
    public Integer cityID;

    /**
     * 工商铺战区id
     **/
    public Integer shopDistrictID;

}
