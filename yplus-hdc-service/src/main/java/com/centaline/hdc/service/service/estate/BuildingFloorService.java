package com.centaline.hdc.service.service.estate;

import cn.hutool.core.util.StrUtil;
import com.centaline.hdc.entity.dto.ResultCode;
import com.centaline.hdc.entity.dto.request.buildingFloor.*;
import com.centaline.hdc.entity.enums.FunctionModuleEnum;
import com.centaline.hdc.entity.enums.OperationItemEnum;
import com.centaline.hdc.entity.enums.OpertionTypeEnum;
import com.centaline.hdc.entity.po.building.BuildingFloorPo;
import com.centaline.hdc.entity.po.building.BuildingMappingFloor;
import com.centaline.hdc.entity.po.building.BuildingPo;
import com.centaline.hdc.entity.po.building.GenerateBuildingFloorPo;
import com.centaline.hdc.service.dao.estate.BuildingDao;
import com.centaline.hdc.service.dao.estate.BuildingFloorDao;
import com.centaline.hdc.service.utils.CompareUtils.CompareUtils;
import com.centaline.hdc.service.dao.estate.*;
import com.centaline.hdc.service.service.baseInfo.OperationLogService;
import org.apache.commons.lang3.StringUtils;
import org.springframework.beans.BeanUtils;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;
import org.springframework.util.CollectionUtils;

import java.util.ArrayList;
import java.util.Arrays;
import java.util.List;
import java.util.Objects;
import java.util.stream.Collectors;

/**
 * 栋座服务
 * */
@Service
public class BuildingFloorService {

    @Autowired
    private BuildingFloorDao buildingFloorDao;
    @Autowired
    private OperationLogService operationLogService;

    @Autowired
    private BuildingService buildingService;

    @Autowired
    private BuildingDao buildingDao;
    @Autowired
    private CompareUtils<BuildingFloorPo> compareUtils;

    /**
     * 获取栋座楼层列表
     */
    public List<BuildingFloorPo> getBuildingFloorByBuildingId(GetBuildingFloorByBuildingIdRequest request) {
        if (request.getBuildingId() == null || request.getBuildingId() == 0) {
            throw new RuntimeException(ResultCode.ParameterVerificationFailed.getCode().toString());
        }
        return buildingFloorDao.getByBuildingId(request.getBuildingId());
    }

    /**
     * 获取栋座楼层信息
     */
    public BuildingFloorPo getBuildingFloorByFloorId(GetBuildingFloorByFloorIdRequest request) {
        if (request.getFloorId() == null || request.getFloorId() == 0) {
            throw new RuntimeException(ResultCode.ParameterVerificationFailed.getCode().toString());
        }
        BuildingFloorPo buildingFloorPo = buildingFloorDao.getById(request.getFloorId());
        // 楼层有就用楼层得  楼层没有用栋座的
        if(buildingFloorPo !=null){
            BuildingPo buildingPo = buildingDao.getById(buildingFloorPo.getBuildingID());
            if(StrUtil.isBlank(buildingFloorPo.getElectricityType()) && StrUtil.isNotBlank(buildingPo.getElectricityType())){
                buildingFloorPo.setElectricityType(buildingPo.getElectricityType());
            }
            if(StrUtil.isBlank(buildingFloorPo.getWaterType()) && StrUtil.isNotBlank(buildingPo.getWaterType())){
                buildingFloorPo.setWaterType(buildingPo.getWaterType());
            }

        }
        return buildingFloorPo;
    }

