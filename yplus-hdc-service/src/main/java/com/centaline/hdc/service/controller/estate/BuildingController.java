package com.centaline.hdc.service.controller.estate;

import com.centaline.hdc.entity.dto.request.building.*;
import com.github.pagehelper.PageInfo;
import com.centaline.hdc.entity.dto.DataResult;
import com.centaline.hdc.entity.dto.ResultCode;
import com.centaline.hdc.entity.po.building.BuildingPo;
import com.centaline.hdc.service.service.dubbo.APermissionService;
import com.centaline.hdc.service.service.estate.BuildingService;
import io.swagger.annotations.Api;
import io.swagger.annotations.ApiOperation;
import lombok.extern.slf4j.Slf4j;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Controller;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.ResponseBody;

/**
 * 栋座服务
 * */
@Slf4j
@Controller
@RequestMapping("building")
@Api(tags="栋座")
public class BuildingController {
    @Autowired
    private BuildingService buildingService;
    @Autowired
    private APermissionService aPermissionService;

    /**
     * 栋座列表分页查询
     */
    @ApiOperation(value = "栋座列表分页查询")
    @PostMapping("searchBuilding")
    @ResponseBody
    public DataResult<PageInfo<BuildingPo>> searchBuilding(@RequestBody SearchBuildingRequest request) {
        return DataResult.Success(buildingService.searchBuilding(request));
    }

    /**
     * 添加栋座
     */
    @ApiOperation(value = "添加栋座")
    @PostMapping("addBuilding")
    @ResponseBody
    public DataResult<Long> addBuilding(@RequestBody AddBuildingRequest request) {
        if (aPermissionService.verifyPermissions("hdc.estate.manager.info-building.edit") == false) {
            throw new RuntimeException(ResultCode.APlusUnauthorized.getCode().toString());
        }
        return DataResult.Success(buildingService.addBuilding(request));
    }

    /**
     * 编辑栋座
     */
    @ApiOperation(value = "编辑栋座")
    @PostMapping("editBuilding")
    @ResponseBody
    public DataResult<Boolean> editBuilding(@RequestBody EditBuildingRequest request) {
        if (aPermissionService.verifyPermissions("hdc.estate.manager.info-building.edit") == false) {
            throw new RuntimeException(ResultCode.APlusUnauthorized.getCode().toString());
        }
        return DataResult.Success(buildingService.editBuilding(request));
    }

    /**
     * 根据栋座id 获取栋座信息
     */
    @ApiOperation(value = "根据栋座id 获取栋座信息")
    @PostMapping("getBuildingById")
    @ResponseBody
    public DataResult<BuildingPo> getBuildingById(@RequestBody GetBuildingByIdRequest request) {
        return DataResult.Success(buildingService.getBuildingById(request));
    }

    /**
     * 获取栋座id
     */
    @ApiOperation(value = "获取栋座id")
    @PostMapping("getBuildingByIDType")
    @ResponseBody
    public DataResult<Long> getBuildingByIDType(@RequestBody GetBuildingByIDTypeRequest request) {
        return DataResult.Success(buildingService.getBuildingByIDType(request));
    }

    /**
     * 批量添加栋座
     */
    @ApiOperation(value = "批量添加栋座")
    @PostMapping("batchAddBuilding")
    @ResponseBody
    public DataResult<Boolean> batchAddBuilding(@RequestBody BatchAddBuildingRequest request) {
        if (aPermissionService.verifyPermissions("hdc.estate.manager.info-building.edit") == false) {
            throw new RuntimeException(ResultCode.APlusUnauthorized.getCode().toString());
        }
        return DataResult.Success(buildingService.batchAddBuilding(request));
    }

    /**
     * 批量生成栋座
     */
    @ApiOperation(value = "批量生成栋座")
    @PostMapping("batchGenerateBuilding")
    @ResponseBody
    public DataResult<Boolean> batchGenerateBuilding(@RequestBody BatchGenerateBuildingRequest request) {
        if (aPermissionService.verifyPermissions("hdc.estate.manager.info-building.edit") == false) {
            throw new RuntimeException(ResultCode.APlusUnauthorized.getCode().toString());
        }
        return DataResult.Success(buildingService.batchGenerateBuilding(request));
    }

