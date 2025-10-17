package com.centaline.hdc.test.controller;

import com.alibaba.fastjson.JSON;
import com.centaline.hdc.apidubbo.dto.request.HdcAddHouseTypeImgBySurveyRequest;
import com.centaline.hdc.apidubbo.dto.request.HdcAddHouseTypeImgKeyPathRequest;
import com.centaline.hdc.apidubbo.dto.request.HdcHouseTypeImgReguest;
import com.centaline.hdc.apidubbo.dto.request.UpdateBuildingAndFloorByHouseAPlusIdRequest;
import com.centaline.hdc.apidubbo.dto.response.HdcApiDataResult;
import com.centaline.hdc.apidubbo.dto.response.HdcHouseTypeImgThirdResponse;
import com.centaline.hdc.apidubbo.entity.Constants;
import com.centaline.hdc.apidubbo.impl.IHdcDubboService;
import com.centaline.hdc.dubbo.impl.baseinfo.IAuthorizedUserDubboService;
import com.centaline.hdc.dubbo.impl.baseinfo.IThirdBusinessDubboService;
import com.centaline.hdc.entity.dto.DataResult;
import com.centaline.hdc.entity.dto.request.authorizedUser.VerifyPermissionsRequest;
import com.centaline.hdc.entity.dto.response.aplus.AplusDataResult;
import com.centaline.hdc.entity.dto.response.aplus.NavigationResponse;
import com.centaline.hdc.entity.po.baseInfo.AuthorizedUserPo;
import com.centaline.hdc.utils.ConstantUtils;
import org.apache.dubbo.config.annotation.DubboReference;
import org.springframework.stereotype.Controller;
import org.springframework.web.bind.annotation.RequestMapping;

import java.math.BigDecimal;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.HashMap;
import java.util.List;

/**
 * 需要  传递token 所以改成Controller 参数在 DubboArgsFilter
 * */
@Controller
@RequestMapping("/APlus")
public class APlusController {

    @DubboReference(interfaceClass = IAuthorizedUserDubboService.class, registry = ConstantUtils.DUBBO_HDC)
    private IAuthorizedUserDubboService authorizedUserDubboService;

    @DubboReference(interfaceClass = IHdcDubboService.class, registry = Constants.DUBBO_HDC)
    private IHdcDubboService iHdcDubboService;
    @DubboReference(interfaceClass = IThirdBusinessDubboService.class, registry = Constants.DUBBO_HDC)
    private IThirdBusinessDubboService iThirdBusinessDubboService;
    @RequestMapping("/navigation")
    public void navigation() {
        AplusDataResult<List<NavigationResponse>> result = iThirdBusinessDubboService.getNavigationForAplus();
        System.out.println("返回结果：" + result.getCode());
    }

    @RequestMapping("/updateBulideing")
    public void updateBulideing() {
        UpdateBuildingAndFloorByHouseAPlusIdRequest request = new UpdateBuildingAndFloorByHouseAPlusIdRequest();
        request.setHouseAPlusId("DE50B721-9AC8-4BA3-A58E-23AD356FFC2F");
        request.setStairType("电梯");
        request.setElectricityType("民电");
        request.setWaterType("民水");
        HdcApiDataResult<Boolean> result = iHdcDubboService.updateBuildingAndFloorByHouseAPlusId(request);
        System.out.println("返回结果：" + result.getResultNo() + result.getResult());
    }

