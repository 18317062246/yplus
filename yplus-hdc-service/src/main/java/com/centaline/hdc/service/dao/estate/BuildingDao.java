package com.centaline.hdc.service.dao.estate;

import com.baomidou.dynamic.datasource.annotation.DS;
import com.centaline.hdc.entity.po.building.*;
import com.github.pagehelper.PageHelper;
import com.github.pagehelper.PageInfo;
import com.centaline.hdc.entity.po.baseInfo.AuthorizedUserPo;
import com.centaline.hdc.entity.po.house.UpdateBuildingAndFloorByHouseAPlusIdPo;
import com.centaline.hdc.service.utils.AuthUserUtils;
import com.centaline.hdc.entity.po.criteria.BuildingByEstatePeerCompanyCriteria;
import com.centaline.hdc.entity.po.criteria.BuildingCriteria;
import com.centaline.hdc.entity.po.enumItem.EnumItemPo;
import com.centaline.hdc.service.impl.IBaseDao;
import com.centaline.hdc.service.mapper.BuildingFloorMapper;
import com.centaline.hdc.service.mapper.BuildingMapper;
import org.springframework.stereotype.Component;
import org.springframework.util.CollectionUtils;

import javax.annotation.Resource;
import java.util.ArrayList;
import java.util.Date;
import java.util.List;
import java.util.stream.Collectors;

@Component
@DS("hdc")
public class BuildingDao implements IBaseDao<BuildingPo, Long> {
    @Resource
    private BuildingMapper buildingMapper;
    @Resource
    private BuildingFloorMapper buildingFloorMapper;
    @Resource
    private AuthUserUtils authUserUtils;


    @Override
    public BuildingPo insert(BuildingPo t) {
        t.setCreateTime(new Date());
        AuthorizedUserPo authorizedUserPo = authUserUtils.getCurrentUserInfo();
        t.setCreateUserName(authorizedUserPo.getUserName());
        t.setCreateUserNo(authorizedUserPo.getUserNo());
        t.setUpdateUserName(authorizedUserPo.getUserName());
        t.setUpdateUserNo(authorizedUserPo.getUserNo());
        Long id = buildingMapper.insert(t);
        t.setBuildingID(id);
        buildingFloorMapper.batchAddByBuildingId(id);
        return t;
    }

    @Override
    public Integer markForDelete(Long aLong) {
        return null;
    }

    @Override
    public Integer updateById(BuildingPo t) {
        AuthorizedUserPo authorizedUserPo = authUserUtils.getCurrentUserInfo();
        t.setUpdateUserName(authorizedUserPo.getUserName());
        t.setUpdateUserNo(authorizedUserPo.getUserNo());
        t.setUpdateTime(new Date());
        return buildingMapper.updateById(t);
    }

    @Override
    public BuildingPo getById(Long buildingId) {
        BuildingPo po = buildingMapper.getById(buildingId);
        if (po != null) {
            if (po.getRoomNumber() == null) {
                po.setRoomNumber(0);
            }
        }
        return po;
    }

    /**
     * 栋座物业类型
     */
    public List<EnumItemPo> getBuildingPropertyUsageByBuildingId(Long buildingId) {
        return buildingMapper.getBuildingPropertyUsageByBuildingId(buildingId);
    }

    /**
     * 栋座列表分页查询
     */
    public PageInfo<BuildingPo> searchByCriteria(BuildingCriteria search) {
        PageHelper.startPage(search.getPageIndex(), search.getPageSize());
        List<BuildingPo> resultList = buildingMapper.searchByCriteria(search);
        PageInfo<BuildingPo> pageResult = new PageInfo<BuildingPo>(resultList);
        return pageResult;
    }

    /**
     * 根据栋座名称和楼盘id查询栋座信息
     */
    public List<BuildingPo> searchBuildingByEstateId(BuildingCriteria search) {
        List<BuildingPo> resultList = buildingMapper.searchBuildingByEstateId(search);
        return resultList;
    }

    /**
     * 判断栋座是否存在
     */
    public Integer existsBuilding(Integer estateId, String buildingName) {
        return buildingMapper.existsBuilding(estateId, buildingName);
    }

    /**
     * 删除栋座
     */
    public Integer deleteBuilding(List<Long> list) {
        AuthorizedUserPo authorizedUserPo = authUserUtils.getCurrentUserInfo();
        return buildingMapper.deleteBuilding(list, authorizedUserPo.getUserName(), authorizedUserPo.getUserNo());
    }

    /**
     * Estate  House
     */
    public Long getPrimaryId(String idType) {
        return buildingMapper.getBuildingId(idType);
    }

    /**
     * 批量添加栋座
     */
    public Boolean batchInsertBuilding(List<BuildingPo> list, int propertyUsage) {
        List<EnumItemPo> propertyUsages = new ArrayList<>();
        if (propertyUsage != -999) {
            EnumItemPo itemPo = new EnumItemPo();
            itemPo.setItemID(propertyUsage);
            propertyUsages.add(itemPo);
        }
        for (BuildingPo po : list) {
            if (!CollectionUtils.isEmpty(propertyUsages)) {
                po.setPropertyUsages(propertyUsages);
            }
            BuildingPo po1 = insert(po);
            po.setBuildingID(po1.getBuildingID());
        }
        return true;
    }