    /**
     * 删除栋座
     */
    @ApiOperation(value = "删除栋座")
    @PostMapping("deleteBuilding")
    @ResponseBody
    public DataResult<Boolean> deleteBuilding(@RequestBody DeleteBuildingRequest request) {
        if (aPermissionService.verifyPermissions("hdc.estate.manager.info-building.edit") == false) {
            throw new RuntimeException(ResultCode.APlusUnauthorized.getCode().toString());
        }
        return DataResult.Success(buildingService.deleteBuilding(request));
    }

    /**
     * 批量转移栋座
     */
    @ApiOperation(value = "批量转移栋座")
    @PostMapping("batchTransferBuilding")
    @ResponseBody
    public DataResult<Boolean> batchTransferBuilding(@RequestBody BatchTransferBuildingRequest request) {
        if (aPermissionService.verifyPermissions("hdc.estate.manager.info-building.edit") == false) {
            throw new RuntimeException(ResultCode.APlusUnauthorized.getCode().toString());
        }
        return DataResult.Success(buildingService.batchTransferBuilding(request));
    }

    /**
     * 批量合并楼盘
     */
    @ApiOperation(value = "批量合并楼盘")
    @PostMapping("batchMergeBuilding")
    @ResponseBody
    public DataResult<Boolean> batchMergeBuilding(@RequestBody BatchMergeBuildingRequest request) {
        if (aPermissionService.verifyPermissions("hdc.estate.manager.info-building.edit") == false) {
            throw new RuntimeException(ResultCode.APlusUnauthorized.getCode().toString());
        }
        return DataResult.Success(buildingService.batchMergeBuilding(request));
    }

    /**
     * 批量锁定/解锁
     */
    @ApiOperation(value = "批量锁定/解锁")
    @PostMapping("batchSetLockBuilding")
    @ResponseBody
    public DataResult<Boolean> batchSetLockBuilding(@RequestBody BatchSetLockBuildingRequest request) {
        if (aPermissionService.verifyPermissions("hdc.estate.manager.info-building.edit") == false) {
            throw new RuntimeException(ResultCode.APlusUnauthorized.getCode().toString());
        }
        return DataResult.Success(buildingService.batchSetLockBuilding(request));
    }

    /**
     * 设置栋座继承修改
     */
    @ApiOperation(value = "设置栋座继承修改")
    @PostMapping("isInheritUpdateBuilding")
    @ResponseBody
    public DataResult<Boolean> isInheritUpdateBuilding(@RequestBody IsInheritUpdateBuildingRequest request) {
        if (aPermissionService.verifyPermissions("hdc.estate.manager.info-building.edit") == false) {
            throw new RuntimeException(ResultCode.APlusUnauthorized.getCode().toString());
        }
        return DataResult.Success(buildingService.isInheritUpdateBuilding(request));
    }

    /**
     * 获取和楼盘端口一致的栋座
     */
    @ApiOperation(value = "获取和楼盘端口一致的栋座")
    @PostMapping("searchBuildingByEstatePeerCompany")
    @ResponseBody
    public DataResult<PageInfo<BuildingPo>> searchBuildingByEstatePeerCompany(@RequestBody SearchBuildingByEstatePeerCompanyRequest request) {
        return DataResult.Success(buildingService.searchBuildingByEstatePeerCompany(request));
    }

    /**
     * 修改栋座竣工年份
     */
    @ApiOperation(value = "修改栋座竣工年份")
    @PostMapping("updateBuildingCompleteYear")
    @ResponseBody
    public DataResult<Boolean> updateBuildingCompleteYear(@RequestBody UpdateBuildingCompleteYearRequest request) {
        if (aPermissionService.verifyPermissions("hdc.estate.manager.info-building.edit") == false) {
            throw new RuntimeException(ResultCode.APlusUnauthorized.getCode().toString());
        }
        return DataResult.Success(buildingService.updateBuildingCompleteYear(request));
    }

    /**
     * 批量更新栋座学校
     */
    @ApiOperation(value = "批量更新栋座学校")
    @PostMapping("batchUpdateBuildingSchool")
    @ResponseBody
    public DataResult<Boolean> batchUpdateBuildingSchool(@RequestBody BatchUpdateBuildingSchoolRequest request) {
        if (aPermissionService.verifyPermissions("hdc.estate.manager.info-building.edit") == false) {
            throw new RuntimeException(ResultCode.APlusUnauthorized.getCode().toString());
        }
        return DataResult.Success(buildingService.batchUpdateBuildingSchool(request));
    }
}
