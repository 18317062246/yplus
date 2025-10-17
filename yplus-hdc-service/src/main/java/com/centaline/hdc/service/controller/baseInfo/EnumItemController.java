package com.centaline.hdc.service.controller.baseInfo;

import com.centaline.hdc.entity.dto.DataResult;
import com.centaline.hdc.entity.dto.request.enumItem.*;
import com.centaline.hdc.entity.po.enumItem.EnumItemPo;
import com.centaline.hdc.entity.po.enumItem.EnumItemRelationPo;
import com.centaline.hdc.service.handler.VerifyAPlusPermissions;
import com.centaline.hdc.service.service.baseInfo.EnumItemService;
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
 * 枚举项
 * */
@Slf4j
@Controller
@RequestMapping("enumItem")
@Api(tags="枚举项")
public class EnumItemController {
    @Autowired
    private EnumItemService enumItemService;

    @ApiOperation(value = "批量添加枚举项")
    @PostMapping("batchAddEnumItem")
    @ResponseBody
    @VerifyAPlusPermissions(code = "nav.hdc.sys-dictionary")
    public DataResult<Boolean> batchAddEnumItem(@RequestBody BatchAddEnumItemRequest request) {
        return DataResult.Success(enumItemService.batchAddEnumItem(request));
    }

    @ApiOperation(value = "批量修改、删除枚举项")
    @PostMapping("batchDeleteAndUpdateEnumItem")
    @ResponseBody
    @VerifyAPlusPermissions(code = "nav.hdc.sys-dictionary")
    public DataResult<Boolean> batchDeleteAndUpdateEnumItem(@RequestBody BatchDeleteAndUpdateEnumItemRequest request) {
        return DataResult.Success(enumItemService.batchDeleteAndUpdateEnumItem(request));
    }

    @ApiOperation(value = "枚举项搜索")
    @PostMapping("searchEnumItem")
    @ResponseBody
    @VerifyAPlusPermissions(code = "nav.hdc.sys-dictionary")
    public DataResult<List<EnumItemPo>> searchEnumItem(@RequestBody SearchEnumItemRequest request) {
        return DataResult.Success(enumItemService.searchEnumItem(request));
    }

    @ApiOperation(value = "检查枚举项名字是否存在")
    @PostMapping("checkEnumItemName")
    @ResponseBody
    public DataResult<Boolean> checkEnumItemName(@RequestBody CheckEnumItemNameRequest request) {
        return DataResult.Success(enumItemService.checkEnumItemName(request));
    }

    @ApiOperation(value = "枚举项关联关系搜索")
    @PostMapping("searchEnumItemRelationByCriteria")
    @ResponseBody
    @VerifyAPlusPermissions(code = "nav.hdc.sys-dictionary")
    public DataResult<List<EnumItemRelationPo>> searchEnumItemRelationByCriteria(@RequestBody SearchEnumItemRelationByCriteriaRequest request) {
        return DataResult.Success(enumItemService.searchEnumItemRelationByCriteria(request));
    }

    @ApiOperation(value = "枚举项关联关系修改")
    @PostMapping("updateEnumItemRelationList")
    @ResponseBody
    @VerifyAPlusPermissions(code = "nav.hdc.sys-dictionary")
    public DataResult<Integer> updateEnumItemRelationList(@RequestBody UpdateEnumItemRelationListRequest request) {
        return DataResult.Success(enumItemService.updateEnumItemRelationList(request));
    }
}
