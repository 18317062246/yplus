package com.centaline.hdc.dubbo.impl.baseinfo;

import com.github.pagehelper.PageInfo;
import com.centaline.hdc.entity.dto.DataResult;
import com.centaline.hdc.entity.dto.request.recycleBin.BatchDeleteHouseRequest;
import com.centaline.hdc.entity.dto.request.recycleBin.BatchRestoreHouseRequest;
import com.centaline.hdc.entity.dto.request.recycleBin.SearchRecycleBinRequest;
import com.centaline.hdc.entity.po.baseInfo.RecycleBinPo;

import java.util.List;

/**
 * 回收站服务接口
 * */
public interface IRecycleBinDubboService {

    /**
     * 回收站搜索
     */
    DataResult<PageInfo<RecycleBinPo>> searchRecycleBin(SearchRecycleBinRequest request);


    /**
     * 批量删除房源
     */
    DataResult<Integer> batchDeleteHouse(BatchDeleteHouseRequest request);

    /**
     * 批量恢复房源
     */
    DataResult<Integer> batchRestoreHouse(BatchRestoreHouseRequest request);
}