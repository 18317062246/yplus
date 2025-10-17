package com.centaline.hdc.test.controller;

import com.centaline.hdc.apidubbo.entity.Constants;
import com.centaline.hdc.dubbo.impl.baseinfo.IStreetDubboService;
import com.centaline.hdc.dubbo.impl.baseinfo.IThirdBusinessDubboService;
import com.centaline.hdc.dubbo.impl.estate.IEstateDubboService;
import com.centaline.hdc.entity.constants.StringConstants;
import com.centaline.hdc.entity.dto.DataResult;
import com.centaline.hdc.entity.dto.request.estate.AddEstateRequest;
import com.centaline.hdc.entity.dto.request.estate.EditPeerCompanyEstateRequest;
import com.centaline.hdc.entity.dto.request.estate.SearchEstateAddressRequest;
import com.centaline.hdc.entity.dto.request.street.AddStreetRequest;
import com.centaline.hdc.entity.dto.response.aplus.AplusDataResult;
import com.centaline.hdc.entity.dto.response.aplus.NavigationResponse;
import com.centaline.hdc.entity.dto.response.estate.SearchEstateAddressResponse;
import com.centaline.hdc.entity.po.baseInfo.StreetPo;
import com.centaline.hdc.entity.po.enumItem.EnumItemPo;
import com.centaline.hdc.entity.po.estate.EstatePeerCompanyEstatePo;
import com.centaline.hdc.entity.po.estate.EstatePo;
import org.apache.dubbo.config.annotation.DubboReference;
import org.springframework.stereotype.Controller;
import org.springframework.web.bind.annotation.RequestMapping;

import java.math.BigDecimal;
import java.util.ArrayList;
import java.util.Date;
import java.util.List;

/**
 * 需要  传递token 所以改成Controller 参数在 DubboArgsFilter
 * */
@Controller
@RequestMapping("/Estate")
public class EstateController {
    @DubboReference(interfaceClass = IEstateDubboService.class, registry = Constants.DUBBO_HDC)
    private IEstateDubboService iEstateDubboService;
    @DubboReference(interfaceClass = IStreetDubboService.class, registry = Constants.DUBBO_HDC)
    private IStreetDubboService iStreetDubboService;
    @DubboReference(interfaceClass = IThirdBusinessDubboService.class, registry = Constants.DUBBO_HDC)
    private IThirdBusinessDubboService iThirdBusinessService;
    @RequestMapping("/street")
    public void street() {
        AddStreetRequest addStreetRequest=new AddStreetRequest();
        StreetPo streetPo=new StreetPo();
        streetPo.setMapPoints("11.11");
        streetPo.setStreetName("ssssSSSS");
        streetPo.setCityID(440300);
        streetPo.setCreateUserName("刘文怡");
        streetPo.setIsDelete(false);
        streetPo.setSequence(1);
        addStreetRequest.setModel(streetPo);
        iStreetDubboService.addStreet(addStreetRequest);

    }

    @RequestMapping("/address")
    public void address() {
        List<Integer> integers=new ArrayList<>();
        integers.add(2);
        integers.add(3);
        integers.add(4);
        integers.add(5);
        SearchEstateAddressRequest request=new SearchEstateAddressRequest();
        request.setEstateIds(integers);
        request.setAddress("AA");
        request.setParentEstateID(1);
        DataResult<SearchEstateAddressResponse> result= iEstateDubboService.searchEstateAddress(request);
        System.out.println("返回结果：" + result);

        DataResult<Boolean>  result1= iEstateDubboService.existEstateAddress("石厦北一街7号1");
        System.out.println("返回结果：" + result1);
    }

    @RequestMapping("/mav")
    public void mav() {
        AplusDataResult<List<NavigationResponse>> result= iThirdBusinessService.getNavigationForAplus();
        System.out.println("返回结果：" + result);
    }

    @RequestMapping("/addEstate")
    public void addEstate() {
        String name="测试大盘00000011";
        AddEstateRequest request=new AddEstateRequest();
        EstatePo po=new EstatePo();
        po.setOperationSource("EstateFrame");
        po.setBusinessDistrictID(34);
        po.setEstatePeerCompanyEstates(new ArrayList<>());
        po.setIsRecycleBin(false);
        po.setCityID(440300);
        po.setSyncLianDong(false);
        po.setIsDynamicEstate(false);
        po.setLandNumber(name);
        po.setEstateName(name);
        po.setCompletedYear(new Date());
        po.setSyncCCES(false);
        po.setGscopeID(7557601);
        po.setLongitudes(new BigDecimal(0));
        List<EnumItemPo> enumItemPos=new ArrayList<>();
        EnumItemPo po1=new EnumItemPo();
        po1.setEnumID(4);
        po1.setIsDelete(false);
        po1.setItemValue("3");
        po1.setItemNo("10");
        po1.setIsShow(true);
        po1.setItemID(203);
        po1.setItemName(StringConstants.ZHU_ZHAI);
        po1.setEnumDescription("物业用途");
        po1.setEnumName("PropertyUsage");
        enumItemPos.add(po1);
        po.setPropertyUsages(enumItemPos);
        po.setDistrictID(75576);
        po.setEstateAlias(name);
       // po.setEstateID(22323);
        po.setZoneID(212);
        po.setIsNewEstate(false);
        po.setIsBigEstate(true);
        po.setIsPublic(false);
        po.setSyncFangYouQuan(false);
        po.setLockFlag(false);
        po.setDetailAddress(name);
        request.setModel(po);
        DataResult<Boolean>  result=iEstateDubboService.addEstate(request);
        DataResult<Boolean>  result1=iEstateDubboService.addEstate(request);
        System.out.println("返回结果：" + result.getResultNo() + result.getResult());
        System.out.println("返回结果：" + result1.getResultNo() + result1.getResult());
    }
    @RequestMapping("/editPeerCompanyEstate")
    public void editEstate() {
        EditPeerCompanyEstateRequest request = new EditPeerCompanyEstateRequest();
        request.setEstateID(80744);
        List<EstatePeerCompanyEstatePo> list = new ArrayList<>();
        EstatePeerCompanyEstatePo estatePeerCompanyEstatePo = new EstatePeerCompanyEstatePo();
        estatePeerCompanyEstatePo.setEstateID(80744);
        estatePeerCompanyEstatePo.setEnumItemID(154);
        estatePeerCompanyEstatePo.setItemName("新浪");
        estatePeerCompanyEstatePo.setPeerEstate("蛇口东角头地皮2");
        list.add(estatePeerCompanyEstatePo);

        EstatePeerCompanyEstatePo estatePeerCompanyEstatePo1 = new EstatePeerCompanyEstatePo();
        estatePeerCompanyEstatePo1.setEstateID(80744);
        estatePeerCompanyEstatePo1.setEnumItemID(216);
        estatePeerCompanyEstatePo.setItemName("搜房");
        estatePeerCompanyEstatePo1.setPeerEstate("蛇口东角头地皮3");
        list.add(estatePeerCompanyEstatePo1);
        request.setEstatePeerCompanyEstates(list);
        DataResult<Boolean> result = iEstateDubboService.EditPeerCompanyEstateById(request);
        System.out.println("返回结果：" + result.getResultNo() + result.getResult());
    }

}