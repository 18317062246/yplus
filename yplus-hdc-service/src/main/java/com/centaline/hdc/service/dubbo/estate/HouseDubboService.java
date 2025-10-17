package com.centaline.hdc.service.dubbo.estate;

import com.centaline.hdc.entity.dto.request.house.*;
import com.centaline.hdc.entity.dto.response.house.GetSimpleHouseResponse;
import com.github.pagehelper.PageInfo;
import com.centaline.hdc.dubbo.impl.estate.IHouseDubboService;
import com.centaline.hdc.entity.dto.DataResult;
import com.centaline.hdc.entity.po.estate.EstateHouseTypeImgPo;
import com.centaline.hdc.entity.po.house.HousePo;
import com.centaline.hdc.entity.po.house.ORMHouseIDPo;
import com.centaline.hdc.service.service.estate.HouseService;
import org.apache.dubbo.config.annotation.DubboService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Component;

import java.util.List;

@Component
@DubboService(interfaceClass = IHouseDubboService.class)
public class HouseDubboService implements IHouseDubboService {
    @Autowired
    private HouseService houseService;

    /**
     * 房间列表分页查询
     */
    @Override
    public DataResult<PageInfo<HousePo>> searchHouse(SearchHouseRequest request) {
        return DataResult.Success(houseService.searchHouse(request));
    }

    /**
     * 房间列表集合
     */
    @Override
    public DataResult<List<HousePo>> searchHouseList(SearchHouseListRequest request) {

        return DataResult.Success(houseService.searchHouseList(request));
    }

    /**
     * 批量添加房间
     */
    @Override
    public DataResult<Boolean> batchGenerateHouse(BatchGenerateHouseRequest request) {

        return DataResult.Success(houseService.batchGenerateHouse(request));
    }

    /**
     * 编辑房间
     */
    @Override
    public DataResult<Boolean> editHouse(EditHouseRequest request) {
        return DataResult.Success(houseService.editHouse(request));
    }

    /**
     * 添加房间
     */
    @Override
    public DataResult<Boolean> addHouse(AddHouseRequest request) {
        return DataResult.Success(houseService.addHouse(request));
    }

    /**
     * 根据房间id 获取房间信息
     */
    @Override
    public DataResult<HousePo> getHouseById(GetHouseByIdRequest request) {
        return DataResult.Success(houseService.getHouseById(request));
    }

    /**
     * 根据房间号，获取对应A+关联号
     */
    @Override
    public DataResult<List<ORMHouseIDPo>> getAPlusHouseMapping(GetAPlusHouseMappingRequest request) {
        return DataResult.Success(houseService.getAPlusHouseMapping(request));
    }
    /**
     * 删除房间
     */
    @Override
    public DataResult<Boolean> deleteHouse(DeleteHouseRequest request) {
        return DataResult.Success(houseService.deleteHouse(request));
    }

    /**
     * 批量转移房间
     */
    @Override
    public DataResult<Boolean> batchTransferHouse(BatchTransferHouseRequest request) {
        return DataResult.Success(houseService.batchTransferHouse(request));
    }

    /**
     * 合并房间
     */
    @Override
    public DataResult<Boolean> mergeHouse(MergeHouseRequest request) {
        return DataResult.Success(houseService.mergeHouse(request));
    }

//    /**
//     * 获取房间对应房源归属人信息
//     */
//    @Override
//    public DataResult<List<HousePropertyChiefPo>> housePropertyChief(HousePropertyChiefRequest request) {
//        return DataResult.Success(houseService.housePropertyChief(request));
//    }


    /**
     * 根据房间id集合设置房间锁定/解锁
     */
    @Override
    public DataResult<Boolean> batchSetLockHouse(BatchSetLockHouseRequest request) {
        return DataResult.Success(houseService.batchSetLockHouse(request));
    }

    /**
     * 根设置户型图关联
     */
    @Override
    public DataResult<Boolean> setHouseTypeImgLink(SetHouseTypeImgLinkRequest request) {
        return DataResult.Success(houseService.setHouseTypeImgLink(request));
    }

    /**
     * 取消户型图关联
     */
    @Override
    public DataResult<Boolean> cancelHouseTypeImgLink(CancelHouseTypeImgLinkRequest request) {
        return DataResult.Success(houseService.cancelHouseTypeImgLink(request));
    }


    /**
     * 根据房间id 获取关联户型图信息
     */
    @Override
    public DataResult<List<EstateHouseTypeImgPo>> getHouseTypeImgById(GetHouseTypeImgByIdRequest request) {
        return DataResult.Success(houseService.getHouseTypeImgById(request));
    }

    /**
     * 批量修改房间信息
     */
    @Override
    public DataResult<Boolean> batchUpdateHouse(BatchUpdateHouseRequest request) {
        return DataResult.Success(houseService.batchUpdateHouse(request));
    }

    /**
     * 批量设置一手房
     */
    @Override
    public DataResult<Boolean> batchSetIsNewHouse(BatchSetIsNewHouseRequest request) {
        return DataResult.Success(houseService.batchSetIsNewHouse(request));
    }

    /**
     * 根据栋座id获取单元名
     */
    @Override
    public DataResult<List<String>> getUnitNamesByBuildingId(GetUnitNamesByBuildingIdRequest request) {
        return DataResult.Success(houseService.getUnitNamesByBuildingId(request));
    }


    /**
     * 批量修改房间号
     */
    @Override
    public DataResult<Boolean> batchUpdateHouseRoomNo(BatchUpdateHouseRoomNoRequest request) {
        return DataResult.Success(houseService.batchUpdateHouseRoomNo(request));
    }
    /**
     * 根据栋座获取简单的房间信息
     */
    @Override
    public DataResult<GetSimpleHouseResponse> getAllSimpleHouseByBuildingId(GetAllSimpleHouseByBuildingIdRequest request)
    {
        return DataResult.Success(houseService.getAllSimpleHouseByBuildingId(request));
    }
}
