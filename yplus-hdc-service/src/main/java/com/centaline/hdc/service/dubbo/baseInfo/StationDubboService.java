package com.centaline.hdc.service.dubbo.baseInfo;

import com.centaline.hdc.entity.dto.request.station.*;
import com.centaline.hdc.service.handler.VerifyAPlusPermissions;
import com.centaline.hdc.service.service.baseInfo.StationService;
import com.github.pagehelper.PageInfo;
import com.centaline.hdc.dubbo.impl.baseinfo.IStationDubboService;
import com.centaline.hdc.entity.dto.DataResult;
import com.centaline.hdc.entity.po.baseInfo.StationPo;
import com.centaline.hdc.service.service.dubbo.APermissionService;
import org.apache.dubbo.config.annotation.DubboService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Component;

@Component
@DubboService(interfaceClass = IStationDubboService.class)
public class StationDubboService implements IStationDubboService {
    @Autowired
    private StationService stationService;

    @Autowired
    private APermissionService aPermissionService;

    /**
     * 根据地铁站ID查找地铁站
     */
    @Override
    public DataResult<StationPo> getStationById(GetStationByIdRequest request) {
        return DataResult.Success(stationService.getStationById(request));
    }

    /**
     * 添加地铁站
     */
    @Override
    @VerifyAPlusPermissions(code = "hdc.sys-dictionary.subway-station.edit")
    public DataResult<Integer> addStation(AddStationRequest request) {
        return DataResult.Success(stationService.addStation(request));
    }


    /**
     * 根据ID更新地铁站信息
     */
    @Override
    @VerifyAPlusPermissions(code = "hdc.sys-dictionary.subway-station.edit")
    public DataResult<Integer> updateStation(UpdateStationRequest request) {
        return DataResult.Success(stationService.updateStation(request));
    }


    /**
     * 地铁站搜索
     */
    @Override
    public DataResult<PageInfo<StationPo>> searchStation(SearchStationRequest request) {
        return DataResult.Success(stationService.searchStation(request));
    }


    /**
     * 根据地铁站ID列表批量删除地铁站
     */
    @Override
    @VerifyAPlusPermissions(code = "hdc.sys-dictionary.subway-station.edit")
    public DataResult<Integer> batchDeleteStation(BatchDeleteStationRequest request) {
        return DataResult.Success(stationService.batchDeleteStation(request));
    }


    /**
     * 检查地铁站名字是否存在
     */
    @Override
    public DataResult<Boolean> checkStationName(CheckStationNameRequest request) {
        return DataResult.Success(stationService.checkStationName(request));
    }
}