    /**
     * 批量生成栋座
     */
    public List<Long> batchGenerateBuilding(GenerateBuildingPo generateBuildingPo) {
        return buildingMapper.batchGenerateBuilding(generateBuildingPo);
    }

    /**
     * 批量转移栋座
     */
    public Integer batchTransferBuilding(List<Long> buildingIds, Integer originEstateId, Integer targetEstateId) {
        return buildingMapper.batchTransferBuilding(buildingIds, originEstateId, targetEstateId);
    }

    /**
     * 批量合并栋座
     */
    public Integer batchMergeBuilding(List<Long> originBuildingIds, List<Long> targetBuildingIds, Integer originEstateId, Integer targetEstateId) {
        List<MergeBuildingItem> list = new ArrayList<>();
        for (int i = 0; i < originBuildingIds.size(); i++) {
            MergeBuildingItem item = new MergeBuildingItem();
            item.setOriginBuildingId(originBuildingIds.get(i));
            item.setTargetBuildingID(targetBuildingIds.get(i));
            item.setTargetEstateID(targetEstateId);
            list.add(item);
        }
        MergeBuilding mergeBuilding = new MergeBuilding();
        mergeBuilding.setMergeBuildingList(list);
        mergeBuilding.setOriginBuildingIds(originBuildingIds);
        mergeBuilding.setTargetEstateId(targetEstateId);
        mergeBuilding.setOriginEstateId(originEstateId);
        return buildingMapper.batchMergeBuilding(mergeBuilding);
    }

    /**
     * 批量锁定/解锁
     */
    public Integer batchSetLockBuilding(BatchLockBuildingPo po) {
        return buildingMapper.batchSetLockBuilding(po);
    }

    /**
     * 根据keyid获取buildingid
     */
    public ORMBuildingID getOrmBuildingId(String uuid) {
        return buildingMapper.getOrmBuildingId(uuid);
    }

    /**
     * 根据buildingid获取keyid
     */
    public ORMBuildingID getOrmBuildingIdById(Long buildingId) {
        return buildingMapper.getORMBuildingIDById(buildingId);
    }

    /**
     * 批量刷新栋座继承
     */
    public Integer batchIsInheritUpdate(IsInheritUpdateBuildingPo po) {
        return buildingMapper.batchIsInheritUpdate(po);
    }

    /**
     * 栋座端口映射
     */
    public List<BuildingPeerCompanyEstatePo> getPeerCompanyByBuildingId(Long buildingId) {
        return buildingMapper.getPeerCompanyByBuildingId(buildingId);
    }

    /**
     * 获取和楼盘端口一致的栋座
     */
    public PageInfo<BuildingPo> searchBuildingByEstatePeerCompany(BuildingByEstatePeerCompanyCriteria criteria) {
        PageHelper.startPage(criteria.getPageIndex(), criteria.getPageSize());
        List<BuildingPo> resultList = buildingMapper.searchBuildingByEstatePeerCompany(criteria);
        PageInfo<BuildingPo> pageResult = new PageInfo<BuildingPo>(resultList);
        return pageResult;
    }

    /**
     * 批量更新竣工年份
     */
    public Integer updateCompleteYearByBuildingIds(List<Long> ids, Date completeYear, Boolean denyAdd, Boolean denyDelete) {
        return buildingMapper.updateCompleteYearByBuildingIds(ids, completeYear, denyAdd, denyDelete);
    }

    /**
     * 批量修改栋座学校关联
     */
    public Boolean batchUpdateBuildingSchool(List<Long> buildingIds, List<Integer> schoolIds) {
        if (schoolIds == null || schoolIds.size() == 0 || buildingIds == null || buildingIds.size() == 0) {
            return false;
        }
        List<Integer> schoolParam = schoolIds.stream().filter(x -> x > 0).collect(Collectors.toList());
        List<Long> buildingParm = buildingIds.stream().filter(x -> x > 0).collect(Collectors.toList());

        if (schoolParam.size() == 0 || buildingParm.size() == 0) {
            return false;
        }
        List<BuildingSchoolPo> schools = new ArrayList<>();
        buildingParm.forEach((x) -> {
            schoolParam.forEach((y) -> {
                BuildingSchoolPo school = new BuildingSchoolPo();
                school.setSchoolID(y);
                school.setBuildingID(x);
                school.setUpdateTime(new Date());
                schools.add(school);
            });
        });

        buildingMapper.deleteBatchUpdateBuildingSchool(buildingParm);
        buildingMapper.insertBatchUpdateBuildingSchool(schools);
        return true;
    }


    /**
     * 根据房间标识修改 栋座 楼梯类型 楼层 用电、用水类型
     **/
    public Integer updateBuildingStairTypeForHouseId(UpdateBuildingAndFloorByHouseAPlusIdPo po) {
        return buildingMapper.updateBuildingStairTypeForHouseId(po);
    }

    /**
     * 根据楼盘名称和 栋座名称，模糊查询
     */
    public PageInfo<BuildingPo> searchBuildingList(BuildingCriteria search) {
        PageHelper.startPage(search.getPageIndex(), search.getPageSize());
        List<BuildingPo> resultList = buildingMapper.searchBuildingList(search);
        PageInfo<BuildingPo> pageResult = new PageInfo<BuildingPo>(resultList);
        return pageResult;
    }
}
