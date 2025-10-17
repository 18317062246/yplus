package com.centaline.hdc.entity.dto.request.recycleBin;

import com.centaline.hdc.entity.dto.BaseSearch;
import lombok.Data;

import java.io.Serializable;

/**
*回收站搜索
**/
@Data
public class SearchRecycleBinRequest extends BaseSearch implements Serializable {
    /**
     * 住宅战区
     **/
    public Integer businessDistrictId;

    /**
     * 片区id
     **/
    public Integer zoneId;

    /**
     * 楼盘名称
     **/
    public String estateNameMatch;

    /**
     * 栋座单元
     **/
    public String buildingNameMatch;

    /**
     * 房间号
     **/
    public String roomNoMatch;

    /**
     * 市场级别
     **/
    public Byte marketLevel;

    /**
     * A+对应id
     **/
    public String aplusId;
}