    /**
     * 增加楼层动作信息
     */
    public Boolean batchAddOrUpdateBuildingFloor(BatchAddOrUpdateBuildingFloorRequest request) {
        if (CollectionUtils.isEmpty(request.getModels())) {
            throw new RuntimeException(ResultCode.ParameterVerificationFailed.getCode().toString());
        }
        List<BuildingFloorPo> addList = request.getModels().stream().filter(x -> (x.getFloorID() == null || x.getFloorID() == 0)).collect(Collectors.toList());
        List<BuildingFloorPo> updateList = request.getModels().stream().filter(x -> (x.getFloorID() != null && x.getFloorID() > 0)).collect(Collectors.toList());
        if (!CollectionUtils.isEmpty(addList)) {
            List<BuildingFloorPo> floorPos = buildingFloorDao.getByBuildingId(addList.get(0).getBuildingID());
            if (!CollectionUtils.isEmpty(floorPos)) {
                floorPos.forEach(x -> {
                    addList.forEach(y -> {
                        if (x.getFloorName().equals(y.getFloorName())) {
                            Throwable throwable = new Throwable(String.format("栋座已存在楼层名称为：%s", y.getFloorName()));
                            throw new RuntimeException(throwable);
                        }
                    });
                });
            }
        }
        List<String> logAddList = new ArrayList<>();
        List<String> logEditList = new ArrayList<>();
        addList.forEach(x -> {
            buildingFloorDao.insert(x);
            String logDetail = String.format("新增栋座楼层%s-%s",
                    x.getBuildingID(), x.getFloorName());
            logAddList.add(logDetail);

        });


        BuildingFloorPo buildingFloorPo= updateList.stream().findFirst().orElse(null);
        if(buildingFloorPo!=null){
            List<Long> floorIds= updateList.stream().map(BuildingFloorPo::getFloorID).collect(Collectors.toList());
            BuildingPo buildingPo = buildingDao.getById(buildingFloorPo.getBuildingID());
            // 忽略比较的字段
            List<String> ignoreCompareFields = Arrays.asList("floorName","propertyRightYears","electricityType","waterType","propertyManagementFeeDesc"
                    ,"elevatorRoomNumber","floorHight","airConditioningOpenTime","airFeeDesc","airFeeType");
            updateList.forEach(x -> {
                BuildingFloorPo floorPo = buildingFloorDao.getById(Math.toIntExact(x.getFloorID()));
                String compareLog = compareUtils.compare(floorPo, x,ignoreCompareFields);
                String logDetail = String.format("修改栋座楼层%s-%s：<br/>%s",
                        buildingPo.getBuildingName(), floorPo.getFloorName(),compareLog);
                logEditList.add(logDetail);
            });

            buildingFloorDao.updateBatchByIds(buildingFloorPo,floorIds);

        }

        if (logAddList.size() > 0) {
            operationLogService.batchInsert(FunctionModuleEnum.EstateFrame, OperationItemEnum.BuildingFloor, OpertionTypeEnum.Add, logAddList);
        }
        if (logEditList.size() > 0) {
            operationLogService.batchInsert(FunctionModuleEnum.EstateFrame, OperationItemEnum.BuildingFloor, OpertionTypeEnum.Change, logEditList);
        }
        return true;
    }

    /**
     * 删除栋座楼层
     */
    public Boolean deleteBuildingFloor(DeleteBuildingFloorRequest request) {
        if (request.getBuildingID() == null && CollectionUtils.isEmpty(request.getFloorIds())) {
            throw new RuntimeException(ResultCode.ParameterVerificationFailed.getCode().toString());
        }
        Integer result = 0;
        List<String> logDeleteList = new ArrayList<>();
        if (!CollectionUtils.isEmpty(request.getFloorIds())) {
            result = buildingFloorDao.deleteForIds(request.getFloorIds());
            request.getFloorIds().forEach(x -> {
                String logDetail = String.format("删除栋座楼层:楼层ID %s<br/>",
                        x);
                logDeleteList.add(logDetail);
            });
            operationLogService.batchInsert(FunctionModuleEnum.EstateFrame, OperationItemEnum.BuildingFloor, OpertionTypeEnum.Delete, logDeleteList);

        } else if (request.getBuildingID() != null && request.getBuildingID() > 0) {
            result = buildingFloorDao.deleteForBuildingId(request.getBuildingID());
            operationLogService.insert(FunctionModuleEnum.EstateFrame, OperationItemEnum.BuildingFloor, OpertionTypeEnum.Delete,
                    String.format("删除栋座楼层:栋座ID %s", request.getBuildingID()));
        }
        return result > -1;
    }

