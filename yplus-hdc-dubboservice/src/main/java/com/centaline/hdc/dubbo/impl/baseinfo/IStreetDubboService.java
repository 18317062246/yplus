package com.centaline.hdc.dubbo.impl.baseinfo;

import com.centaline.hdc.entity.dto.request.street.*;
import com.github.pagehelper.PageInfo;
import com.centaline.hdc.entity.dto.DataResult;
import com.centaline.hdc.entity.po.baseInfo.StreetPo;

/**
 * 街道服务
 * */
public interface IStreetDubboService {
    /**
     * 根据id查找街道信息
     */
    DataResult<StreetPo> getStreetById(GetStreetByIdRequest request);

    /**
     * 添加街道信息
     */
    DataResult<Integer> addStreet(AddStreetRequest request);

    /**
     * 更新街道信息
     */
    DataResult<Integer> updateStreet(UpdateStreetRequest request);

    /**
     * 根据街道id列表批量删除街道
     */
    DataResult<Integer> deleteStreetById(DeleteStreetByIdRequest request);

    /**
     * 搜索街道
     */
    DataResult<PageInfo<StreetPo>> searchStreet(SearchStreetRequest request);
}