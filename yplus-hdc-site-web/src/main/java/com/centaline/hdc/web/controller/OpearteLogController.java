package com.centaline.hdc.web.controller;

import com.github.pagehelper.PageInfo;
import com.centaline.hdc.dubbo.impl.baseinfo.IEnumItemDubboService;
import com.centaline.hdc.dubbo.impl.baseinfo.IOperationLogDubboService;
import com.centaline.hdc.entity.dto.DataResult;
import com.centaline.hdc.entity.dto.request.enumItem.SearchEnumItemRequest;
import com.centaline.hdc.entity.dto.request.operationLog.SearchOperationLogRequest;
import com.centaline.hdc.entity.po.enumItem.EnumItemPo;
import com.centaline.hdc.entity.po.operationLog.OperationLogPo;
import com.centaline.hdc.utils.ConstantUtils;
import org.apache.dubbo.config.annotation.DubboReference;
import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.web.bind.annotation.*;

import javax.servlet.http.HttpServletRequest;
import java.util.List;

@Controller
@RequestMapping("opeartelog")
public class OpearteLogController {

    @DubboReference(interfaceClass = IOperationLogDubboService.class, registry = ConstantUtils.DUBBO_HDC)
    private IOperationLogDubboService operationLogDubboService;

    @DubboReference(interfaceClass = IEnumItemDubboService.class, registry = ConstantUtils.DUBBO_HDC)
    private IEnumItemDubboService enumItemDubboService;

    @GetMapping("index")
    public String operateLog(HttpServletRequest request, Model model){
        String inCentaSpace = request.getParameter("inCentaSpace");
        model.addAttribute("inCentaSpace", inCentaSpace);
        return "operateLogManage/index";
    }

    @PostMapping("searchOperateLog")
    @ResponseBody
    public DataResult<PageInfo<OperationLogPo>> searchOperateLog (@RequestBody SearchOperationLogRequest request){
        return operationLogDubboService.searchOperationLog(request);
    }


    @PostMapping("enumItemList")
    @ResponseBody
    public DataResult<List<EnumItemPo>> queryPropertyUsageList(@RequestBody SearchEnumItemRequest request){
        DataResult<List<EnumItemPo>> results= enumItemDubboService.searchEnumItem(request);
        return results;
    }

    @PostMapping("searchRelationByItemID")
    @ResponseBody
    public DataResult<List<EnumItemPo>> searchRelationByItemID(@RequestBody SearchEnumItemRequest request){
        DataResult<List<EnumItemPo>> results= enumItemDubboService.searchRelationByItemID(request);
        return results;
    }
}
