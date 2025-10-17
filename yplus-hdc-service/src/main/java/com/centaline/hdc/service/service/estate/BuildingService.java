package com.centaline.hdc.service.service.estate;

import cn.hutool.core.collection.CollectionUtil;
import cn.hutool.core.util.StrUtil;
import com.centaline.hdc.entity.dto.request.building.*;
import com.centaline.hdc.entity.po.building.*;
import com.centaline.hdc.service.dao.baseInfo.CCAIUpdateDao;
import com.centaline.hdc.service.dao.baseInfo.SchoolDao;
import com.centaline.hdc.service.dao.estate.BuildingDao;
import com.centaline.hdc.service.dao.estate.BuildingUplinkInfoDao;
import com.centaline.hdc.service.dao.estate.EstateDao;
import com.centaline.hdc.service.dao.estate.HouseDao;
import com.centaline.hdc.service.utils.CompareUtils.CompareUtils;
import com.github.pagehelper.PageInfo;
import com.centaline.hdc.entity.dto.ResultCode;
import com.centaline.hdc.entity.enums.FunctionModuleEnum;
import com.centaline.hdc.entity.enums.MarketLevelEnum;
import com.centaline.hdc.entity.enums.OperationItemEnum;
import com.centaline.hdc.entity.enums.OpertionTypeEnum;
import com.centaline.hdc.entity.po.criteria.BuildingByEstatePeerCompanyCriteria;
import com.centaline.hdc.entity.po.criteria.BuildingCriteria;
import com.centaline.hdc.entity.po.estate.EstatePo;
import com.centaline.hdc.entity.po.school.SchoolPo;
import com.centaline.hdc.service.service.baseInfo.OperationLogService;
import org.apache.commons.lang3.StringUtils;
import org.springframework.beans.BeanUtils;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;
import org.springframework.util.CollectionUtils;

import java.util.*;
import java.util.stream.Collectors;

/**
 * 栋座服务
 * */
@Service
public class BuildingService {

    @Autowired
    private BuildingDao buildingDao;
    @Autowired
    private SchoolDao schoolDao;
    @Autowired
    private EstateDao estateDao;
    @Autowired
    private BuildingUplinkInfoDao buildingUplinkInfoDao;
    @Autowired
    private HouseDao houseDao;
    @Autowired
    private OperationLogService operationLogService;
    @Autowired
    private CompareUtils<BuildingPo> compareUtils;
    @Autowired
    private CCAIUpdateDao ccaiUpdateDao;

    /**
     * 栋座列表分页查询
     */
    public PageInfo<BuildingPo> searchBuilding(SearchBuildingRequest request) {
        BuildingCriteria criteria=new BuildingCriteria();
        BeanUtils.copyProperties(request,criteria);
        return  buildingDao.searchByCriteria(criteria);
    }

