package com.centaline.hdc.service.service.baseInfo;

import com.centaline.hdc.entity.dto.request.store.*;
import com.github.pagehelper.PageInfo;
import com.centaline.hdc.entity.dto.ResultCode;
import com.centaline.hdc.entity.enums.FunctionModuleEnum;
import com.centaline.hdc.entity.enums.OperationItemEnum;
import com.centaline.hdc.entity.enums.OpertionTypeEnum;
import com.centaline.hdc.entity.po.baseInfo.StorePo;
import com.centaline.hdc.entity.po.criteria.StoreCriteria;
import com.centaline.hdc.service.config.ServiceAppConfig;
import com.centaline.hdc.service.dao.baseInfo.StoreDao;
import org.springframework.beans.BeanUtils;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

/**
 * 门店服务
 * */
@Service
public class StoreService {
    @Autowired
    private StoreDao storeDao;
    @Autowired
    private OperationLogService operationLogService;
    @Autowired
    private ServiceAppConfig serviceAppConfig;
    /**
     * 门店搜索
     */
    public PageInfo<StorePo> searchStore(SearchStoreRequest request) {
        StoreCriteria storeCriteria = new StoreCriteria();
        BeanUtils.copyProperties(request,storeCriteria);
        if(storeCriteria.getCityId()==null || storeCriteria.getCityId()==0) {
            storeCriteria.setCityId(serviceAppConfig.cityId);
        }
        return storeDao.searchStation(storeCriteria);
    }

    /**
     * 检查门店名是否重复
     */
    public boolean checkStoreName(CheckStoreNameRequest request) {
        return storeDao.checkStoreName(request);
    }

    /**
     * 根据门店id删除门店信息
     */
    public Integer deleteStore(DeleteStoreRequest request) {
        Integer integer = storeDao.deleteStore(request);
        operationLogService.insert(FunctionModuleEnum.DictionaryParam, OperationItemEnum.Store, OpertionTypeEnum.Delete, "删除门店:"+request.getStoreId());

        return integer;
    }

    /**
     * 添加门店信息
     */
    public Integer addStore(AddStoreRequest request) {
        CheckStoreNameRequest checkStoreNameRequest = new CheckStoreNameRequest();
        checkStoreNameRequest.setStoreId(request.getModel().getStoreID());
        checkStoreNameRequest.setStoreName(request.getModel().getStoreName());
        checkStoreNameRequest.setCityID(request.getModel().getCityID());
        Boolean checkName = storeDao.checkStoreName(checkStoreNameRequest);
        if (!checkName)
        {
            throw new RuntimeException(ResultCode.StoreExists.getCode().toString());
        }
        StorePo insert = storeDao.insert(request.getModel());
        operationLogService.insert(FunctionModuleEnum.DictionaryParam, OperationItemEnum.Store, OpertionTypeEnum.Add, String.format("添加门店：%s", request.getModel().getStoreName()));
        return insert.getStoreID();
    }

    /**
     * 修改门店信息
     */
    public Integer updateStore(UpdateStoreRequest request) {
        CheckStoreNameRequest checkStoreNameRequest = new CheckStoreNameRequest();
        checkStoreNameRequest.setStoreId(request.getModel().getStoreID());
        checkStoreNameRequest.setStoreName(request.getModel().getStoreName());
        Boolean checkName = storeDao.checkStoreName(checkStoreNameRequest);
        checkStoreNameRequest.setCityID(request.getModel().getCityID());
        if (!checkName) {
            throw new RuntimeException(ResultCode.StoreNotFound.getCode().toString());
        }

        StorePo storeInDb = storeDao.getById(request.getModel().getStoreID());
        if (storeInDb == null) {
            throw new RuntimeException(ResultCode.StoreExists.getCode().toString());
        }
        if (storeInDb.getUpdateTime() != null && storeInDb.getUpdateTime().getTime() > request.getModel().getUpdateTime().getTime()) {
            throw new RuntimeException(ResultCode.StoreOutofDate.getCode().toString());
        }
        Integer integer = storeDao.updateById(request.getModel());
        if (!request.getModel().getStoreName().equals(storeInDb.getStoreName())) {
            operationLogService.insert(FunctionModuleEnum.DictionaryParam, OperationItemEnum.Store, OpertionTypeEnum.Change, String.format("门店名:%->%s", storeInDb.getStoreName(), request.getModel().getStoreName()));
        }
        return integer;
    }

    /**
     * 根据id查找门店信息
     */
    public StorePo getStoreById(GetStoreByIdRequest request) {
        if (request.getStoreId() <= 0)
        {
            throw new RuntimeException(ResultCode.StoreNotFound.getCode().toString());
        }
        return storeDao.getById(request.getStoreId());
    }
}
