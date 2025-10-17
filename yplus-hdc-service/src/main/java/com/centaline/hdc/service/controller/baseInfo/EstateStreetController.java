package com.centaline.hdc.service.controller.baseInfo;

import com.centaline.hdc.entity.dto.DataResult;
import com.centaline.hdc.entity.dto.request.estateStreet.AddOrUpdateEstateStreetRequest;
import com.centaline.hdc.entity.dto.request.estateStreet.GetEstateStreetByEstateIdRequest;
import com.centaline.hdc.entity.po.estate.EstateStreetPo;
import com.centaline.hdc.service.service.baseInfo.EstateStreetService;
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
 * 小区街道
 * */
@Slf4j
@Controller
@RequestMapping("estateStreet")
@Api(tags="小区街道")
public class EstateStreetController {

    @Autowired
    private EstateStreetService estateStreetService;

    /**
     * 根据estateid查找街道关联信息
     */
    @ApiOperation(value = "根据estateid查找街道关联信息")
    @PostMapping("getEstateStreetByEstateId")
    @ResponseBody
    public DataResult<List<EstateStreetPo>> getEstateStreetByEstateId(@RequestBody GetEstateStreetByEstateIdRequest request) {
        return DataResult.Success(estateStreetService.getEstateStreetByEstateId(request));
    }

    /**
     * 添加/修改/删除小区街道关联信息
     */
    @ApiOperation(value = "添加/修改/删除小区街道关联信息")
    @PostMapping("addOrUpdateEstateStreet")
    @ResponseBody
    public DataResult<Integer> addOrUpdateEstateStreet(@RequestBody AddOrUpdateEstateStreetRequest request) {

        return DataResult.Success(estateStreetService.addOrUpdateEstateStreet(request));
    }
}