    /**
     * 添加栋座
     */
    public Long addBuilding(AddBuildingRequest request) {
        if (request.getModel() == null || request.getModel().getBuildingName() == null || request.getModel().getEstateID() == null) {
            throw new RuntimeException(ResultCode.ParameterVerificationFailed.getCode().toString());
        }
        BuildingPo building = request.getModel();

        Integer i = buildingDao.existsBuilding(building.getEstateID(), building.getBuildingName());
        if (i > 0) {
            throw new RuntimeException(ResultCode.BuildingExists.getCode().toString());
        }
        EstatePo estatePo = estateDao.getById(building.getEstateID());
        if (estatePo == null) {
            throw new RuntimeException(ResultCode.EstateNotFound.getCode().toString());
        }
        if (building.getRoomNoRule() == null || building.getRoomNoRule() == 0) {
            building.setRoomNoRule(estatePo.getRoomNoRule());
        }
        BuildingPo result = buildingDao.insert(building);
        if (building.getUplinkInfo() == null) {
            building.setUplinkInfo(new BuildingUplinkInfoPo());
        }
        building.getUplinkInfo().setBuildingID(result.getBuildingID());
        if (buildingUplinkInfoDao.getCountByBuildingId(result.getBuildingID()) > 0) {
            buildingUplinkInfoDao.updateById(building.getUplinkInfo());
        } else {
            buildingUplinkInfoDao.insert(building.getUplinkInfo());
        }

        String logDetail = String.format("%s-%s新增栋座：%s", estatePo.getEstateCode(), estatePo.getEstateName(), building.getBuildingName());
        operationLogService.insert(FunctionModuleEnum.EstateFrame, OperationItemEnum.BuildUnit, OpertionTypeEnum.Add, logDetail);
        return result.getBuildingID();
    }
    /**
     * 编辑栋座
     */
    public Boolean editBuilding(EditBuildingRequest request) {
        if (request.getModel() == null || request.getModel().getBuildingName() == null || request.getModel().getEstateID() == null) {
            throw new RuntimeException(ResultCode.ParameterVerificationFailed.getCode().toString());
        }
        BuildingPo building = request.getModel();

        BuildingPo oldBuilding = buildingDao.getById(building.getBuildingID());
        if (oldBuilding == null) {
            throw new RuntimeException(ResultCode.BuildingNotFound.getCode().toString());
        }

        EstatePo estate = estateDao.getById(oldBuilding.getEstateID());

        if(building.getRoomNoRule()==null ||building.getRoomNoRule()==0) {
            building.setRoomNoRule(estate.getRoomNoRule());
        }
        if (estate.getMarketLevel() != null && estate.getMarketLevel() == Byte.parseByte(MarketLevelEnum.XinFang.getValue().toString())) {
            List<Long> buildingIds = new ArrayList<>();
            buildingIds.add(building.getBuildingID());
            List<String> buildingCodes = houseDao.isContractProperty(null, buildingIds);
            if (!CollectionUtils.isEmpty(buildingCodes)) {
                String msg = String.format(ResultCode.BulingIsContractProperty.getMessage(), StringUtils.join(buildingCodes.toArray(), ","));
                Throwable throwable = new Throwable(msg);
                throw new RuntimeException(ResultCode.BulingIsContractProperty.getCode().toString(), throwable);
            }
        }
        //栋座名称唯一性校验
        //验证批量添加是否有重复栋座名称
        BuildingCriteria criteria = new BuildingCriteria();
        criteria.setEstateID(estate.getEstateID());
        List<BuildingPo> buildings = buildingDao.searchBuildingByEstateId(criteria);
        HashMap<Long, String> dicNames = new HashMap<>();
        buildings.forEach((x) -> {
            dicNames.put(x.getBuildingID(), x.getBuildingName());
        });
        for (Map.Entry<Long, String> entry : dicNames.entrySet()) {
            if (!entry.getKey().equals(building.getBuildingID()) && entry.getValue().equals(building.getBuildingName())) {
                throw new RuntimeException(ResultCode.BuildingExists.getCode().toString());
            }
        }
        if (building.getDenyUpdate()!=null && building.getDenyUpdate()) {
            //锁定栋座下所有房间
            houseDao.lockHouseByBuildingId(building.getBuildingID());
        }
        building.setEstateID(oldBuilding.getEstateID());
        // 获取变更日志
        StringBuilder logDetailBuilder = new StringBuilder(400);
        logDetailBuilder.append(String.format("楼盘编码：%s-楼盘名称：%s-栋座名称：%s-栋座信息变更：<br/>", estate.getEstateCode(), estate.getEstateName(),oldBuilding.getBuildingName()));
        this.getChangeLog(building,oldBuilding,logDetailBuilder);

        Integer result = buildingDao.updateById(building);
        if (result > -1) {
            if (building.getUplinkInfo() == null) {
                building.setUplinkInfo(new BuildingUplinkInfoPo());
            }
            building.getUplinkInfo().setBuildingID(building.getBuildingID());
            if (buildingUplinkInfoDao.getCountByBuildingId(building.getBuildingID()) > 0) {
                buildingUplinkInfoDao.updateById(building.getUplinkInfo());
            } else {
                buildingUplinkInfoDao.insert(building.getUplinkInfo());
            }
            operationLogService.insert(FunctionModuleEnum.EstateFrame, OperationItemEnum.BuildUnit, OpertionTypeEnum.Change, logDetailBuilder.toString());
        }
        ccaiUpdateDao.addBuildingChange(building,oldBuilding,estate);
        return result > -1;
    }
    /*
     * @Author huzq
     * @Description  数据对比，组装变更记录
     * @Date 14:58 2022/8/23
     * @Param [newEstate, oldEstate, logDetailBuilder]
     * @return void
     **/
    private void getChangeLog(BuildingPo building,BuildingPo oldBuilding,StringBuilder logDetailBuilder){
        // 进行数据比较
        String result = compareUtils.compare(oldBuilding, building);
        logDetailBuilder.append(result);
        // 栋座地址
        BuildingUplinkInfoPo oldBuildingUplinkInfo = buildingUplinkInfoDao.getByBuildingId(building.getBuildingID());
        String buildingUplinkInfoLog= new CompareUtils<BuildingUplinkInfoPo>().compare(oldBuildingUplinkInfo,building.getUplinkInfo());
        logDetailBuilder.append(buildingUplinkInfoLog);
        // 对口学校ID
        List<BuildingSchoolPo> buildingSchools = schoolDao.getEstateSchoolByBuildingId(building.getBuildingID());
        List<Integer> oldSchoolIds = null;
        List<String>  oldSchoolNames = null;
        if(CollectionUtil.isNotEmpty(buildingSchools) ){
            oldSchoolIds = buildingSchools.stream().map(BuildingSchoolPo::getSchoolID).collect(Collectors.toList());
            oldSchoolNames = buildingSchools.stream().map(BuildingSchoolPo::getSchoolName).collect(Collectors.toList());
        }
        List<Integer> newSchoolIds = building.getSchoolIds();
        Boolean SchoolIdsChangeFlag  = new CompareUtils<List>().compareListInteger(newSchoolIds, oldSchoolIds);

        if(!SchoolIdsChangeFlag){
            List<String>  newSchoolNames = null;
            if(CollectionUtil.isNotEmpty(newSchoolIds)){
                List<SchoolPo> schoolPos = schoolDao.searchByIds(newSchoolIds);
                if(CollectionUtil.isNotEmpty(schoolPos)){
                    newSchoolNames = schoolPos.stream().map(SchoolPo::getSchoolName).collect(Collectors.toList());
                }
            }
            newSchoolNames = Optional.ofNullable(newSchoolNames).orElse(new ArrayList<>());
            oldSchoolNames = Optional.ofNullable(oldSchoolNames).orElse(new ArrayList<>());
            logDetailBuilder.append(String.format("对口学校：%s → %s",CollectionUtil.join(oldSchoolNames,"，"),CollectionUtil.join(newSchoolNames,"，")));
        }

    }


