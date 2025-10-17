package com.centaline.hdc.test.controller;

import com.alibaba.fastjson.JSON;
import com.centaline.hdc.apidubbo.dto.request.HdcAddHouseRequest;
import com.centaline.hdc.apidubbo.dto.request.HdcUpdateHouseInfoRequest;
import com.centaline.hdc.apidubbo.dto.response.HdcApiDataResult;
import com.centaline.hdc.apidubbo.entity.Constants;
import com.centaline.hdc.apidubbo.impl.IHdcDubboService;
import com.centaline.hdc.dubbo.impl.estate.IHouseDubboService;
import com.centaline.hdc.entity.dto.DataResult;
import com.centaline.hdc.entity.dto.request.house.AddHouseRequest;
import com.centaline.hdc.entity.dto.request.house.MergeHouseRequest;
import com.centaline.hdc.entity.po.house.HousePo;
import org.apache.dubbo.config.annotation.DubboReference;
import org.springframework.stereotype.Controller;
import org.springframework.web.bind.annotation.RequestMapping;

import java.math.BigDecimal;

/**
 * 需要  传递token 所以改成Controller 参数在 DubboArgsFilter
 * */
@Controller
@RequestMapping("/house")
public class HouseController {
    @DubboReference(interfaceClass = IHouseDubboService.class, registry = Constants.DUBBO_HDC)
    private IHouseDubboService iHouseDubboService;
    @DubboReference(interfaceClass = IHdcDubboService.class, registry = Constants.DUBBO_HDC)
    private IHdcDubboService iHdcDubboService;


    @RequestMapping("/addHouse")
    public void addEstate() {
        AddHouseRequest request = new AddHouseRequest();
        HousePo po = new HousePo();
        po.setBuildingID(61l);
        po.setRoomNo("9223");
        po.setFloor(1);
        po.setFloorName("1");
        request.setModel(po);
        DataResult<Boolean> result1 = iHouseDubboService.addHouse(request);
        System.out.println("返回结果：" + result1.getResultNo() + result1.getResult());
    }
    @RequestMapping("/addAHouse")
    public void addAHouse() {
        HdcAddHouseRequest request = new HdcAddHouseRequest();
        request.setBuildingKeyId("C395183F-9FD5-4B92-B95B-000188D3A358");
        request.setRoomNo("A0015");
        request.setCreateUserNo("system");
        request.setCreateUserName("system");
        request.setUpdateUserNo("system");
        request.setUpdateUserName("system");
        request.setDirectionKeyId("798B6706-D1AD-4065-A187-D9EACAB43579");
        HdcApiDataResult<String> result1 = iHdcDubboService.addHouse(request);
        System.out.println("返回结果：" + result1.getResultNo() + result1.getResult());
    }
    @RequestMapping("/mergeHouse")
    public void mergeHouse() {

        MergeHouseRequest request1 = JSON.parseObject("{\"isMergeContact\":true,\"isMergeDeal\":false,\"isMergeEntrust\":false,\"isMergeFollow\":false,\"isMergeKey\":false,\"isMergeSurvey\":false,\"originBuildingId\":68831,\"originHouseId\":3968741,\"targetHouseId\":3968760}",
                MergeHouseRequest.class);
        DataResult<Boolean> result1 = iHouseDubboService.mergeHouse(request1);
        System.out.println("返回结果：" + result1.getResultNo() + result1.getResult());
    }
    @RequestMapping("/updateHouseInfo")
    public void updateHouseInfo() {
        HdcUpdateHouseInfoRequest request=new HdcUpdateHouseInfoRequest();
        request.setHouseKeyId("BA7F3177-7918-44DE-8D2D-056A677F1C5E");
        request.setDirectionKeyId("4F1AEC83-2ACF-49EA-BB52-11D00E12BD29");
        request.setBalconyNumber(11);
        request.setBuildingArea(new BigDecimal("123.23"));
        request.setRoomNumber(2);
        request.setToiletNumber(1);
        request.setActualArea(new BigDecimal("153.23"));
        request.setHallNumber(22);
        request.setBalconyNumber(21);
        request.setUpdateUserName("system");
        HdcApiDataResult<Boolean> result1 = iHdcDubboService.updateHouseInfo(request);
        System.out.println("返回结果：" + result1.getResultNo() + result1.getResult());
    }
}
