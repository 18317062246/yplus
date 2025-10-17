package com.centaline.hdc.dubbo.impl.baseinfo;

import com.centaline.hdc.entity.dto.request.store.*;
import com.github.pagehelper.PageInfo;
import com.centaline.hdc.entity.dto.DataResult;
import com.centaline.hdc.entity.po.baseInfo.StorePo;

/**
 * 门店服务
 * */
public interface IStoreDubboService {
    /**
     * 门店搜索
     */
    DataResult<PageInfo<StorePo>> searchStore(SearchStoreRequest request);

    /**
     * 检查门店名是否重复
     */
    DataResult<Boolean> checkStoreName(CheckStoreNameRequest request);

    /**
     * 根据门店id删除门店信息
     */
    DataResult<Integer> deleteStore(DeleteStoreRequest request);


    /**
     * 添加门店信息
     */
    DataResult<Integer> addStore(AddStoreRequest request);

    /**
     * 修改门店信息
     */
    DataResult<Integer> updateStore(UpdateStoreRequest request);


    /**
     * 根据id查找门店信息
     */
    DataResult<StorePo> getStoreById(GetStoreByIdRequest request);
}
