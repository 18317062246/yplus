package com.centaline.hdc.entity.dto.request.businessDistrict;

import com.centaline.hdc.entity.dto.BaseSearch;
import lombok.Data;

import java.io.Serializable;

/**
 * 添加行政区搜索
 * */
@Data
public class SearchBusinessDistrictRequest  extends BaseSearch implements Serializable {
    public String businessDistrictName;
    public Integer cityID;
}