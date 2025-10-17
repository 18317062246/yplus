package com.centaline.hdc.service.controller.baseInfo;

import com.centaline.hdc.entity.dto.request.street.*;
import com.centaline.hdc.service.service.baseInfo.StreetService;
import com.github.pagehelper.PageInfo;
import com.centaline.hdc.entity.dto.DataResult;
import com.centaline.hdc.entity.po.baseInfo.StreetPo;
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
 * 街道服务
 * */
@Slf4j
@Controller
@RequestMapping("street")
@Api(tags="街道")
public class StreetController {
    @Autowired
    private StreetService streetService;
    /**
     * 根据id查找街道信息
     */
    @ApiOperation(value = "根据id查找街道信息")
    @PostMapping("getStreetById")
    @ResponseBody
    public DataResult<StreetPo> getStreetById(@RequestBody GetStreetByIdRequest request) {
        return DataResult.Success(streetService.getStreetById(request));
    }

    /**
     * 添加街道信息
     */
    @ApiOperation(value = "添加街道信息")
    @PostMapping("addStreet")
    @ResponseBody
    public DataResult<Integer> addStreet(@RequestBody AddStreetRequest request) {
        return DataResult.Success(streetService.addStreet(request));
    }

    /**
     * 更新街道信息
     */
    @ApiOperation(value = "更新街道信息")
    @PostMapping("updateStreet")
    @ResponseBody
    public DataResult<Integer> updateStreet(@RequestBody UpdateStreetRequest request) {
        return DataResult.Success(streetService.updateStreet(request));
    }

    /**
     * 根据街道id列表批量删除街道
     */
    @ApiOperation(value = "根据街道id列表批量删除街道")
    @PostMapping("deleteStreetById")
    @ResponseBody
    public DataResult<Integer> deleteStreetById(@RequestBody DeleteStreetByIdRequest request) {
        return DataResult.Success(streetService.deleteStreetById(request));
    }

    /**
     * 搜索街道
     */
    @ApiOperation(value = "搜索街道")
    @PostMapping("searchStreet")
    @ResponseBody
    public DataResult<PageInfo<StreetPo>> searchStreet(@RequestBody SearchStreetRequest request) {
        return DataResult.Success(streetService.searchStreet(request));
    }
}
