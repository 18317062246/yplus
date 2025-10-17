package com.centaline.hdc.dubbo.impl.estate;

import com.centaline.hdc.entity.dto.request.building.*;
import com.github.pagehelper.PageInfo;
import com.centaline.hdc.entity.dto.DataResult;
import com.centaline.hdc.entity.po.building.BuildingPo;

/**
 * 栋座服务
 * */
public interface IBuildingDubboService {
    /**
     * 栋座列表分页查询
     */
    DataResult<PageInfo<BuildingPo>> searchBuilding(SearchBuildingRequest request);

    /**
     * 添加栋座
     */
    DataResult<Long> addBuilding(AddBuildingRequest request);

    /**
     * 编辑栋座
     */
    DataResult<Boolean> editBuilding(EditBuildingRequest request);

    /**
     * 根据栋座id 获取栋座信息
     */
    DataResult<BuildingPo> getBuildingById(GetBuildingByIdRequest request);

    /**
     * 获取栋座id
     */
    DataResult<Long> getBuildingByIDType(GetBuildingByIDTypeRequest request);

    /**
     * 批量添加栋座
     */
    DataResult<Boolean> batchAddBuilding(BatchAddBuildingRequest request);

    /**
     * 批量生成栋座
     */
    DataResult<Boolean> batchGenerateBuilding(BatchGenerateBuildingRequest request);

    /**
     * 删除栋座
     */
    DataResult<Boolean> deleteBuilding(DeleteBuildingRequest request);

    /**
     * 批量转移栋座
     */
    DataResult<Boolean> batchTransferBuilding(BatchTransferBuildingRequest request);

    /**
     * 批量合并楼盘
     */
    DataResult<Boolean> batchMergeBuilding(BatchMergeBuildingRequest request);

    /**
     * 批量锁定/解锁
     */
    DataResult<Boolean> batchSetLockBuilding(BatchSetLockBuildingRequest request);

    /**
     * 设置栋座继承修改
     */
    DataResult<Boolean> isInheritUpdateBuilding(IsInheritUpdateBuildingRequest request);

    /**
     * 获取和楼盘端口一致的栋座
     */
    DataResult<PageInfo<BuildingPo>> searchBuildingByEstatePeerCompany(SearchBuildingByEstatePeerCompanyRequest request);

    /**
     * 修改栋座竣工年份
     */
    DataResult<Boolean> updateBuildingCompleteYear(UpdateBuildingCompleteYearRequest request);

    /**
     * 批量更新栋座学校
     */
    DataResult<Boolean> batchUpdateBuildingSchool(BatchUpdateBuildingSchoolRequest request);
    /*
     * @Author huzq
     * @Description   根据楼盘名称和 栋座名称，模糊查询
     * @Date 17:43 2022/9/8
     * @Param [request]
     * @return com.github.pagehelper.PageInfo<com.centaline.hdc.entity.po.building.BuildingPo>
     **/
    public DataResult<PageInfo<BuildingPo>> searchBuildingList(SearchBuildingRequest request);
}