    @RequestMapping("/houseTypeImg")
    public void houseTypeImg() {
        HdcHouseTypeImgReguest reguest = new HdcHouseTypeImgReguest();
        reguest.setEstateKeyId("E071A25D-35FA-C9E4-284B-08D4650A328E");
        reguest.setRoomNumber(1);
        reguest.setHouseTypeName("A");
        HdcApiDataResult<List<HdcHouseTypeImgThirdResponse>> result = iHdcDubboService.houseTypeImg(reguest);

        System.out.println("返回结果：" + result.getResultNo() + result.getResult());
    }
    @RequestMapping("/addHouseTypeImgBySurvey")
    public void addHouseTypeImgBySurvey() {
        HdcAddHouseTypeImgBySurveyRequest reguest = JSON.parseObject("{\"actualArea\":128.00,\"balconyNumber\":1,\"buildingArea\":128.00,\"grade\":1,\"hallNumber\":2,\"houseKeyId\":\"4666D6DB-ED9C-CCF1-B591-08D7D221F84A\",\"keyPaths\":[{\"aPlusHouseTypeImgKeyID\":\"6705EA9A-5317-C0DE-0533-08D948F2D896\",\"imgPath\":\"http://szamax-static.centaline.com.cn/Images/20210717/031154_51426da8-37f2-4a4d-be12-fa525367f8e8.jpg\"},{\"aPlusHouseTypeImgKeyID\":\"0F42E2F7-4C23-CEF8-A3BE-08D94B390771\",\"imgPath\":\"http://szamax-static.centaline.com.cn/Images/20210720/124341_7615edd9-72b8-4477-8d7b-a42a4a78e625.jpg\"},{\"aPlusHouseTypeImgKeyID\":\"C81DAFDB-C1FE-424A-8C51-D995DC62FDDF\",\"imgPath\":\"http://szstatic.centaline.com.cn/Images/20210728/095023_6ec5cba3-a8c3-4446-b6d0-903c08a7f77a.jpg\"},{\"aPlusHouseTypeImgKeyID\":\"B150102A-12BD-C082-FF89-08D94779C39F\",\"imgPath\":\"http://szamax-static.centaline.com.cn/Images/20210715/061043_e63c4242-9b57-42be-b506-aaf6a1d2d172.jpg\"},{\"aPlusHouseTypeImgKeyID\":\"4C060665-6E2A-CDB6-C57E-08D94DDDBED9\",\"imgPath\":\"http://szamax-static.centaline.com.cn/Images/20210723/092401_4c30b657-b7f3-41f1-8b99-241cb30e81d9.jpg\"},{\"aPlusHouseTypeImgKeyID\":\"F983728F-775D-C280-0492-08D94C368CD7\",\"imgPath\":\"http://szamax-static.centaline.com.cn/Images/20210721/065547_5c4f9f17-24c3-438d-9f75-d3430996f59b.jpg\"},{\"aPlusHouseTypeImgKeyID\":\"3F4C2D22-56FE-CC1B-F771-08D9467C8BE9\",\"imgPath\":\"http://szamax-static.centaline.com.cn/Images/20210714/114335_4ffbae7a-7b2a-473a-9520-e8a6493d6777.jpg\"},{\"aPlusHouseTypeImgKeyID\":\"1047D532-FA12-C6F7-D87E-08D95017021C\",\"imgPath\":\"http://szamax-static.centaline.com.cn/Images/20210726/051929_f5666de2-647d-4ae3-ba8a-89b1c0599c46.jpg\"},{\"aPlusHouseTypeImgKeyID\":\"0754A433-A5E4-CE45-C1FD-08D9516A61C6\",\"imgPath\":\"http://szamax-static.centaline.com.cn/Images/20210728/095023_6ec5cba3-a8c3-4446-b6d0-903c08a7f77a.jpg\"}],\"roomNo\":\"0801\",\"roomNumber\":4,\"toiletNumber\":2,\"userName\":\"陆游\",\"userNo\":\"94630\"}",
                HdcAddHouseTypeImgBySurveyRequest.class);
        HdcApiDataResult<Boolean> result = iHdcDubboService.addHouseTypeImgBySurvey(reguest);
        System.out.println("返回结果：" + result.getResultNo() + result.getResult());
    }
    @RequestMapping("/verifyPermissions")
    public void verifyPermissions() {
        VerifyPermissionsRequest verifyPermissionsRequest = new VerifyPermissionsRequest();
        String codes = "hdc.sys-dictionary.district.edit," +
                "hdc.sys-dictionary.district-type.edit," +
                "hdc.sys-dictionary.region.edit," +
                "hdc.sys-dictionary.shop-district.edit," +
                "hdc.sys-dictionary.shop-region.edit," +
                "hdc.sys-dictionary.office-district.edit," +
                "hdc.sys-dictionary.office-region.edit," +
                "hdc.sys-dictionary.centa-net-district.edit," +
                "hdc.sys-dictionary.geographical-plate.edit," +
                "hdc.sys-dictionary.geographical-route.edit," +
                "hdc.sys-dictionary.subway-station.edit";
        verifyPermissionsRequest.setCodes(Arrays.asList(codes.split(",")));
        DataResult<HashMap<String, Boolean>> dataResult = authorizedUserDubboService.verifyPermissions(verifyPermissionsRequest);
        System.out.println("返回结果：" + JSON.toJSONString(dataResult.getResult()));
    }

    @RequestMapping("/getCurrentUser")
    public void getCurrentUser() {
        DataResult<AuthorizedUserPo> dataResult = authorizedUserDubboService.getCurrentUser();
        System.out.println("返回结果：" + JSON.toJSONString(dataResult.getResult()));
    }

    @RequestMapping("/loginForAplus")
    public void loginForAplus() {
        AplusDataResult<Boolean> result = iThirdBusinessDubboService.loginForAplus();
        System.out.println("返回结果：" + JSON.toJSONString(result));
    }
}