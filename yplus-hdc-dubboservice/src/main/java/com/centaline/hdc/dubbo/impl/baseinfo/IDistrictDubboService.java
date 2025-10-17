package com.centaline.hdc.dubbo.impl.baseinfo;

import com.centaline.hdc.entity.dto.request.district.*;
import com.github.pagehelper.PageInfo;
import com.centaline.hdc.entity.dto.DataResult;
import com.centaline.hdc.entity.po.baseInfo.DistrictPo;

import java.util.List;

/**
 * 行政区
 * */
public interface IDistrictDubboService {
    /**
     * 根据行政区ID查找行政区
     */
    DataResult<DistrictPo> getDistrictById(GetDistrictByIdRequest request);

    /**
     * 添加行政区
     */
    DataResult<Integer> addDistrict(AddDistrictRequest request);

    /**
     * 根据ID更新行政区信息
     */
    DataResult<Integer> updateDistrict(UpdateDistrictRequest request);

    /**
     * 行政区搜索
     */
    DataResult<PageInfo<DistrictPo>> searchDistrict(SearchDistrictRequest request);

    /**
     * 获取行政区
     */
    DataResult<List<DistrictPo>> getAllDistrict(GetAllDistrictRequest request);

    /**
     * 根据行政区ID删除行政区
     */
    DataResult<Integer> deleteDistrictById(DeleteDistrictByIdRequest request);

    /**
     * 检查行政区名字是否存在
     */
    DataResult<Boolean> checkDistrictName(CheckDistrictNameRequest request);
}
