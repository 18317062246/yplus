package com.centaline.hdc.service.service.baseInfo;


import com.centaline.hdc.entity.dto.ResultCode;
import com.centaline.hdc.entity.dto.request.buildingStreet.AddOrUpdateBuildingStreetRequest;
import com.centaline.hdc.entity.dto.request.buildingStreet.GetBuildingStreetByBuildingIdRequest;
import com.centaline.hdc.entity.enums.FunctionModuleEnum;
import com.centaline.hdc.entity.enums.OperationItemEnum;
import com.centaline.hdc.entity.enums.OpertionTypeEnum;
import com.centaline.hdc.entity.po.building.BuildingStreetPo;
import com.centaline.hdc.service.dao.baseInfo.BuildingStreetDao;
import org.springframework.beans.BeanUtils;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;
import org.springframework.util.CollectionUtils;

import java.util.ArrayList;
import java.util.List;

/**
 * 栋座街道Service
 * */
@Service
public class BuildingStreetService {

    @Autowired
    private BuildingStreetDao buildingStreetDao;
    @Autowired
    private OperationLogService operationLogService;


    /**
     * 根据BuildingID查找街道关联信息
     */
    public List<BuildingStreetPo> getBuildingStreetByBuildingId(GetBuildingStreetByBuildingIdRequest request) {
        if (request.getBuildingId() <= 0) {
            throw new RuntimeException(ResultCode.ParameterVerificationFailed.getCode().toString());
        }
        List<BuildingStreetPo> poList = buildingStreetDao.getByBuildingId(request.getBuildingId());
        List<BuildingStreetPo> result = new ArrayList<>();
        if (CollectionUtils.isEmpty(poList)) {
            return result;
        }
        for (BuildingStreetPo po : poList) {
            if (po.getIsDelete() == false) {
                result.add(po);
            }
        }
        return result;
    }

    /**
     * 添加/修改/删除栋座街道关联信息
     */
    public Boolean addOrUpdateBuildingStreet(AddOrUpdateBuildingStreetRequest request) {

        if (request.getModel() == null) {
            throw new RuntimeException(ResultCode.ParameterVerificationFailed.getCode().toString());
        }
        List<Long> buildingIds = new ArrayList<>();
        for (BuildingStreetPo temp : request.getModel()) {
            if (!buildingIds.contains(temp.getBuildingID())) {
                buildingIds.add(temp.getBuildingID());
            }
        }
        String message = new String();
        for (Long buildingId : buildingIds) {
            List<BuildingStreetPo> buildingStreetPos = buildingStreetDao.getByBuildingId(buildingId);
            List<BuildingStreetPo> requestList = new ArrayList<>();
            for (BuildingStreetPo temp : request.getModel()) {
                if (temp.getBuildingID().equals(buildingId)) {
                    requestList.add(temp);
                }
            }
            //历史无数据 则全部为新增
            if (CollectionUtils.isEmpty(buildingStreetPos)) {
                message += "新增栋座" + buildingId + "街道关联:";
                for (BuildingStreetPo temp : requestList) {
                    BuildingStreetPo addInfo = new BuildingStreetPo();
                    BeanUtils.copyProperties(temp, addInfo);
                    buildingStreetDao.insert(addInfo);
                    message += temp.getStreetID();
                }
            } else {
                for (BuildingStreetPo temp : requestList) {
                    for (BuildingStreetPo temp1 : buildingStreetPos) {
                        if (temp.getBuildingID().equals(temp1.getBuildingID()) && temp.getStreetID().equals(temp1.getStreetID())) {
                            //数据一直前端不传ID
                            temp.setId(temp1.getId());
                        } else {
                            temp.setId(0);
                        }
                    }
                }
                //新增列表
                List<BuildingStreetPo> addArr = new ArrayList<>();
                for (BuildingStreetPo temp : requestList) {
                    if (temp.getId() <= 0) {
                        addArr.add(temp);
                    }
                }
                //修改列表
                List<BuildingStreetPo> updateArr = new ArrayList<>();
                for (BuildingStreetPo temp : requestList) {
                    if (temp.getId() > 0) {
                        updateArr.add(temp);
                    }
                }
                //删除列表
                List<BuildingStreetPo> deleteArr = new ArrayList<>();
                for (BuildingStreetPo temp : buildingStreetPos) {
                    boolean contains = false;
                    for (BuildingStreetPo temp1 : updateArr) {
                        if (temp.getId().equals(temp1.getId())) {
                            contains = true;//修改列表已存在
                            break;
                        }
                    }
                    if (contains == false) {
                        deleteArr.add(temp);
                    }
                }
                if (addArr != null && addArr.size() > 0) {
                    message += "新增栋座" + buildingId + "街道关联:";
                    for (BuildingStreetPo temp : addArr) {
                        buildingStreetDao.insert(temp);
                        message += temp.getStreetID() + ",";
                    }
                }
                if (updateArr != null && updateArr.size() > 0) {
                    message += "修改栋座" + buildingId + "街道关联:";
                    for (BuildingStreetPo temp : updateArr) {
                        buildingStreetDao.updateById(temp);
                        message += temp.getStreetID() + ",";
                    }
                }
                if (deleteArr != null && deleteArr.size() > 0) {
                    message += "删除栋座" + buildingId + "街道关联:";
                    for (BuildingStreetPo temp : deleteArr) {
                        buildingStreetDao.markForDelete(temp.getId());
                        message += temp.getStreetID() + ",";
                    }
                }
            }
        }
        operationLogService.insert(FunctionModuleEnum.DictionaryParam,
                OperationItemEnum.Street, OpertionTypeEnum.Add, message);
        return true;
    }
}