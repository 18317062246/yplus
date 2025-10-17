package com.centaline.hdc.service.dubbo.third;

import com.centaline.hdc.apidubbo.dto.request.*;
import com.centaline.hdc.apidubbo.dto.response.HdcApiDataResult;
import com.centaline.hdc.apidubbo.dto.response.HdcHouseTypeImgThirdResponse;
import com.centaline.hdc.apidubbo.impl.IHdcDubboService;
import com.centaline.hdc.service.service.third.HdcService;
import org.apache.dubbo.config.annotation.DubboService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Component;

import java.util.List;

@Component
@DubboService(interfaceClass = IHdcDubboService.class)
public class HdcDubboService implements IHdcDubboService {

    @Autowired
    private HdcService hdcService;


    /**
     * 根据楼盘Keyid或房间keyid获取户型图
     */
    @Override
    public HdcApiDataResult<List<HdcHouseTypeImgThirdResponse>> houseTypeImg(HdcHouseTypeImgReguest request) {
        return hdcService.houseTypeImg(request);
    }

    /**
     * 根据房间标识修改 栋座 楼梯类型 楼层 用电、用水类型
     **/
    @Override
    public HdcApiDataResult<Boolean> updateBuildingAndFloorByHouseAPlusId(UpdateBuildingAndFloorByHouseAPlusIdRequest request) {
        return hdcService.updateBuildingAndFloorByHouseAPlusId(request);
    }

    /**
     * 添加Aplus户型实勘图片，关联户型图
     **/
    @Override
    public HdcApiDataResult<Boolean> addHouseTypeImgBySurvey(HdcAddHouseTypeImgBySurveyRequest request) {
        return hdcService.addHouseTypeImgBySurvey(request);
    }
    /**
     * A+回写房间的建筑面积，实用面积
     **/
    @Override
    public HdcApiDataResult<Boolean> updateHouseInfo(HdcUpdateHouseInfoRequest request) {
        return hdcService.updateHouseInfoForAplus(request);
    }

    @Override
    public HdcApiDataResult<String> addHouse(HdcAddHouseRequest request) {
        return hdcService.addHouse(request);
    }
}