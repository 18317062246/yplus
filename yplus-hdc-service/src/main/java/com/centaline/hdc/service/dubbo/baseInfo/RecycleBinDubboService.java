package com.centaline.hdc.service.dubbo.baseInfo;

import com.centaline.hdc.service.handler.VerifyAPlusPermissions;
import com.centaline.hdc.service.service.baseInfo.RecycleBinService;
import com.github.pagehelper.PageInfo;
import com.centaline.hdc.dubbo.impl.baseinfo.IRecycleBinDubboService;
import com.centaline.hdc.entity.dto.DataResult;
import com.centaline.hdc.entity.dto.request.recycleBin.BatchDeleteHouseRequest;
import com.centaline.hdc.entity.dto.request.recycleBin.BatchRestoreHouseRequest;
import com.centaline.hdc.entity.dto.request.recycleBin.SearchRecycleBinRequest;
import com.centaline.hdc.entity.po.baseInfo.RecycleBinPo;
import org.apache.dubbo.config.annotation.DubboService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Component;

import java.util.List;

@Component
@DubboService(interfaceClass = IRecycleBinDubboService.class)
public class RecycleBinDubboService implements IRecycleBinDubboService {
    @Autowired
    private RecycleBinService recycleBinService;

    /**
     * 回收站搜索
     */
    @Override
    @VerifyAPlusPermissions(code = "nav.hdc.recycle-bin")
    public DataResult<PageInfo<RecycleBinPo>> searchRecycleBin(SearchRecycleBinRequest request) {
        return DataResult.Success(recycleBinService.searchRecycleBin(request));
    }
    /**
     * 批量删除房源
     */
    @Override
    @VerifyAPlusPermissions(code = "hdc.recycle-bin.house.delete")
    public DataResult<Integer> batchDeleteHouse(BatchDeleteHouseRequest request) {
        return DataResult.Success(recycleBinService.batchDeleteHouse(request));
    }

    /**
     * 批量恢复房源
     */
    @Override
    @VerifyAPlusPermissions(code = "hdc.recycle-bin.house.recovery")
    public DataResult<Integer> batchRestoreHouse(BatchRestoreHouseRequest request) {
        return DataResult.Success(recycleBinService.batchRestoreHouse(request));
    }
}
