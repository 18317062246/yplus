package com.centaline.hdc.dubbo.impl.estate;

import com.centaline.hdc.entity.dto.request.house.*;
import com.centaline.hdc.entity.dto.response.house.GetSimpleHouseResponse;
import com.github.pagehelper.PageInfo;
import com.centaline.hdc.entity.dto.DataResult;
import com.centaline.hdc.entity.po.estate.EstateHouseTypeImgPo;
import com.centaline.hdc.entity.po.house.HousePo;
import com.centaline.hdc.entity.po.house.ORMHouseIDPo;

import java.util.List;

/**
 * 房间服务
 * */
public interface IHouseDubboService {

    /**
     * 房间列表分页查询
     */
    DataResult<PageInfo<HousePo>> searchHouse(SearchHouseRequest request);

    /**
     * 房间列表集合
     */
    DataResult<List<HousePo>> searchHouseList(SearchHouseListRequest request);

    /**
     * 批量添加房间
     */
    DataResult<Boolean> batchGenerateHouse(BatchGenerateHouseRequest request);

    /**
     * 编辑房间
     */
    DataResult<Boolean> editHouse(EditHouseRequest request);

    /**
     * 添加房间
     */
    DataResult<Boolean> addHouse(AddHouseRequest request);

    /**
     * 根据房间id 获取房间信息
     */
    DataResult<HousePo> getHouseById(GetHouseByIdRequest request);

    /**
     * 删除房间
     */
    DataResult<Boolean> deleteHouse(DeleteHouseRequest request);

    /**
     * 批量转移房间
     */
    DataResult<Boolean> batchTransferHouse(BatchTransferHouseRequest request);

    /**
     * 合并房间
     */
    DataResult<Boolean> mergeHouse(MergeHouseRequest request);

//    /**
//     * 获取房间对应房源归属人信息
//     */
//    DataResult<List<HousePropertyChiefPo>> housePropertyChief(HousePropertyChiefRequest request);
   /**
    * 根据房间号获取对应的A+房间信息
    */
    DataResult<List<ORMHouseIDPo>> getAPlusHouseMapping(GetAPlusHouseMappingRequest request);
    /**
     * 根据房间id集合设置房间锁定/解锁
     */
    DataResult<Boolean> batchSetLockHouse(BatchSetLockHouseRequest request);

    /**
     * 根设置户型图关联
     */
    DataResult<Boolean> setHouseTypeImgLink(SetHouseTypeImgLinkRequest request);

    /**
     * 取消户型图关联
     */
    DataResult<Boolean> cancelHouseTypeImgLink(CancelHouseTypeImgLinkRequest request);


    /**
     * 根据房间id 获取关联户型图信息
     */
    DataResult<List<EstateHouseTypeImgPo>> getHouseTypeImgById(GetHouseTypeImgByIdRequest request);

    /**
     * 批量修改房间信息
     */
    DataResult<Boolean> batchUpdateHouse(BatchUpdateHouseRequest request);

    /**
     * 批量设置一手房
     */
    DataResult<Boolean> batchSetIsNewHouse(BatchSetIsNewHouseRequest request);

    /**
     * 根据栋座id获取单元名
     */
    DataResult<List<String>> getUnitNamesByBuildingId(GetUnitNamesByBuildingIdRequest request);

    /**
     * 批量修改房间号
     */
    DataResult<Boolean> batchUpdateHouseRoomNo(BatchUpdateHouseRoomNoRequest request);

    /**
     * 根据栋座ID 获取简单的房间信息
     */
    DataResult<GetSimpleHouseResponse> getAllSimpleHouseByBuildingId(GetAllSimpleHouseByBuildingIdRequest request);

}