    /**
     * 验证楼层名称
     */
    public Boolean checkBuildingFloor(CheckBuildingFloorRequest request) {
        if (request.getBuildingID() == null || request.getBuildingID() == 0 || StringUtils.isEmpty(request.getFloorName())) {
            throw new RuntimeException(ResultCode.BuildingParameterError.getCode().toString());
        }
        return buildingFloorDao.checkFloorName(request.getBuildingID(), request.getFloorName()) > 0;
    }


    /**
     * 批量新增栋座楼层 按起始楼层来
     */
    public Boolean batchGenerateBuildingFloor(BatchGenerateBuildingFloorRequest request) {
        if (request.getModel() == null || request.getModel().getStartFloor() == null || request.getModel().getTotalFloors() == null || request.getModel().getBuildingID() == null) {
            throw new RuntimeException(ResultCode.BuildingParameterError.getCode().toString());
        }
        BuildingPo building = buildingDao.getById(request.getModel().getBuildingID());
        Integer totalFloors = building == null ? 0 : building.getTotalFloors();
        List<BuildingFloorPo> buildingFloorPos = buildingFloorDao.getByBuildingId(request.getModel().getBuildingID());
        Integer buildingFloorPosCount = buildingFloorPos == null ? 0
                : buildingFloorPos.stream().filter(x -> Integer.parseInt(x.searchFloor) >= 0).collect(Collectors.toList()).size();


        int num = 0;
        for (int i = request.getModel().getStartFloor(); i <= request.getModel().getTotalFloors(); i++) {
            String finalI = String.valueOf(i);
            BuildingFloorPo buildingFloorPo = buildingFloorPos == null ? null : buildingFloorPos.stream().filter(t -> Objects.equals(t.getFloorName(), finalI)).findFirst().orElse(null);
            if (buildingFloorPo == null) {
                num++;
            }
        }
        if (num + buildingFloorPosCount > totalFloors) {
            throw new RuntimeException(ResultCode.BuildingFloorTotalFloorsLimit.getCode().toString());
        }

        buildingFloorDao.batchAdd(request.getModel());

        operationLogService.insert(FunctionModuleEnum.EstateFrame, OperationItemEnum.BuildingFloor, OpertionTypeEnum.Add,
                String.format("批量新增栋座楼层:栋座ID %s 开始楼层 %s 结束楼层 %s", request.getModel().getBuildingID(), request.getModel().getStartFloor(), request.getModel().getTotalFloors()));
        return true;
    }


    public Boolean batchUpdateBuildingFloorBase(BatchGenerateBuildingFloorBaseRequest request) {
        if (CollectionUtils.isEmpty(request.getUpdateFloorIds()) || request.getBuildingID() == null) {
            throw new RuntimeException(ResultCode.ParameterVerificationFailed.getCode().toString());
        }
        List<BuildingFloorPo> updateList = new ArrayList<>();
        List<BuildingFloorPo> floorPos = buildingFloorDao.getByBuildingId(request.getBuildingID());
        if (!CollectionUtils.isEmpty(floorPos)) {
            floorPos.forEach(x -> {
                request.getUpdateFloorIds().forEach(y -> {
                    if (x.getFloorID().equals(y)) {
                        updateList.add(x);
                    }
                });
            });
        }
        if (CollectionUtils.isEmpty(updateList)) {
            throw new RuntimeException(ResultCode.BuildingFloorNotExists.getCode().toString());
        }
        List<Long> updateFloorIds = updateList.stream().map(BuildingFloorPo::getFloorID).collect(Collectors.toList());
        List<String> logEditList = new ArrayList<>();

        BuildingPo buildingPo = buildingDao.getById(request.getBuildingID());
        // 忽略比较的字段
        List<String> ignoreCompareFields = Arrays.asList("floorName","estateBusinessType","noPublic","isOnlyRent","roomNoRule","propertyUsage");
        updateList.forEach(x -> {
            BuildingFloorPo floorPo = new BuildingFloorPo();
            BeanUtils.copyProperties(request, floorPo);
            String compareLog = compareUtils.compare(floorPo, x, ignoreCompareFields);
            String logDetail = String.format("修改栋座楼层%s-%s：<br/>%s",
                    buildingPo.getBuildingName(), x.getFloorName(), compareLog);
            logEditList.add(logDetail);
        });
        GenerateBuildingFloorPo floorPo = new GenerateBuildingFloorPo();
        BeanUtils.copyProperties(request, floorPo);
        buildingFloorDao.batchUpdateBuildingFloorBase(buildingPo.getBuildingID(), updateFloorIds, floorPo);
        if (logEditList.size() > 0) {
            operationLogService.batchInsert(FunctionModuleEnum.EstateFrame, OperationItemEnum.BuildingFloor, OpertionTypeEnum.Change, logEditList);
        }
        return true;
    }

