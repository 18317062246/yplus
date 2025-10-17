package com.centaline.hdc.service.dubbo.estate;

import com.centaline.hdc.entity.dto.request.building.*;
import com.centaline.hdc.service.handler.VerifyAPlusPermissions;
import com.github.pagehelper.PageInfo;
import com.centaline.hdc.dubbo.impl.estate.IBuildingDubboService;
import com.centaline.hdc.entity.dto.DataResult;
import com.centaline.hdc.entity.po.building.BuildingPo;
import com.centaline.hdc.service.service.dubbo.APermissionService;
import com.centaline.hdc.service.service.estate.BuildingService;
import org.apache.dubbo.config.annotation.DubboService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Component;

@Component
@DubboService(interfaceClass = IBuildingDubboService.class)
public class BuildingDubboService implements IBuildingDubboService {
    @Autowired
    private BuildingService buildingService;

    /**
     * 栋座列表分页查询
     */
    @Override
    public DataResult<PageInfo<BuildingPo>> searchBuilding(SearchBuildingRequest request) {
        return DataResult.Success(buildingService.searchBuilding(request));
    }

    /**
     * 添加栋座
     */
    @Override
    @VerifyAPlusPermissions(code = "hdc.estate.manager.info-building.edit")
    public DataResult<Long> addBuilding(AddBuildingRequest request) {
        return DataResult.Success(buildingService.addBuilding(request));
    }

    /**
     * 编辑栋座
     */
    @Override
    @VerifyAPlusPermissions(code = "hdc.estate.manager.info-building.edit")
    public DataResult<Boolean> editBuilding(EditBuildingRequest request) {
        return DataResult.Success(buildingService.editBuilding(request));
    }

    /**
     * 根据栋座id 获取栋座信息
     */
    @Override
    public DataResult<BuildingPo> getBuildingById(GetBuildingByIdRequest request) {
        return DataResult.Success(buildingService.getBuildingById(request));
    }

    /**
     * 获取栋座id
     */
    @Override
    public DataResult<Long> getBuildingByIDType(GetBuildingByIDTypeRequest request) {
        return DataResult.Success(buildingService.getBuildingByIDType(request));
    }

    /**
     * 批量添加栋座
     */
    @Override
    @VerifyAPlusPermissions(code = "hdc.estate.manager.info-building.edit")
    public DataResult<Boolean> batchAddBuilding(BatchAddBuildingRequest request) {
        return DataResult.Success(buildingService.batchAddBuilding(request));
    }

    /**
     * 批量生成栋座
     */
    @Override
    @VerifyAPlusPermissions(code = "hdc.estate.manager.info-building.edit")
    public DataResult<Boolean> batchGenerateBuilding(BatchGenerateBuildingRequest request) {
        return DataResult.Success(buildingService.batchGenerateBuilding(request));
    }

    /**
     * 删除栋座
     */
    @Override
    @VerifyAPlusPermissions(code = "hdc.estate.manager.info-building.edit")
    public DataResult<Boolean> deleteBuilding(DeleteBuildingRequest request) {
        return DataResult.Success(buildingService.deleteBuilding(request));
    }

    /**
     * 批量转移栋座
     */
    @Override
    @VerifyAPlusPermissions(code = "hdc.estate.manager.info-building.edit")
    public DataResult<Boolean> batchTransferBuilding(BatchTransferBuildingRequest request) {
        return DataResult.Success(buildingService.batchTransferBuilding(request));
    }

    /**
     * 批量合并楼盘
     */
    @Override
    @VerifyAPlusPermissions(code = "hdc.estate.manager.info-building.edit")
    public DataResult<Boolean> batchMergeBuilding(BatchMergeBuildingRequest request) {
        return DataResult.Success(buildingService.batchMergeBuilding(request));
    }

    /**
     * 批量锁定/解锁
     */
    @Override
    @VerifyAPlusPermissions(code = "hdc.estate.manager.info-building.edit")
    public DataResult<Boolean> batchSetLockBuilding(BatchSetLockBuildingRequest request) {
        return DataResult.Success(buildingService.batchSetLockBuilding(request));
    }

    /**
     * 设置栋座继承修改
     */
    @Override
    @VerifyAPlusPermissions(code = "hdc.estate.manager.info-building.edit")
    public DataResult<Boolean> isInheritUpdateBuilding(IsInheritUpdateBuildingRequest request) {
        return DataResult.Success(buildingService.isInheritUpdateBuilding(request));
    }

    /**
     * 获取和楼盘端口一致的栋座
     */
    @Override
    public DataResult<PageInfo<BuildingPo>> searchBuildingByEstatePeerCompany(SearchBuildingByEstatePeerCompanyRequest request) {
        return DataResult.Success(buildingService.searchBuildingByEstatePeerCompany(request));
    }

    /**
     * 修改栋座竣工年份
     */
    @Override
    @VerifyAPlusPermissions(code = "hdc.estate.manager.info-building.edit")
    public DataResult<Boolean> updateBuildingCompleteYear(UpdateBuildingCompleteYearRequest request) {
        return DataResult.Success(buildingService.updateBuildingCompleteYear(request));
    }

    /**
     * 批量更新栋座学校
     */
    @Override
    @VerifyAPlusPermissions(code = "hdc.estate.manager.info-building.edit")
    public DataResult<Boolean> batchUpdateBuildingSchool(BatchUpdateBuildingSchoolRequest request) {
        return DataResult.Success(buildingService.batchUpdateBuildingSchool(request));
    }
    /*
     * @Author huzq
     * @Description   根据楼盘名称和 栋座名称，模糊查询
     * @Date 17:43 2022/9/8
     * @Param [request]
     * @return com.github.pagehelper.PageInfo<com.centaline.hdc.entity.po.building.BuildingPo>
     **/
    @Override
    public DataResult<PageInfo<BuildingPo>> searchBuildingList(SearchBuildingRequest request) {
        return DataResult.Success(buildingService.searchBuildingList(request));
    }
}
