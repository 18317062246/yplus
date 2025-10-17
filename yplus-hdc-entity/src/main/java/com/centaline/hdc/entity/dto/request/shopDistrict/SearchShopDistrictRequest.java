package com.centaline.hdc.entity.dto.request.shopDistrict;

import com.centaline.hdc.entity.dto.BaseSearch;
import lombok.Data;

import java.io.Serializable;

@Data
public class SearchShopDistrictRequest extends BaseSearch implements Serializable {

    public String shopDistrictName;

    public Integer cityID;

}