package com.centaline.hdc.service.controller.baseInfo;

import com.centaline.hdc.entity.dto.DataResult;
import com.centaline.hdc.entity.dto.request.city.GetAllCityInfoRequest;
import com.centaline.hdc.entity.po.baseInfo.CityPo;
import com.centaline.hdc.service.service.baseInfo.CityService;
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
 * 城市
 * */
@Slf4j
@Controller
@RequestMapping("city")
@Api(tags  = "城市")
public class CityConntroller {
    @Autowired
    private CityService cityService;

    /**
     * 枚举搜索
     */
    @ApiOperation(value = "枚举搜索")
    @PostMapping("getAllCityInfo")
    @ResponseBody
    public DataResult<List<CityPo>> searchEnum(@RequestBody GetAllCityInfoRequest request) {
        return DataResult.Success(cityService.getAll());
    }
}
