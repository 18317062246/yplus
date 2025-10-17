package com.centaline.hdc.service.dubbo.baseInfo;

import com.centaline.hdc.entity.dto.request.operationLog.AddOperationLogRequest;
import com.centaline.hdc.service.handler.VerifyAPlusPermissions;
import com.github.pagehelper.PageInfo;
import com.centaline.hdc.dubbo.impl.baseinfo.IOperationLogDubboService;
import com.centaline.hdc.entity.dto.DataResult;
import com.centaline.hdc.entity.dto.request.operationLog.SearchOperationLogRequest;
import com.centaline.hdc.entity.po.operationLog.OperationLogPo;
import com.centaline.hdc.service.service.baseInfo.OperationLogService;
import com.centaline.hdc.service.service.dubbo.APermissionService;
import org.apache.dubbo.config.annotation.DubboService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Component;

@Component
@DubboService(interfaceClass = IOperationLogDubboService.class)
public class OperationLogDubboService implements IOperationLogDubboService {
    @Autowired
    private OperationLogService operationLogService;

    @Autowired
    private APermissionService aPermissionService;

    /**
     * 查询
     */
    @Override
    @VerifyAPlusPermissions(code = "nav.hdc.log")
    public DataResult<PageInfo<OperationLogPo>> searchOperationLog(SearchOperationLogRequest request) {
        return DataResult.Success(operationLogService.searchByCriteria(request));
    }

    /**
     * 新增
     */
    public DataResult<Boolean> addOperationLog(AddOperationLogRequest request) {
        try {
            operationLogService.insert(request.getModuleType(), request.getOperationItem(), request.getOperationType(), request.getOperationContent());
            return DataResult.Success(true);
        } catch (Exception e) {
            return DataResult.Success(false);
        }
    }
}