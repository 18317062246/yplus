package com.centaline.hdc.dubbo.impl.baseinfo;

import com.centaline.hdc.entity.dto.request.businessZone.*;
import com.github.pagehelper.PageInfo;
import com.centaline.hdc.entity.dto.DataResult;
import com.centaline.hdc.entity.po.baseInfo.BusinessZonePo;

public interface IBusinessZoneDubboService {

    /**
     * 添加地理片区
     */
    DataResult<Integer> addBusinessZone(AddBusinessZoneRequest request);

    /**
     * 更新地理片区
     */
    DataResult<Integer> updateBusinessZone(UpdateBusinessZoneRequest request);

    /**
     * 根据地理片区id删除地理片区信息
     */
    DataResult<Integer> deleteBusinessZone(DeleteBusinessZoneRequest request);

    /**
     * 检查地理片区名字是否存在
     */
    DataResult<Boolean> checkBusinessZoneName(CheckBusinessZoneNameRequest request);

    /**
     * 搜索地理片区
     */
    DataResult<PageInfo<BusinessZonePo>> searchBusinessZone(SearchBusinessZoneRequest request);

    /**
     * 根据城市id和片区id查询地理片区信息
     */
    DataResult<BusinessZonePo> getBusinessZoneById(GetBusinessZoneByIdRequest request);

    /**
     * 通过坐标获取所属板块/行政区
     */
    DataResult<BusinessZonePo> getBusinessZoneByLatLong(GetBusinessZoneByLatLongRequest request);
}