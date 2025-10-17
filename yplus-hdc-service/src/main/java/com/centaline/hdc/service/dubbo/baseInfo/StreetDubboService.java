package com.centaline.hdc.service.dubbo.baseInfo;

import com.centaline.hdc.entity.dto.request.street.*;
import com.centaline.hdc.service.service.baseInfo.StreetService;
import com.github.pagehelper.PageInfo;
import com.centaline.hdc.dubbo.impl.baseinfo.IStreetDubboService;
import com.centaline.hdc.entity.dto.DataResult;
import com.centaline.hdc.entity.po.baseInfo.StreetPo;
import org.apache.dubbo.config.annotation.DubboService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Component;

@Component
@DubboService(interfaceClass = IStreetDubboService.class)
public class StreetDubboService implements IStreetDubboService {
    @Autowired
    private StreetService streetService;

    /**
     * 根据id查找街道信息
     */
    @Override
    public DataResult<StreetPo> getStreetById(GetStreetByIdRequest request) {
        return DataResult.Success(streetService.getStreetById(request));
    }

    /**
     * 添加街道信息
     */
    @Override
    public DataResult<Integer> addStreet(AddStreetRequest request) {
        return DataResult.Success(streetService.addStreet(request));
    }

    /**
     * 更新街道信息
     */
    @Override
    public DataResult<Integer> updateStreet(UpdateStreetRequest request) {
        return DataResult.Success(streetService.updateStreet(request));
    }

    /**
     * 根据街道id列表批量删除街道
     */
    @Override
    public DataResult<Integer> deleteStreetById(DeleteStreetByIdRequest request) {
        return DataResult.Success(streetService.deleteStreetById(request));
    }

    /**
     * 搜索街道
     */
    @Override
    public DataResult<PageInfo<StreetPo>> searchStreet(SearchStreetRequest request) {
        return DataResult.Success(streetService.searchStreet(request));
    }
}
