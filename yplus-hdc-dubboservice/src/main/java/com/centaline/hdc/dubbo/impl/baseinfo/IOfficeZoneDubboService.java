package com.centaline.hdc.dubbo.impl.baseinfo;

import com.centaline.hdc.entity.dto.request.officeZone.*;
import com.github.pagehelper.PageInfo;
import com.centaline.hdc.entity.dto.DataResult;
import com.centaline.hdc.entity.po.baseInfo.OfficeZonePo;

import java.util.List;

/**
 * 写字楼片区
 * @author wbluokang
 */
public interface IOfficeZoneDubboService {

    /**
     * 添加写字楼片区
     */
    DataResult<Integer> addOfficeZone(AddOrUpdateOfficeZoneRequest request);

    /**
     * 更新写字楼片区
     */
    DataResult<Integer> updateOfficeZone(AddOrUpdateOfficeZoneRequest request);

    /**
     * 根据写字楼片区id删除写字楼片区信息
     */
    DataResult<Integer> deleteOfficeZone(DeleteOfficeZoneRequest request);

    /**
     * 检查写字楼片区名字是否存在
     */
    DataResult<Boolean> checkOfficeZoneName(CheckOfficeZoneNameRequest request);

    /**
     * 搜索写字楼片区
     */
    DataResult<List<OfficeZonePo>> searchOfficeZone(SearchOfficeZoneRequest request);

    public DataResult<PageInfo<OfficeZonePo>> searchOfficeZonePage(SearchOfficeZoneRequest request);

    /**
     * 查询写字楼片区信息
     */
    DataResult<OfficeZonePo> getOfficeZoneById(GetOfficeZoneByIdRequest request);
}