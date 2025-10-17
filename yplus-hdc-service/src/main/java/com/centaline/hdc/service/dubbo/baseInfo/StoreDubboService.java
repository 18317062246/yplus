package com.centaline.hdc.service.dubbo.baseInfo;

import com.centaline.hdc.entity.dto.request.store.*;
import com.centaline.hdc.service.handler.VerifyAPlusPermissions;
import com.centaline.hdc.service.service.baseInfo.StoreService;
import com.github.pagehelper.PageInfo;
import com.centaline.hdc.dubbo.impl.baseinfo.IStoreDubboService;
import com.centaline.hdc.entity.dto.DataResult;
import com.centaline.hdc.entity.po.baseInfo.StorePo;
import com.centaline.hdc.service.service.dubbo.APermissionService;
import org.apache.dubbo.config.annotation.DubboService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Component;

@Component
@DubboService(interfaceClass = IStoreDubboService.class)
public class StoreDubboService implements IStoreDubboService {
    @Autowired
    private StoreService storeService;
    @Autowired
    private APermissionService aPermissionService;

    /**
     * 门店搜索
     */
    @Override
    @VerifyAPlusPermissions(code = "nav.hdc.store.manager")
    public DataResult<PageInfo<StorePo>> searchStore(SearchStoreRequest request) {
        return DataResult.Success(storeService.searchStore(request));
    }

    /**
     * 检查门店名是否重复
     */
    @Override
    public DataResult<Boolean> checkStoreName(CheckStoreNameRequest request) {
        return DataResult.Success(storeService.checkStoreName(request));
    }

    /**
     * 根据门店id删除门店信息
     */
    @Override
    @VerifyAPlusPermissions(code = "nav.hdc.store.manager.edit")
    public DataResult<Integer> deleteStore(DeleteStoreRequest request) {
        return DataResult.Success(storeService.deleteStore(request));
    }


    /**
     * 添加门店信息
     */
    @Override
    @VerifyAPlusPermissions(code = "nav.hdc.store.manager.edit")
    public DataResult<Integer> addStore(AddStoreRequest request) {
        return DataResult.Success(storeService.addStore(request));
    }

    /**
     * 修改门店信息
     */
    @Override
    @VerifyAPlusPermissions(code = "nav.hdc.store.manager.edit")
    public DataResult<Integer> updateStore(UpdateStoreRequest request) {
        return DataResult.Success(storeService.updateStore(request));
    }


    /**
     * 根据id查找门店信息
     */
    @Override
    @VerifyAPlusPermissions(code = "nav.hdc.store.manager")
    public DataResult<StorePo> getStoreById(GetStoreByIdRequest request) {
        return DataResult.Success(storeService.getStoreById(request));
    }
}
