package com.centaline.hdc.service.dubbo.baseInfo;

import com.centaline.hdc.entity.dto.request.businessDistrict.*;
import com.centaline.hdc.service.handler.VerifyAPlusPermissions;
import com.github.pagehelper.PageInfo;
import com.centaline.hdc.dubbo.impl.baseinfo.IBusinessDistrictDubboService;
import com.centaline.hdc.entity.dto.DataResult;
import com.centaline.hdc.entity.po.baseInfo.BusinessDistrictPo;
import com.centaline.hdc.entity.po.enumItem.EnumItemPo;
import com.centaline.hdc.service.service.baseInfo.BusinessDistrictService;
import org.apache.dubbo.config.annotation.DubboService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Component;

import java.util.List;

@Component
@DubboService(interfaceClass = IBusinessDistrictDubboService.class)
public class BusinessDistrictDubboService implements IBusinessDistrictDubboService {

    @Autowired
    private BusinessDistrictService businessDistrictService;

    /**
     * 添加住宅战区
     */
    @Override
    @VerifyAPlusPermissions(code = "hdc.sys-dictionary.district.edit")
    public DataResult<Boolean> addBusinessDistrict(AddBusinessDistrictRequest request) {
        return DataResult.Success(businessDistrictService.addBusinessDistrict(request));
    }

    /**
     * 更新住宅战区
     */
    @Override
    @VerifyAPlusPermissions(code = "hdc.sys-dictionary.district.edit")
    public DataResult<Boolean> updateBusinessDistrict(UpdateBusinessDistrictRequest request) {
        return DataResult.Success(businessDistrictService.updateBusinessDistrict(request));
    }


    /**
     * 根据id更新住宅战区
     */
    @Override
    @VerifyAPlusPermissions(code = "hdc.sys-dictionary.district.edit")
    public DataResult<Boolean> deleteBusinessDistrict(DeleteBusinessDistrictRequest request) {
        return DataResult.Success(businessDistrictService.deleteBusinessDistrict(request));
    }


    /**
     * 检查住宅战区名字是否存在
     */
    @Override
    public DataResult<Boolean> checkBusinessDistrictName(CheckBusinessDistrictNameRequest request) {
        return DataResult.Success(businessDistrictService.checkBusinessDistrictName(request));
    }


    /**
     * 获取所有住宅战区
     */
    @Override
    public DataResult<List<BusinessDistrictPo>> getAllBusinessDistrict(GetAllBusinessDistrictRequest request) {
        return DataResult.Success(businessDistrictService.searchBusinessDistrict(request));
    }


    /**
     * 搜索所有住宅战区
     */
    @Override
    public DataResult<PageInfo<BusinessDistrictPo>> searchBusinessDistrict(SearchBusinessDistrictRequest request) {
        return DataResult.Success(businessDistrictService.searchBusinessDistrict(request));
    }


    /**
     * 根据id查询住宅战区
     */
    @Override
    public DataResult<BusinessDistrictPo> getBusinessDistrictById(GetBusinessDistrictByIdRequest request) {
        return DataResult.Success(businessDistrictService.getBusinessDistrictById(request));
    }

    /**
     * 根据住宅战区id查询房源类型
     *
     * @param request
     */
    @Override
    public DataResult<List<EnumItemPo>> selectDistrictTypes(GetBusinessDistrictByIdRequest request) {
        return DataResult.Success(businessDistrictService.selectDistrictTypes(request));
    }
}