package com.centaline.hdc.dubbo.impl.baseinfo;

import com.centaline.hdc.entity.dto.request.gscope.*;
import com.github.pagehelper.PageInfo;
import com.centaline.hdc.entity.dto.DataResult;
import com.centaline.hdc.entity.po.baseInfo.GscopePo;

import java.util.List;

/**
 * 板块
 * */
public interface IGscopeDubboService {

    /**
     * 增加板块
     */
    DataResult<Integer> addGscope(AddGscopeRequest request);

    /**
     * 根据ID删除板块信息
     */
    DataResult<Integer> deleteGscopeById(DeleteGscopeByIdRequest request);

    /**
     * 根据板块ID查找板块信息
     */
    DataResult<GscopePo> getGscopeById(GetGscopeByIdRequest request);

    /**
     * 搜索板块
     */
    DataResult<PageInfo<GscopePo>> searchGscope(SearchGscopeRequest request);


    /**
     * 根据城市ID和板块ID更新板块信息
     */
    DataResult<Integer> updateGscope(UpdateGscopeRequest request);

    /**
     * 检查板块名字是否存在
     */
    DataResult<Boolean> checkGscopeName(CheckGscopeNameRequest request);


    /**
     * 通过行政区ID查询板块信息
     */
    DataResult<List<GscopePo>> getGScopeByDistrictId(GetGscopeByDistrictIdRequest request);

    /**
     * 通过坐标获取所属板块/行政区
     */
    DataResult<GscopePo> getGscopeByLatLong(GetGscopeByLatLongRequest request);
}
