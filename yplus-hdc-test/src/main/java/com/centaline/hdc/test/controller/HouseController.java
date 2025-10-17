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
        HdcAddHouseRequest request = JSON.parseObject("{\"estateName\":\"测试楼盘01\",\"buildingName\":\"1号\",\"buildingKeyId\":\"7E144F25-AA77-42C3-BB19-E84EA578FEBC\",\"createUserName\":\"上海中原管理员\",\"createUserNo\":\"9999\",\"roomNameRule\":\"楼层（2位）+房间号(2位数字)\",\"floor\":\"12\",\"roomNo\":\"1212\",\"houseRoomNoRule\":\"^\\\\d{2}\\\\d{2}$\",\"directionKeyId\":\"F667ECAC-D0AB-49EA-959F-9C8E33B999B7\",\"buildingArea\":\"122\",\"actualArea\":\"222\",\"houseRightName\":\"\",\"roomNumber\":\"1\",\"hallNumber\":\"1\",\"kitchenNumber\":\"1\",\"toiletNumber\":\"1\",\"balconyNumber\":\"1\"}", HdcAddHouseRequest.class);

        HdcApiDataResult<String> result1 = iHdcDubboService.addHouse(request);
        System.out.println("返回结果：" + result1.getMessage() + result1.getResult());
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
        request.setHouseKeyId("A975FB65-1FAB-438D-8A8C-6B232AFE6A16");
        request.setDirectionKeyId("4F1AEC83-2ACF-49EA-BB52-11D00E12BD29");
        request.setBalconyNumber(11);
        request.setBuildingArea(new BigDecimal("123.23"));
        request.setRoomNumber(2);
        request.setToiletNumber(1);
        request.setActualArea(new BigDecimal("153.23"));
        request.setHallNumber(22);
        request.setBalconyNumber(21);
        HdcApiDataResult<Boolean> result1 = iHdcDubboService.updateHouseInfo(request);
        System.out.println("返回结果：" + result1.getResultNo() + result1.getResult());
    }
}