    /**
     * 根据栋座id 获取栋座信息
     */
    public BuildingPo getBuildingById(GetBuildingByIdRequest request) {
        if (request.getBuildingId() == 0) {
            throw new RuntimeException(ResultCode.BuildingParameterError.getCode().toString());
        }
        BuildingPo building = buildingDao.getById(request.getBuildingId());
        if (building == null) {
            throw new RuntimeException(ResultCode.BuildingNotFound.getCode().toString());
        }
        building.setPropertyUsages(buildingDao.getBuildingPropertyUsageByBuildingId(request.getBuildingId()));
        building.setBuildingPeerCompanyEstates(buildingDao.getPeerCompanyByBuildingId(request.getBuildingId()));
        List<BuildingSchoolPo> buildingSchools = schoolDao.getEstateSchoolByBuildingId(request.getBuildingId());
        building.setBuildingSchools(buildingSchools);
        List<Integer> schoolIds = buildingSchools.stream().map(BuildingSchoolPo::getSchoolID).collect(Collectors.toList());
        building.setSchoolIds(schoolIds);
        building.setUplinkInfo(buildingUplinkInfoDao.getByBuildingId(request.getBuildingId()));
        //  栋座有就用栋座得  栋座没有用楼盘的
        EstatePo estatePo = estateDao.getById(building.getEstateID());
        if(StrUtil.isBlank(building.getElectricityType()) && StrUtil.isNotBlank(estatePo.getElectricityType())){
            building.setElectricityType(estatePo.getElectricityType());
        }
        if(StrUtil.isBlank(building.getWaterType()) && StrUtil.isNotBlank(estatePo.getWaterType())){
            building.setWaterType(estatePo.getWaterType());
        }

        return building;
    }

