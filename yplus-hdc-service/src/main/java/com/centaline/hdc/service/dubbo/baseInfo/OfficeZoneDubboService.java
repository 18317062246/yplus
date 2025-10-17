package com.centaline.hdc.service.dubbo.baseInfo;

import com.centaline.hdc.entity.dto.request.officeZone.*;
import com.github.pagehelper.PageInfo;
import com.centaline.hdc.dubbo.impl.baseinfo.IOfficeZoneDubboService;
import com.centaline.hdc.entity.dto.DataResult;
import com.centaline.hdc.entity.po.baseInfo.OfficeZonePo;
import com.centaline.hdc.service.handler.VerifyAPlusPermissions;
import com.centaline.hdc.service.service.baseInfo.OfficeZoneService;
import org.apache.dubbo.config.annotation.DubboService;
import org.springframework.stereotype.Component;

import javax.annotation.Resource;
import java.util.List;

@Component
@DubboService(interfaceClass = IOfficeZoneDubboService.class)
public class OfficeZoneDubboService implements IOfficeZoneDubboService {

    @Resource
    private OfficeZoneService officeZoneService;

    /**
     * 添加写字楼片区
     *
     * @param request
     */
    @Override
    @VerifyAPlusPermissions(code = "hdc.sys-dictionary.office-region.edit")
    public DataResult<Integer> addOfficeZone(AddOrUpdateOfficeZoneRequest request) {
        return DataResult.Success(officeZoneService.addOfficeZone(request));
    }

    /**
     * 更新写字楼片区
     *
     * @param request
     */
    @Override
    @VerifyAPlusPermissions(code = "hdc.sys-dictionary.office-region.edit")
    public DataResult<Integer> updateOfficeZone(AddOrUpdateOfficeZoneRequest request) {
        return DataResult.Success(officeZoneService.updateOfficeZone(request));
    }

    /**
     * 根据写字楼片区id删除写字楼片区信息
     *
     * @param request
     */
    @Override
    @VerifyAPlusPermissions(code = "hdc.sys-dictionary.office-region.edit")
    public DataResult<Integer> deleteOfficeZone(DeleteOfficeZoneRequest request) {
        return DataResult.Success(officeZoneService.deleteOfficeZone(request));
    }

    /**
     * 检查写字楼片区名字是否存在
     *
     * @param request
     */
    @Override
    public DataResult<Boolean> checkOfficeZoneName(CheckOfficeZoneNameRequest request) {
        return DataResult.Success(officeZoneService.checkOfficeZoneName(request));
    }

    /**
     * 搜索写字楼片区
     *
     * @param request
     */
    @Override
    public DataResult<List<OfficeZonePo>> searchOfficeZone(SearchOfficeZoneRequest request) {
        return DataResult.Success(officeZoneService.searchOfficeZone(request));
    }


    /**
     * 搜索写字楼片区分页
     *
     * @param request
     */
    @Override
    public DataResult<PageInfo<OfficeZonePo>> searchOfficeZonePage(SearchOfficeZoneRequest request) {
        return DataResult.Success(officeZoneService.searchOfficeZonePage(request));
    }

    /**
     * 查询写字楼片区信息
     *
     * @param request
     */
    @Override
    public DataResult<OfficeZonePo> getOfficeZoneById(GetOfficeZoneByIdRequest request) {
        return DataResult.Success(officeZoneService.getOfficeZoneById(request));
    }
}
