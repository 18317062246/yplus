package com.centaline.hdc.service.dubbo.baseInfo;

import com.centaline.hdc.entity.dto.request.gscope.*;
import com.centaline.hdc.service.handler.VerifyAPlusPermissions;
import com.github.pagehelper.PageInfo;
import com.centaline.hdc.dubbo.impl.baseinfo.IGscopeDubboService;
import com.centaline.hdc.entity.dto.DataResult;
import com.centaline.hdc.entity.po.baseInfo.GscopePo;
import com.centaline.hdc.service.service.baseInfo.GscopeService;
import org.apache.dubbo.config.annotation.DubboService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Component;

import java.math.BigDecimal;
import java.util.List;

@Component
@DubboService(interfaceClass = IGscopeDubboService.class)
public class GscopeDubboService implements IGscopeDubboService {
    @Autowired
    private GscopeService gscopeService;

    /**
     * 增加板块
     */
    @Override
    @VerifyAPlusPermissions(code = "hdc.sys-dictionary.geographical-plate.edit")
    public DataResult<Integer> addGscope(AddGscopeRequest request) {
        return DataResult.Success(gscopeService.addGscope(request));
    }

    /**
     * 根据ID删除板块信息
     */
    @Override
    @VerifyAPlusPermissions(code = "hdc.sys-dictionary.geographical-plate.edit")
    public DataResult<Integer> deleteGscopeById(DeleteGscopeByIdRequest request) {
        return DataResult.Success(gscopeService.deleteGscopeById(request));
    }

    /**
     * 根据板块ID查找板块信息
     */
    @Override
    public DataResult<GscopePo> getGscopeById(GetGscopeByIdRequest request) {
        return DataResult.Success(gscopeService.getGscopeById(request));
    }

    /**
     * 搜索板块
     */
    @Override
    public DataResult<PageInfo<GscopePo>> searchGscope(SearchGscopeRequest request) {
        return DataResult.Success(gscopeService.searchGscope(request));
    }


    /**
     * 根据城市ID和板块ID更新板块信息
     */
    @Override
    @VerifyAPlusPermissions(code = "hdc.sys-dictionary.geographical-plate.edit")
    public DataResult<Integer> updateGscope(UpdateGscopeRequest request) {
        return DataResult.Success(gscopeService.updateGscope(request));
    }

    /**
     * 检查板块名字是否存在
     */
    @Override
    public DataResult<Boolean> checkGscopeName(CheckGscopeNameRequest request) {
        return DataResult.Success(gscopeService.checkGscopeName(request));
    }

    /**
     * 通过行政区ID查询板块信息
     */
    @Override
    public DataResult<List<GscopePo>> getGScopeByDistrictId(GetGscopeByDistrictIdRequest request) {
        return DataResult.Success(gscopeService.getGScopeByDistrictId(request));
    }

    /**
     * 通过坐标获取所属板块/行政区
     */
    @Override
    public DataResult<GscopePo> getGscopeByLatLong(GetGscopeByLatLongRequest request){
        return DataResult.Success(gscopeService.getGscopeByLatLong(request));
    }

}