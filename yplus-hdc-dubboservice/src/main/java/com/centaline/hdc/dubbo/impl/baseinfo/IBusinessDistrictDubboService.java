package com.centaline.hdc.dubbo.impl.baseinfo;

import com.centaline.hdc.entity.dto.request.businessDistrict.*;
import com.github.pagehelper.PageInfo;
import com.centaline.hdc.entity.dto.DataResult;
import com.centaline.hdc.entity.po.baseInfo.BusinessDistrictPo;
import com.centaline.hdc.entity.po.enumItem.EnumItemPo;

import java.util.List;

/**
 * 业务行政区
 * */
public interface IBusinessDistrictDubboService {
    /**
     * 添加业务行政区
     */
    DataResult<Boolean> addBusinessDistrict(AddBusinessDistrictRequest request);

    /**
     * 更新业务行政区
     */
    DataResult<Boolean> updateBusinessDistrict(UpdateBusinessDistrictRequest request);

    /**
     * 根据id更新业务行政区
     */
    DataResult<Boolean> deleteBusinessDistrict(DeleteBusinessDistrictRequest request);


    /**
     * 检查业务行政区名字是否存在
     */
    DataResult<Boolean> checkBusinessDistrictName(CheckBusinessDistrictNameRequest request);

    /**
     * 获取所有业务行政区
     */
    DataResult<List<BusinessDistrictPo>> getAllBusinessDistrict(GetAllBusinessDistrictRequest request);

    /**
     * 搜索所有业务行政区
     */
    DataResult<PageInfo<BusinessDistrictPo>> searchBusinessDistrict(SearchBusinessDistrictRequest request);

    /**
     * 根据id查询业务行政区
     */
    DataResult<BusinessDistrictPo> getBusinessDistrictById(GetBusinessDistrictByIdRequest request);

    /**
     * 根据住宅战区id查询房源类型
     */
    DataResult<List<EnumItemPo>> selectDistrictTypes(GetBusinessDistrictByIdRequest request);
}