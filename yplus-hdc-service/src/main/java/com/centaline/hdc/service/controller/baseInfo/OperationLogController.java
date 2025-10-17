package com.centaline.hdc.service.controller.baseInfo;

import com.centaline.hdc.service.handler.VerifyAPlusPermissions;
import com.github.pagehelper.PageInfo;
import com.centaline.hdc.entity.dto.DataResult;
import com.centaline.hdc.entity.dto.request.operationLog.SearchOperationLogRequest;
import com.centaline.hdc.entity.po.operationLog.OperationLogPo;
import com.centaline.hdc.service.service.baseInfo.OperationLogService;
import io.swagger.annotations.Api;
import io.swagger.annotations.ApiOperation;
import lombok.extern.slf4j.Slf4j;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Controller;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.ResponseBody;

/**
 * 操作日志服务
 * */
@Slf4j
@Controller
@RequestMapping("operationLog")
@Api(tags="操作日志")
public class OperationLogController {
    @Autowired
    private OperationLogService operationLogService;

    /**
     * 查询
     */
    @ApiOperation(value = "查询")
    @PostMapping("searchByCriteria")
    @ResponseBody
    @VerifyAPlusPermissions(code = "nav.hdc.log")
    public DataResult<PageInfo<OperationLogPo>> searchOperationLog(@RequestBody SearchOperationLogRequest request) {
        return DataResult.Success(operationLogService.searchByCriteria(request));
    }
}