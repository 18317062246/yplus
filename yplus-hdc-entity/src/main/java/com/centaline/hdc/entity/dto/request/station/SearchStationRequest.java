package com.centaline.hdc.entity.dto.request.station;

import com.centaline.hdc.entity.dto.BaseSearch;
import lombok.Data;

import java.io.Serializable;

/**
*地铁站搜索
**/
@Data
public class SearchStationRequest extends BaseSearch implements Serializable {

    /**
     *地铁线ID
     **/
    public Integer lineId;
}