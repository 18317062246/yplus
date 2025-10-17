package com.centaline.hdc.service.controller.baseInfo;

import com.centaline.hdc.service.service.baseInfo.RecycleBinService;
import com.github.pagehelper.PageInfo;
import com.centaline.hdc.entity.dto.DataResult;
import com.centaline.hdc.entity.dto.request.recycleBin.BatchDeleteHouseRequest;
import com.centaline.hdc.entity.dto.request.recycleBin.BatchRestoreHouseRequest;
import com.centaline.hdc.entity.dto.request.recycleBin.SearchRecycleBinRequest;
import com.centaline.hdc.entity.po.baseInfo.RecycleBinPo;
import com.centaline.hdc.service.handler.VerifyAPlusPermissions;
import io.swagger.annotations.Api;
import io.swagger.annotations.ApiOperation;
import lombok.extern.slf4j.Slf4j;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Controller;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.ResponseBody;

import java.util.List;

/**
 * 回收站服务接口
 * */
@Slf4j
@Controller
@RequestMapping("recycleBin")
@Api(tags="回收站")
public class RecycleBinController {

    @Autowired
    private RecycleBinService recycleBinService;

    /**
     * 回收站搜索
     */
    @ApiOperation(value = "回收站搜索")
    @PostMapping("searchRecycleBin")
    @ResponseBody
    @VerifyAPlusPermissions(code = "nav.hdc.recycle-bin")
    public DataResult<PageInfo<RecycleBinPo>> searchRecycleBin(@RequestBody SearchRecycleBinRequest request) {
        return DataResult.Success(recycleBinService.searchRecycleBin(request));
    }

    /**
     * 批量删除房源
     */
    @ApiOperation(value = "批量删除房源")
    @PostMapping("batchDeleteHouse")
    @ResponseBody
    @VerifyAPlusPermissions(code = "hdc.recycle-bin.house.delete")
    public DataResult<Integer> batchDeleteHouse(@RequestBody BatchDeleteHouseRequest request) {
        return DataResult.Success(recycleBinService.batchDeleteHouse(request));
    }

    /**
     * 批量恢复房源
     */
    @ApiOperation(value = "批量恢复房源")
    @PostMapping("batchRestoreHouse")
    @ResponseBody
    @VerifyAPlusPermissions(code = "hdc.recycle-bin.house.recovery")
    public DataResult<Integer> batchRestoreHouse(@RequestBody BatchRestoreHouseRequest request) {
        return DataResult.Success(recycleBinService.batchRestoreHouse(request));
    }
}