    /**
     * 获取栋座id
     */
    public Long getBuildingByIDType(GetBuildingByIDTypeRequest request) {
        Long buildingId= buildingDao.getPrimaryId(request.getIdType());
        if (buildingId > 0) {
            return buildingId;
        }
        throw new RuntimeException(ResultCode.BuildingNotFound.getCode().toString());
    }
    /**
     * 批量添加栋座
     */
    public Boolean batchAddBuilding(BatchAddBuildingRequest request) {
        if (request.getBuildings() == null || request.getBuildings().size() == 0) {
            throw new RuntimeException(ResultCode.ParameterVerificationFailed.getCode().toString());
        }
        if (request.getBuildings().get(0).getEstateID() == null) {
            throw new RuntimeException(ResultCode.ParameterVerificationFailed.getCode().toString());
        }
        Integer estateId = request.getBuildings().get(0).getEstateID();
        EstatePo estate = estateDao.getById(request.getBuildings().get(0).getEstateID());
        if (estate == null) {
            throw new RuntimeException(ResultCode.EstateNotFound.getCode().toString());
        }
        //验证批量添加是否有重复栋座名称
        BuildingCriteria criteria = new BuildingCriteria();
        criteria.setEstateID(estateId);
        List<BuildingPo> buildings = buildingDao.searchBuildingByEstateId(criteria);

        List<String> names = new ArrayList<>();
        request.getBuildings().forEach((x) -> {
            names.add(x.getBuildingName());
            if(CollectionUtils.isEmpty(x.getPropertyUsages())) {
                x.setPropertyUsages(estate.getPropertyUsages());
            }
            if(x.getRoomNoRule()==null ||x.getRoomNoRule()==0) {
                x.setRoomNoRule(estate.getRoomNoRule());
            }

        });
        buildings.forEach((x) -> {
            if (names.contains(x.getBuildingName())) {
                throw new RuntimeException(ResultCode.BuildingExists.getCode().toString());
            }
        });
        int propertyUsage = request.getPropertyUsage() == null ? -999 :request.getPropertyUsage();
        Boolean result = buildingDao.batchInsertBuilding(request.getBuildings(), propertyUsage);
        if (result) {
            for (BuildingPo building:request.getBuildings()) {
                if (building.getUplinkInfo() == null) {
                    building.setUplinkInfo(new BuildingUplinkInfoPo());
                }
                building.getUplinkInfo().setBuildingID(building.getBuildingID());
                if (buildingUplinkInfoDao.getCountByBuildingId(building.getBuildingID()) > 0) {
                    buildingUplinkInfoDao.updateById(building.getUplinkInfo());
                } else {
                    buildingUplinkInfoDao.insert(building.getUplinkInfo());
                }
            }
            // 【楼盘编号】楼盘名称新增栋座单元名称  例：BJ0101联合大厦新增01栋01单元。
            List<String> logList = new ArrayList<>();
            request.getBuildings().forEach((x) -> {
                String logDetail = String.format("%s-%s新增栋座：%s<br/>", estate.getEstateCode(), estate.getEstateName(), x.getBuildingName());
                logList.add(logDetail);
            });
            operationLogService.batchInsert(FunctionModuleEnum.EstateFrame, OperationItemEnum.BuildUnit, OpertionTypeEnum.Add, logList);
            return true;
        } else {
            return false;
        }
    }

