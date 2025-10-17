package com.centaline.hdc.entity.dto.request.businessZone;

import com.centaline.hdc.entity.dto.BaseSearch;
import lombok.Data;

import java.io.Serializable;

/**
 * 搜索片区
 * */
@Data
public class SearchBusinessZoneRequest extends BaseSearch implements Serializable {
    /**
     * 片区名字匹配
     **/
    public String zoneNameMatch;

    /**
     * 行政区名字匹配
     **/
    public String districtNameMatch;

    /**
     * 城市iD
     **/
    public Integer cityID;

    /**
     * 行政区id
     **/
    public Integer businessDistrictID;

    /**
     * 归属部门
     **/
    public String departmentNameMatch;
}
