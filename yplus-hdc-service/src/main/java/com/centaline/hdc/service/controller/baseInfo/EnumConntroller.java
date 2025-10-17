package com.centaline.hdc.service.controller.baseInfo;

import com.centaline.hdc.entity.dto.DataResult;
import com.centaline.hdc.entity.dto.request.enumItem.SearchEnumRequest;
import com.centaline.hdc.entity.po.enumItem.EnumPo;
import com.centaline.hdc.service.service.baseInfo.EnumService;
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
 * 枚举
 * */
@Slf4j
@Controller
@RequestMapping("enum")
@Api(tags="枚举")
public class EnumConntroller {
    @Autowired
    private EnumService enumService;

    /**
     * 枚举搜索
     */
    @ApiOperation(value = "枚举搜索")
    @PostMapping("searchEnum")
    @ResponseBody
    public DataResult<List<EnumPo>> searchEnum(@RequestBody SearchEnumRequest request) {
        return DataResult.Success(enumService.searchEnum(request));
    }
}