    /**
     * 批量生成栋座
     */
    public Boolean batchGenerateBuilding(BatchGenerateBuildingRequest request) {
        if (request.getModel() == null || request.getModel().getBuildingType() == null) {
            throw new RuntimeException(ResultCode.BuildingParameterError.getCode().toString());
        }

        Integer estateId = request.getModel().getEstateID();

        EstatePo estate = estateDao.getById(estateId);
        if (estate == null) {
            throw new RuntimeException(ResultCode.EstateNotFound.getCode().toString());
        }
        //验证批量添加是否有重复栋座名称
        BuildingCriteria criteria = new BuildingCriteria();
        criteria.setEstateID(estateId);
        List<BuildingPo> buildings = buildingDao.searchBuildingByEstateId(criteria);

        List<String> names = new ArrayList<>();
        ///检验栋座名称在所属楼盘范围内是否唯一
        for (int i = request.getModel().getBuildingNoFrom(); i <= request.getModel().getBuildingNoTO(); i++) {
            String prefix = StringUtils.isEmpty(request.getModel().getBuildingNamePrefix()) ? "" : request.getModel().getBuildingNamePrefix();
            String suffix = StringUtils.isEmpty(request.getModel().getBuildingNamePostfix()) ? "" : request.getModel().getBuildingNamePostfix();

            names.add(String.format("%s%s%s", prefix, i, suffix));
        }
        buildings.forEach((x) -> {
            if (names.contains(x.getBuildingName())) {
                throw new RuntimeException(ResultCode.BuildingExists.getCode().toString());
            }
        });

        if( request.getModel().getRoomNoRule()==null || request.getModel().getRoomNoRule()==0) {
            request.getModel().setRoomNoRule(estate.getRoomNoRule());
        }

        List<Long> result = buildingDao.batchGenerateBuilding(request.getModel());
        if (result.size() > 0) {
            List<String> logList = new ArrayList<>();
            names.forEach((x) -> {
                String logDetail = String.format("%s-%s新增栋座：%s<br/>", estate.getEstateCode(), estate.getEstateName(), x);
                logList.add(logDetail);
            });
            operationLogService.batchInsert(FunctionModuleEnum.EstateFrame, OperationItemEnum.BuildUnit, OpertionTypeEnum.Add, logList);
            return true;
        } else {
            return false;
        }
    }

    /**
     * 删除栋座
     */
    public Boolean deleteBuilding(DeleteBuildingRequest request) {
        if (CollectionUtils.isEmpty(request.getIds())) {
            throw new RuntimeException(ResultCode.BuildingParameterError.getCode().toString());
        }
        BuildingCriteria search = new BuildingCriteria();
        search.setIncludedBuildingId(request.getIds());
        List<BuildingPo> buildings = buildingDao.searchBuildingByEstateId(search);
        if (CollectionUtils.isEmpty(buildings)) {
            throw new RuntimeException(ResultCode.BuildingParameterError.getCode().toString());
        }
        buildings.forEach((x) -> {
            if ((x.getRoomNumber() != null && x.getRoomNumber() > 0)) {
                throw new RuntimeException(ResultCode.BuildingHasHouse.getCode().toString());
            }
        });

        EstatePo estate = estateDao.getById(buildings.get(0).getEstateID());
        if (estate == null) {
            throw new RuntimeException(ResultCode.EstateNotFound.getCode().toString());
        }

        //写日志
        List<String> logList = new ArrayList<>();
        buildings.forEach((x) -> {
            logList.add(String.format("%s-%s删除栋座：%s<br/>", estate.getEstateCode(), estate.getEstateName(), x.getBuildingName()));
        });
        int result = buildingDao.deleteBuilding(request.getIds());
        operationLogService.batchInsert(FunctionModuleEnum.EstateFrame, OperationItemEnum.BuildUnit, OpertionTypeEnum.Delete, logList);
        return result > -1;
    }

