package com.centaline.hdc.dubbo.impl.baseinfo;

import com.centaline.hdc.entity.dto.DataResult;
import com.centaline.hdc.entity.dto.request.city.GetAllCityInfoRequest;
import com.centaline.hdc.entity.po.baseInfo.CityPo;

import java.util.List;

public interface ICityDubboService {
    /**
     * 城市搜索
     */
    DataResult<List<CityPo>> getAllCityInfo(GetAllCityInfoRequest request);
}
