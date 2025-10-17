package com.centaline.hdc.service.mapper;

import com.centaline.hdc.entity.po.building.*;
import com.centaline.hdc.entity.po.criteria.BuildingByEstatePeerCompanyCriteria;
import com.centaline.hdc.entity.po.criteria.BuildingCriteria;
import com.centaline.hdc.entity.po.enumItem.EnumItemPo;
import com.centaline.hdc.entity.po.house.UpdateBuildingAndFloorByHouseAPlusIdPo;
import org.apache.ibatis.annotations.Param;
import org.springframework.stereotype.Repository;

import java.util.Date;
import java.util.List;

/**
 * 栋座
 * */
@Repository
public interface BuildingMapper {

    /**
     * 栋座列表分页查询
     */
    List<BuildingPo> searchByCriteria(BuildingCriteria criteria);

    /**
     * 根据栋座名称和楼盘id查询栋座信息
     */
    List<BuildingPo> searchBuildingByEstateId(BuildingCriteria criteria);

    /**
     * 判断栋座是否存在
     */
    Integer existsBuilding(@Param("estateId") Integer estateId, @Param("buildingName") String buildingName);

    /**
     * 删除栋座
     */
    Integer deleteBuilding(@Param("buildingIds") List<Long> list, @Param("userName") String userName, @Param("userNo") String userNo);

    /**
     * Estate  House
     */
    Long getBuildingId(@Param("idType") String idType);

    /**
     *
     */
    List<Long> batchGenerateBuilding(GenerateBuildingPo building);

    /**
     * 批量转移栋座
     */
    Integer batchTransferBuilding(@Param("buildingIds") List<Long> buildingIds, @Param("originEstateId") Integer originEstateId, @Param("targetEstateId") Integer targetEstateId);

    /**
     * 批量合并栋座
     */
    Integer batchMergeBuilding(MergeBuilding mergeBuilding);

    /**
     * 批量锁定/解锁
     */
    Integer batchSetLockBuilding(BatchLockBuildingPo batchLock);


    /**
     * 根据keyid获取buildingid
     */
    ORMBuildingID getOrmBuildingId(String keyid);

    /**
     * 批量刷新栋座继承
     */
    Integer batchIsInheritUpdate(IsInheritUpdateBuildingPo model);

    /**
     * 根据栋座id获取端口对应信息
     */
    List<BuildingPeerCompanyEstatePo> getPeerCompanyByBuildingId(Long buildingId);

    /**
     * 获取和楼盘端口一致的栋座
     */
    List<BuildingPo> searchBuildingByEstatePeerCompany(BuildingByEstatePeerCompanyCriteria criteria);

    /**
     * 修改栋座竣工年份
     */
    Integer updateCompleteYearByBuildingIds(@Param("ids") List<Long> ids, @Param("completeYear") Date completeYear,@Param("denyAdd")Boolean denyAdd,@Param("denyDelete")Boolean denyDelete);



    /**
     * 批量修改栋座学校关联
     */
    Boolean deleteBatchUpdateBuildingSchool(@Param("buildingIds") List<Long> buildingIds);

    Boolean insertBatchUpdateBuildingSchool(@Param("schoolIds") List<BuildingSchoolPo> schoolIds);

    /**
     * 获取栋座信息
     */
    BuildingPo getById(Long buildingId);

    /**
     * 根据buildingid获取keyid
     */
    ORMBuildingID getORMBuildingIDById(Long buildingId);

    /**
     * 新增栋座
     */
    Long insert(BuildingPo building);

    /**
     * 修改栋座
     */
    Integer updateById(BuildingPo building);

    /**
     * 物业用途
     */
    List<EnumItemPo> getBuildingPropertyUsageByBuildingId(Long buildingId);

    /**
     * 批量插入栋座信息
     */
    Integer batchInsert(@Param("buildings") List<BuildingPo> buildings, @Param("ormBuildings") List<ORMBuildingID> buildingIDS);


    Integer  updateBuildingStairTypeForHouseId(UpdateBuildingAndFloorByHouseAPlusIdPo po);
    
    /*
     * @Author huzq
     * @Description  根据楼盘名称和 栋座名称，模糊查询
     * @Date 17:34 2022/9/8
     * @Param [criteria]
     * @return java.util.List<com.centaline.hdc.entity.po.building.BuildingPo>
     **/
    List<BuildingPo> searchBuildingList(BuildingCriteria criteria);
}