    /**
     * 批量转移栋座
     */
    public Boolean batchTransferBuilding(BatchTransferBuildingRequest request) {
        if (CollectionUtils.isEmpty(request.getBuildingIds()) || request.getTargetEstateId() == 0) {
            throw new RuntimeException(ResultCode.BuildingParameterError.getCode().toString());
        }
        BuildingCriteria search = new BuildingCriteria();
        search.setIncludedBuildingId(request.getBuildingIds());
        List<BuildingPo> buildingTransfreItems = buildingDao.searchBuildingByEstateId(search);

        if (CollectionUtils.isEmpty(buildingTransfreItems)) {
            throw new RuntimeException(ResultCode.BuildingParameterError.getCode().toString());
        }

        int originEstateId = buildingTransfreItems.get(0).getEstateID();

        //获取源楼盘对象
        EstatePo originEstate = estateDao.getById(originEstateId);
        if (originEstate == null) {
            throw new RuntimeException(ResultCode.EstateNotFound.getCode().toString());
        }

        //获取目标楼盘对象
        EstatePo targetEstate = estateDao.getById(request.getTargetEstateId());
        if (targetEstate == null) {
            throw new RuntimeException(ResultCode.EstateNotFound.getCode().toString());
        }

        //写日志
        List<String> logList = new ArrayList<>();
        buildingTransfreItems.forEach((x) -> {
            logList.add(String.format("转移%s-%s-%s到%s-%s<br/>", originEstate.getEstateCode(), originEstate.getEstateName(), x.getBuildingName(), targetEstate.getEstateCode(), targetEstate.getEstateName()));
        });
        Integer result = buildingDao.batchTransferBuilding(request.getBuildingIds(), originEstateId, request.getTargetEstateId());
        operationLogService.batchInsert(FunctionModuleEnum.EstateFrame, OperationItemEnum.BuildUnit, OpertionTypeEnum.Change, logList);
        ccaiUpdateDao.addBuildingBatchTransfer(buildingTransfreItems, targetEstate, originEstate);
        return result > -1;
    }

    /**
     * 批量合并楼盘
     */
    public Boolean batchMergeBuilding(BatchMergeBuildingRequest request) {
        if (CollectionUtils.isEmpty(request.getOriginBuildingIds()) || request.getTargetEstateId()==null || request.getTargetEstateId() == 0 || CollectionUtils.isEmpty(request.getTargetBuildingIds()) || request.getOriginEstateId() == 0) {
            throw new RuntimeException(ResultCode.BuildingParameterError.getCode().toString());
        }

        //获取源楼盘对象
        EstatePo originEstate = estateDao.getById(request.getOriginEstateId());
        if (originEstate == null) {
            throw new RuntimeException(ResultCode.EstateNotFound.getCode().toString());
        }

        //获取目标楼盘对象
        EstatePo targetEstate = estateDao.getById(request.getTargetEstateId());
        if (targetEstate == null) {
            throw new RuntimeException(ResultCode.EstateNotFound.getCode().toString());
        }

        //源栋座
        BuildingCriteria search = new BuildingCriteria();
        search.setIncludedBuildingId(request.getOriginBuildingIds());
        List<BuildingPo> originBuildings = buildingDao.searchBuildingByEstateId(search);

        if (CollectionUtils.isEmpty(originBuildings)) {
            throw new RuntimeException(ResultCode.BuildingNotFound.getCode().toString());
        }

        //目标栋座
        BuildingCriteria targetSearch = new BuildingCriteria();
        targetSearch.setIncludedBuildingId(request.getTargetBuildingIds());
        List<BuildingPo> searchTargetBuildings = buildingDao.searchBuildingByEstateId(targetSearch);
        if (CollectionUtils.isEmpty(searchTargetBuildings)) {
            throw new RuntimeException(ResultCode.BuildingNotFound.getCode().toString());
        }
        List<BuildingPo> targetBuildings=new ArrayList<>();
        for (Long targerBid : request.getTargetBuildingIds())
        {
            Optional<BuildingPo> poTemp=searchTargetBuildings.stream().filter(x->x.getBuildingID().equals(targerBid)).findFirst();
            if(poTemp.isPresent()) {
                targetBuildings.add(poTemp.get());
            }
        }
        List<BuildingPo> orderedOriginBuildings = originBuildings.stream()
                .filter(x -> request.getOriginBuildingIds().contains(x.getBuildingID()))
                .collect(Collectors.toList());
        List<BuildingPo> orderedTargetBuildings = targetBuildings.stream()
                .filter(x -> request.getTargetBuildingIds().contains(x.getBuildingID()))
                .collect(Collectors.toList());


        List<String> logList = new ArrayList<>();
        for (int i = 0; i < orderedOriginBuildings.size(); i++) {
            BuildingPo oBuliding = orderedOriginBuildings.get(i);
            BuildingPo tBuliding = orderedTargetBuildings.get(i);
            if (!oBuliding.getBuildingType().equals(tBuliding.getBuildingType())) {
                throw new RuntimeException(ResultCode.BuildingMergeEqualType.getCode().toString());
            }
            String logDetail = String.format("合并%s-%s-%s到%s-%s-%s",
                    originEstate.getEstateCode(), originEstate.getEstateName(), oBuliding.getBuildingName(), targetEstate.getEstateCode(), targetEstate.getEstateName(), tBuliding.getBuildingName());
            logList.add(logDetail);
        }
        Integer result = buildingDao.batchMergeBuilding(request.getOriginBuildingIds(), request.getTargetBuildingIds(), request.getOriginEstateId(), request.getTargetEstateId());
        operationLogService.batchInsert(FunctionModuleEnum.EstateFrame, OperationItemEnum.BuildUnit, OpertionTypeEnum.Change, logList);
        return true;
    }

