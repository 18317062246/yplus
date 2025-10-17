package com.centaline.hdc.service.dubbo.baseInfo;

import com.centaline.hdc.entity.dto.request.officeDistrict.*;
import com.centaline.hdc.service.handler.VerifyAPlusPermissions;
import com.github.pagehelper.PageInfo;
import com.centaline.hdc.dubbo.impl.baseinfo.IOfficeDistrictDubboService;
import com.centaline.hdc.entity.dto.DataResult;
import com.centaline.hdc.entity.po.baseInfo.OfficeDistrictPo;
import com.centaline.hdc.service.service.baseInfo.OfficeDistrictService;
import org.apache.dubbo.config.annotation.DubboService;
import org.springframework.stereotype.Component;

import javax.annotation.Resource;
import java.util.List;

@Component
@DubboService(interfaceClass = IOfficeDistrictDubboService.class)
public class OfficeDistrictDubboService implements IOfficeDistrictDubboService {


    @Resource
    private OfficeDistrictService officeDistrictService;


    /**
     * 添加写字楼战区
     *
     * @param request
     */
    @Override
    @VerifyAPlusPermissions(code = "hdc.sys-dictionary.office-district.edit")
    public DataResult<Boolean> addOfficeDistrict(AddOrUpdateOfficeDistrictRequest request) {
        return DataResult.Success(officeDistrictService.addOfficeDistrict(request));
    }

    /**
     * 更新写字楼战区
     *
     * @param request
     */
    @Override
    @VerifyAPlusPermissions(code = "hdc.sys-dictionary.office-district.edit")
    public DataResult<Boolean> updateOfficeDistrict(AddOrUpdateOfficeDistrictRequest request) {
        return DataResult.Success(officeDistrictService.updateOfficeDistrict(request));
    }

    /**
     * 根据id更新写字楼战区
     *
     * @param request
     */
    @Override
    @VerifyAPlusPermissions(code = "hdc.sys-dictionary.office-district.edit")
    public DataResult<Boolean> deleteOfficeDistrict(DeleteOfficeDistrictRequest request) {
        return DataResult.Success(officeDistrictService.deleteOfficeDistrict(request));
    }

    /**
     * 检查写字楼战区名字是否存在
     *
     * @param request
     */
    @Override
    public DataResult<Boolean> checkOfficeDistrictName(CheckOfficeDistrictNameRequest request) {
        return DataResult.Success(officeDistrictService.checkOfficeDistrictName(request));
    }

    /**
     * 获取所有写字楼战区
     *
     * @param request
     */
    @Override
    public DataResult<List<OfficeDistrictPo>> getAllOfficeDistrict(GetAllOfficeDistrictRequest request) {
        return DataResult.Success(officeDistrictService.searchOfficeDistrict(request));
    }

    /**
     * 根据id查询写字楼战区
     *
     * @param request
     */
    @Override
    public DataResult<OfficeDistrictPo> getOfficeDistrictById(GetOfficeDistrictByIdRequest request) {
        return DataResult.Success(officeDistrictService.getOfficeDistrictById(request));
    }

    /**
     * 搜索所有住宅战区
     *
     * @param request
     */
    @Override
    public DataResult<PageInfo<OfficeDistrictPo>> searchByCriteriaForPage(SearchOfficeDistrictRequest request) {
        return DataResult.Success(officeDistrictService.searchByCriteriaForPage(request));
    }
}
