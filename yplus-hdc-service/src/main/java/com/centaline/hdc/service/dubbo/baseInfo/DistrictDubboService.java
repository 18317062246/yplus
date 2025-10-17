package com.centaline.hdc.service.dubbo.baseInfo;

import com.centaline.hdc.entity.dto.request.district.*;
import com.centaline.hdc.service.handler.VerifyAPlusPermissions;
import com.github.pagehelper.PageInfo;
import com.centaline.hdc.dubbo.impl.baseinfo.IDistrictDubboService;
import com.centaline.hdc.entity.dto.DataResult;
import com.centaline.hdc.entity.po.baseInfo.DistrictPo;
import com.centaline.hdc.service.service.baseInfo.DistrictService;
import org.apache.dubbo.config.annotation.DubboService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Component;

import java.util.List;

@Component
@DubboService(interfaceClass = IDistrictDubboService.class)
public class DistrictDubboService  implements IDistrictDubboService {
    @Autowired
    private DistrictService districtService;

    /**
     * 根据行政区ID查找行政区
     */
    @Override
    public DataResult<DistrictPo> getDistrictById(GetDistrictByIdRequest request) {
        return DataResult.Success(districtService.getDistrictById(request));
    }

    /**
     * 添加行政区
     */
    @Override
    @VerifyAPlusPermissions(code = "hdc.sys-dictionary.district-type.edit")
    public DataResult<Integer> addDistrict(AddDistrictRequest request) {
        return DataResult.Success(districtService.addDistrict(request));
    }

    /**
     * 根据ID更新行政区信息
     */
    @Override
    @VerifyAPlusPermissions(code = "hdc.sys-dictionary.district-type.edit")
    public DataResult<Integer> updateDistrict(UpdateDistrictRequest request) {
        return DataResult.Success(districtService.updateDistrict(request));
    }

    /**
     * 行政区搜索
     */
    @Override
    public DataResult<PageInfo<DistrictPo>> searchDistrict(SearchDistrictRequest request) {
        return DataResult.Success(districtService.searchDistrict(request));
    }

    /**
     * 获取行政区
     */
    @Override
    public DataResult<List<DistrictPo>> getAllDistrict(GetAllDistrictRequest request) {
        return DataResult.Success(districtService.getAllDistrict(request));
    }

    /**
     * 根据行政区ID删除行政区
     */
    @Override
    @VerifyAPlusPermissions(code = "hdc.sys-dictionary.district-type.edit")
    public DataResult<Integer> deleteDistrictById(DeleteDistrictByIdRequest request) {
        return DataResult.Success(districtService.deleteDistrictById(request));
    }

    /**
     * 检查行政区名字是否存在
     */
    @Override
    public DataResult<Boolean> checkDistrictName(CheckDistrictNameRequest request) {
        return DataResult.Success(districtService.checkDistrictName(request));
    }
}