    /**
     * 批量锁定/解锁
     */
    public Boolean batchSetLockBuilding(BatchSetLockBuildingRequest request) {
        if (CollectionUtils.isEmpty(request.getBuildingIds()) || (request.getDenyAdd() == null && request.getDenyDelete() == null)) {
            throw new RuntimeException(ResultCode.BuildingParameterError.getCode().toString());
        }
        //栋座
        BuildingCriteria search = new BuildingCriteria();
        search.setIncludedBuildingId(request.getBuildingIds());
        List<BuildingPo> buildings = buildingDao.searchBuildingByEstateId(search);
        if (CollectionUtils.isEmpty(buildings)) {
            throw new RuntimeException(ResultCode.BuildingNotFound.getCode().toString());
        }
        EstatePo estate = estateDao.getById(buildings.get(0).getEstateID());
        if (estate == null) {
            throw new RuntimeException(ResultCode.EstateNotFound.getCode().toString());
        }
        Boolean isBan = false;
        if ((request.getDenyAdd() !=null&&request.getDenyAdd())
                ||(request.getDenyDelete()!=null && request.getDenyDelete())) {
            isBan = true;
        }
        List<String> logList = new ArrayList<>();
        for (int i = 0; i < buildings.size(); i++) {
            String logDetailPart = "";
            logDetailPart += isBan ? "禁止" : "允许";
            if (request.getDenyAdd()!=null && request.getDenyAdd()) {
                logDetailPart += "新增";
            } else if (request.getDenyDelete()!=null && request.getDenyDelete()) {
                logDetailPart += "删除";
            }
            String logDetail = String.format("%s-%s-%s设置为：%s", estate.getEstateCode(), estate.getEstateName(), buildings.get(i).getBuildingName(), logDetailPart);
            logList.add(logDetail);
        }
        BatchLockBuildingPo batchLockBuildingPo = new BatchLockBuildingPo();
        batchLockBuildingPo.setBuildingIds(request.getBuildingIds());
        batchLockBuildingPo.setDenyAdd(request.getDenyAdd());
        batchLockBuildingPo.setDenyDelete(request.getDenyDelete());

        Integer result = buildingDao.batchSetLockBuilding(batchLockBuildingPo);

        operationLogService.batchInsert(FunctionModuleEnum.EstateFrame, OperationItemEnum.BuildUnit, OpertionTypeEnum.Change, logList);

        return result > -1;
    }