    /**
     * 批量新增栋座楼层 按起始楼层来
     */
    public Boolean updateBuildingFloor(UpdateBuildingFloorRequest request) {
        if (request.getModel() == null || request.getModel().getBuildingID() == null || request.getModel().getFloorID() == null
                || StringUtils.isEmpty(request.getModel().getFloorName())
                || request.getModel().getMappingFloorID()==null) {
            throw new RuntimeException(ResultCode.BuildingParameterError.getCode().toString());
        }
        try {

            GetBuildingFloorByFloorIdRequest getRequest = new GetBuildingFloorByFloorIdRequest();
            getRequest.setFloorId(request.getModel().getFloorID().intValue());
            BuildingFloorPo oldBuildingFloor = this.getBuildingFloorByFloorId(getRequest);
            Integer result = buildingFloorDao.updateById(request.getModel());

            String logDetail = compareUtils.compare(oldBuildingFloor, request.getModel(),null);
            operationLogService.insert(FunctionModuleEnum.EstateFrame, OperationItemEnum.BuildingFloor, OpertionTypeEnum.Change,
                    String.format("栋座ID %s 楼层ID%s 楼层名称 %s修改:<br/> %s", request.getModel().getBuildingID(), request.getModel().getFloorID(), request.getModel().getFloorName(),logDetail));

        } catch (Exception ex) {
            Throwable throwable = new Throwable(ex.getMessage());
            throw new RuntimeException(throwable);
        }
        return true;
    }
    /**
     * 新增栋座楼层 按起始楼层来
     */
    public Boolean addBuildingFloor(AddBuildingFloorRequest request) {
        if (request.getModel() == null || request.getModel().getBuildingID() == null
                || StringUtils.isEmpty(request.getModel().getFloorName())
                || request.getModel().getMappingFloorID() == null) {
            throw new RuntimeException(ResultCode.BuildingParameterError.getCode().toString());
        }

        BuildingPo building = buildingDao.getById(request.getModel().getBuildingID());
        List<BuildingFloorPo> floorPos = buildingFloorDao.getByBuildingId(request.getModel().getBuildingID());
        if (!CollectionUtils.isEmpty(floorPos)) {
            floorPos.forEach(x -> {
                if (x.getFloorName().equals(request.getModel().getFloorName())) {
                    Throwable throwable = new Throwable(String.format("栋座已存在楼层名称为：%s", request.getModel().getFloorName()));
                    throw new RuntimeException(throwable);
                }
            });

            int floorSize = floorPos.stream().filter(x -> Integer.parseInt(x.searchFloor) >= 0).collect(Collectors.toList()).size();
            if (building.getTotalFloors() != null && floorSize >= building.getTotalFloors()) {
                throw new RuntimeException(ResultCode.BuildingFloorTotalFloorsLimit.getCode().toString());
            }
        }
        buildingFloorDao.insert(request.getModel());
        operationLogService.insert(FunctionModuleEnum.EstateFrame, OperationItemEnum.BuildingFloor, OpertionTypeEnum.Add,
                String.format("新增栋座楼层:栋座ID %s 楼层名称 %s", request.getModel().getBuildingID(), request.getModel().getFloorName()));

        return true;
    }


    /**
     * 获取所有楼层字典
     */
   public List<BuildingMappingFloor> getAllMappingFloor() {
       return buildingFloorDao.getAllMappingFloor();
   }
}