package com.centaline.hdc.apidubbo.impl;

import com.centaline.hdc.apidubbo.dto.request.HdcAddHouseTypeImgBySurveyRequest;
import com.centaline.hdc.apidubbo.dto.request.HdcHouseTypeImgReguest;
import com.centaline.hdc.apidubbo.dto.request.UpdateBuildingAndFloorByHouseAPlusIdRequest;
import com.centaline.hdc.apidubbo.dto.request.*;
import com.centaline.hdc.apidubbo.dto.response.HdcApiDataResult;
import com.centaline.hdc.apidubbo.dto.response.HdcHouseTypeImgThirdResponse;

import java.util.List;

/**
 * A+服务
 * */
public interface IHdcDubboService {

    /**
     * 根据楼盘Keyid或房间keyid获取户型图
     */
    HdcApiDataResult<List<HdcHouseTypeImgThirdResponse>> houseTypeImg(HdcHouseTypeImgReguest request);

    /**
     * 根据房间标识修改 栋座 楼梯类型 楼层 用电、用水类型
     **/
    HdcApiDataResult<Boolean> updateBuildingAndFloorByHouseAPlusId(UpdateBuildingAndFloorByHouseAPlusIdRequest request);

    /**
     * 添加户型实勘图片，关联户型图
     **/
    HdcApiDataResult<Boolean> addHouseTypeImgBySurvey(HdcAddHouseTypeImgBySurveyRequest request);

    /**
     * A+ 回写房间的建筑面积，实用面积
     **/
    HdcApiDataResult<Boolean> updateHouseInfo(HdcUpdateHouseInfoRequest request);

    /**
     * A+新增房源的时候新增楼盘字典房间 返回housekeyid
     **/
    HdcApiDataResult<String> addHouse(HdcAddHouseRequest request);
}