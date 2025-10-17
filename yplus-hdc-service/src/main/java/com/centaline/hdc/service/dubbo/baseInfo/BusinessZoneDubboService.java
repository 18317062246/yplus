package com.centaline.hdc.service.dubbo.baseInfo;

import com.centaline.hdc.entity.dto.request.businessZone.*;
import com.centaline.hdc.entity.dto.request.gscope.GetGscopeByLatLongRequest;
import com.centaline.hdc.entity.po.baseInfo.GscopePo;
import com.centaline.hdc.service.handler.VerifyAPlusPermissions;
import com.github.pagehelper.PageInfo;
import com.centaline.hdc.dubbo.impl.baseinfo.IBusinessZoneDubboService;
import com.centaline.hdc.entity.dto.DataResult;
import com.centaline.hdc.entity.po.baseInfo.BusinessZonePo;
import com.centaline.hdc.service.service.baseInfo.BusinessZoneService;
import org.apache.dubbo.config.annotation.DubboService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Component;

import java.math.BigDecimal;

@Component
@DubboService(interfaceClass = IBusinessZoneDubboService.class)
public class BusinessZoneDubboService implements IBusinessZoneDubboService {
    @Autowired
    private BusinessZoneService businessZoneService;

    /**
     * 添加住宅片区
     */
    @Override
    @VerifyAPlusPermissions(code = "hdc.sys-dictionary.region.edit")
    public DataResult<Integer> addBusinessZone(AddBusinessZoneRequest request) {
        return DataResult.Success(businessZoneService.addBusinessZone(request));
    }

    /**
     * 更新住宅片区
     */
    @Override
    @VerifyAPlusPermissions(code = "hdc.sys-dictionary.region.edit")
    public DataResult<Integer> updateBusinessZone(UpdateBusinessZoneRequest request) {
        return DataResult.Success(businessZoneService.updateBusinessZone(request));
    }

    /**
     * 根据住宅片区id删除住宅片区信息
     */
    @Override
    @VerifyAPlusPermissions(code = "hdc.sys-dictionary.region.edit")
    public DataResult<Integer> deleteBusinessZone(DeleteBusinessZoneRequest request) {
        return DataResult.Success(businessZoneService.deleteBusinessZone(request));
    }


    /**
     * 检查住宅片区名字是否存在
     */
    @Override
    public DataResult<Boolean> checkBusinessZoneName(CheckBusinessZoneNameRequest request) {
        return DataResult.Success(businessZoneService.checkBusinessZoneName(request));
    }

    /**
     * 搜索住宅片区
     */
    @Override
    public DataResult<PageInfo<BusinessZonePo>> searchBusinessZone(SearchBusinessZoneRequest request) {
        return DataResult.Success(businessZoneService.searchBusinessZone(request));
    }

    /**
     * 根据城市id和片区id查询住宅片区信息
     */
    @Override
    public DataResult<BusinessZonePo> getBusinessZoneById(GetBusinessZoneByIdRequest request) {
        return DataResult.Success(businessZoneService.getBusinessZoneById(request));
    }
    /**
     * 通过坐标获取所属板块/行政区
     */
    @Override
    public DataResult<BusinessZonePo> getBusinessZoneByLatLong(GetBusinessZoneByLatLongRequest request)
    {
        return DataResult.Success(businessZoneService.getBusinessZoneByLatLong(request));
    }
}
