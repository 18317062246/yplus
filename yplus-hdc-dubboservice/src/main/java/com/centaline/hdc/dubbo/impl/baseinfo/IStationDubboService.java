package com.centaline.hdc.dubbo.impl.baseinfo;

import com.centaline.hdc.entity.dto.request.station.*;
import com.github.pagehelper.PageInfo;
import com.centaline.hdc.entity.dto.DataResult;
import com.centaline.hdc.entity.po.baseInfo.StationPo;

/**
 * 地铁站服务
 * */
public interface IStationDubboService {
    /**
     * 根据地铁站ID查找地铁站
     */
    DataResult<StationPo> getStationById(GetStationByIdRequest request);

    /**
     * 添加地铁站
     */
    DataResult<Integer> addStation(AddStationRequest request);


    /**
     * 根据ID更新地铁站信息
     */
    DataResult<Integer> updateStation(UpdateStationRequest request);


    /**
     * 地铁站搜索
     */
    DataResult<PageInfo<StationPo>> searchStation(SearchStationRequest request);

    /**
     * 根据地铁站ID列表批量删除地铁站
     */
    DataResult<Integer> batchDeleteStation(BatchDeleteStationRequest request);


    /**
     * 检查地铁站名字是否存在
     */
    DataResult<Boolean> checkStationName(CheckStationNameRequest request);
}