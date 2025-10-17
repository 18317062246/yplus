package com.centaline.hdc.dubbo.impl.baseinfo;

import com.centaline.hdc.entity.dto.request.operationLog.AddOperationLogRequest;
import com.github.pagehelper.PageInfo;
import com.centaline.hdc.entity.dto.DataResult;
import com.centaline.hdc.entity.dto.request.operationLog.SearchOperationLogRequest;
import com.centaline.hdc.entity.po.operationLog.OperationLogPo;

/**
 * 操作日志服务
 * */
public interface IOperationLogDubboService {
    /**
     * 查询
     */
    DataResult<PageInfo<OperationLogPo>> searchOperationLog(SearchOperationLogRequest request);

    /**
     * 添加
     */
    DataResult<Boolean> addOperationLog(AddOperationLogRequest request);
}