    /**
     * 设置栋座继承修改
     */
    public Boolean isInheritUpdateBuilding(IsInheritUpdateBuildingRequest request) {
        if (request.getEstateID() == null || request.getEstateID() == 0) {
            throw new RuntimeException(ResultCode.BuildingParameterError.getCode().toString());
        }
        IsInheritUpdateBuildingPo isInheritUpdateBuildingPo = new IsInheritUpdateBuildingPo();
        isInheritUpdateBuildingPo.setEstateID(request.getEstateID());
        isInheritUpdateBuildingPo.setElevatorNumber(request.getElevatorNumber());
        isInheritUpdateBuildingPo.setElevatorRoomNumber(request.getElevatorRoomNumber());
        isInheritUpdateBuildingPo.setStairType(request.getStairType());
        isInheritUpdateBuildingPo.setStartFloor(request.getStartFloor());
        isInheritUpdateBuildingPo.setTotalFloors(request.getTotalFloors());

        Integer result = buildingDao.batchIsInheritUpdate(isInheritUpdateBuildingPo);
        return result > -1;
    }

    /**
     * 获取和楼盘端口一致的栋座
     */
    public PageInfo<BuildingPo> searchBuildingByEstatePeerCompany(SearchBuildingByEstatePeerCompanyRequest request) {
        BuildingByEstatePeerCompanyCriteria criteria = new BuildingByEstatePeerCompanyCriteria();
        BeanUtils.copyProperties(request, criteria);
        PageInfo<BuildingPo> pageInfo = buildingDao.searchBuildingByEstatePeerCompany(criteria);
        return pageInfo;
    }

    /**
     * 修改栋座竣工年份
     */
    public Boolean updateBuildingCompleteYear(UpdateBuildingCompleteYearRequest request) {
        if (CollectionUtils.isEmpty(request.getBuildingIds())) {
            throw new RuntimeException(ResultCode.BuildingParameterError.getCode().toString());
        }
        Calendar c = Calendar.getInstance();//获取⼀个⽇历实例
        c.set(request.getCompleteYear(), 0, 1);//设定⽇历的⽇期
        Integer result =buildingDao.updateCompleteYearByBuildingIds(request.getBuildingIds(),c.getTime(),request.getDenyAdd(),request.getDenyDelete());
        String logDetail= String.format("栋座ID%s修改<br/>栋座竣工年份：%s<br/>禁止新增：%s<br/>禁止删除：%s", request.getBuildingIds().toString(),request.getCompleteYear(),
                request.getDenyAdd()?"是":"否",request.getDenyDelete()?"是":"否");
        operationLogService.insert(FunctionModuleEnum.EstateFrame, OperationItemEnum.BuildUnit, OpertionTypeEnum.Change, logDetail);

        return result > 0;
    }

    /**
     * 批量更新栋座学校
     */
    public Boolean batchUpdateBuildingSchool(BatchUpdateBuildingSchoolRequest request) {
        if (CollectionUtils.isEmpty(request.getBuildingIds())) {
            throw new RuntimeException(ResultCode.BuildingParameterError.getCode().toString());
        }
        return buildingDao.batchUpdateBuildingSchool(request.getBuildingIds(), request.getSchoolIds());
    }

    /*
     * @Author huzq
     * @Description   根据楼盘名称和 栋座名称，模糊查询
     * @Date 17:43 2022/9/8
     * @Param [request]
     * @return com.github.pagehelper.PageInfo<com.centaline.hdc.entity.po.building.BuildingPo>
     **/
    public PageInfo<BuildingPo> searchBuildingList(SearchBuildingRequest request) {
        BuildingCriteria criteria=new BuildingCriteria();
        BeanUtils.copyProperties(request,criteria);
        return  buildingDao.searchBuildingList(criteria);
    }
}
