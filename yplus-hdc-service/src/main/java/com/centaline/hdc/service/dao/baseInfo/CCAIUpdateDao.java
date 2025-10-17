package com.centaline.hdc.service.dao.baseInfo;

import com.baomidou.dynamic.datasource.annotation.DS;
import com.centaline.hdc.entity.po.building.BuildingPo;
import com.centaline.hdc.entity.po.estate.EstatePo;
import com.centaline.hdc.entity.po.house.HousePo;
import com.centaline.hdc.entity.po.house.SimpleHousePo;
import com.centaline.hdc.entity.po.operationLog.CCAIUpdateLog;
import com.centaline.hdc.service.mapper.CCAIUpdateMapper;
import org.apache.commons.lang3.StringUtils;
import org.springframework.stereotype.Component;
import org.springframework.util.CollectionUtils;

import javax.annotation.Resource;
import java.util.*;

@Component
@DS("hdc")
public class CCAIUpdateDao {
    @Resource
    private CCAIUpdateMapper ccaiUpdateMapper;

    public void addEstateChange(EstatePo estate, EstatePo oldEstate) {
        List<CCAIUpdateLog> ccaiUpdateLogs = new ArrayList<>();
        if (estate.getCertName() == null) {
            estate.setCertName("");
        }
        if (oldEstate.getCertName() == null) {
            oldEstate.setCertName("");
        }
        if (!estate.getCertName().equals(oldEstate.getCertName())) {
            CCAIUpdateLog ccaiUpdateLog = new CCAIUpdateLog();
            ccaiUpdateLog.setEstateID(estate.getEstateID());
            ccaiUpdateLog.setOldValue(oldEstate.getCertName());
            ccaiUpdateLog.setNewValue(estate.getCertName());
            ccaiUpdateLog.setUpdateLog(String.format("【编辑】【楼盘产证名】由{%s}改成{%s}", oldEstate.getCertName(), estate.getCertName()));
            ccaiUpdateLogs.add(ccaiUpdateLog);
        } else if (StringUtils.isEmpty(oldEstate.getCertName()) && estate.getEstateName() != null && !estate.getEstateName().equals(oldEstate.getEstateName())) {
            CCAIUpdateLog ccaiUpdateLog = new CCAIUpdateLog();
            ccaiUpdateLog.setEstateID(estate.getEstateID());
            ccaiUpdateLog.setOldValue(oldEstate.getEstateName());
            ccaiUpdateLog.setNewValue(estate.getEstateName());
            ccaiUpdateLog.setUpdateLog(String.format("【编辑】【楼盘名】由{%s}改成{%s}", oldEstate.getEstateName(), estate.getEstateName()));
            ccaiUpdateLogs.add(ccaiUpdateLog);
        }
        batchInsert(ccaiUpdateLogs);
    }

    public void addBuildingChange(BuildingPo building, BuildingPo oldBuilding, EstatePo estatePo) {
        List<CCAIUpdateLog> ccaiUpdateLogs = new ArrayList<>();

        if (building.getCertName() == null) {
            building.setCertName("");
        }
        if (oldBuilding.getCertName() == null) {
            oldBuilding.setCertName("");
        }
        if (!building.getCertName().equals(oldBuilding.getCertName())) {
            CCAIUpdateLog ccaiUpdateLog = new CCAIUpdateLog();
            ccaiUpdateLog.setBuildingID(building.getBuildingID());
            ccaiUpdateLog.setOldValue(oldBuilding.getCertName());
            ccaiUpdateLog.setNewValue(building.getCertName());
            ccaiUpdateLog.setUpdateLog(String.format("【编辑】【栋座产证名】由{%s}改成{%s},%s",
                    oldBuilding.getCertName(), building.getCertName(), getEstateName(estatePo)));
            ccaiUpdateLogs.add(ccaiUpdateLog);
        } else if (StringUtils.isEmpty(oldBuilding.getCertName()) && building.getBuildingName() != null && !building.getBuildingName().equals(oldBuilding.getBuildingName())) {
            CCAIUpdateLog ccaiUpdateLog = new CCAIUpdateLog();
            ccaiUpdateLog.setBuildingID(building.getBuildingID());
            ccaiUpdateLog.setOldValue(oldBuilding.getBuildingName());
            ccaiUpdateLog.setNewValue(building.getBuildingName());
            ccaiUpdateLog.setUpdateLog(String.format("【编辑】【栋座名】由{%s}改成{%s},%s"
                    , oldBuilding.getBuildingName(), building.getBuildingName(), getEstateName(estatePo)));
            ccaiUpdateLogs.add(ccaiUpdateLog);
        }
        batchInsert(ccaiUpdateLogs);
    }

    public void addHouseRoomChange(List<SimpleHousePo> newHousePo, List<SimpleHousePo> oldHousePo, EstatePo estatePo, BuildingPo buildingPo) {
        for (SimpleHousePo house : newHousePo) {
            SimpleHousePo oldHouse = oldHousePo.stream().filter(x -> x.houseID.equals(house.getHouseID())).findFirst().get();
            List<CCAIUpdateLog> ccaiUpdateLogs = new ArrayList<>();
            if (house.getHouseRightName() == null) {
                house.setHouseRightName("");
            }
            if (oldHouse.getHouseRightName() == null) {
                oldHouse.setHouseRightName("");
            }
            if (!house.getHouseRightName().equals(oldHouse.getHouseRightName())) {
                CCAIUpdateLog ccaiUpdateLog = new CCAIUpdateLog();
                ccaiUpdateLog.setHouseID(house.getHouseID());
                ccaiUpdateLog.setOldValue(oldHouse.getHouseRightName());
                ccaiUpdateLog.setNewValue(house.getHouseRightName());
                ccaiUpdateLog.setUpdateLog(String.format("【批量编辑】【房号产证名】由{%s}改成{%s},%s,%s",
                        oldHouse.getHouseRightName(), house.getHouseRightName(), getEstateName(estatePo), getBuildingName(buildingPo)));
                ccaiUpdateLogs.add(ccaiUpdateLog);
            }
            if (!house.getRoomNo().equals(oldHouse.getRoomNo())) {
                CCAIUpdateLog ccaiUpdateLog = new CCAIUpdateLog();
                ccaiUpdateLog.setHouseID(house.getHouseID());
                ccaiUpdateLog.setOldValue(oldHouse.getRoomNo());
                ccaiUpdateLog.setNewValue(house.getRoomNo());
                ccaiUpdateLog.setUpdateLog(String.format("【批量编辑】【房间号】由{%s}改成{%s},%s,%s"
                        , oldHouse.getRoomNo(), house.getRoomNo(), getEstateName(estatePo), getBuildingName(buildingPo)));
                ccaiUpdateLogs.add(ccaiUpdateLog);
            }
            if (!house.getFloor().equals(oldHouse.getFloor())) {
                CCAIUpdateLog ccaiUpdateLog = new CCAIUpdateLog();
                ccaiUpdateLog.setHouseID(house.getHouseID());
                ccaiUpdateLog.setOldValue(oldHouse.getRoomNo());
                ccaiUpdateLog.setNewValue(house.getRoomNo());
                ccaiUpdateLog.setUpdateLog(String.format("【批量编辑】【楼层】由{%s}改成{%s},%s,%s"
                        , oldHouse.getFloor(), house.getFloor(), getEstateName(estatePo), getBuildingName(buildingPo)));
                ccaiUpdateLogs.add(ccaiUpdateLog);
            }
            batchInsert(ccaiUpdateLogs);
        }
    }

    public void addHouseChange(HousePo house, HousePo oldHouse, EstatePo estatePo, BuildingPo buildingPo) {
        List<CCAIUpdateLog> ccaiUpdateLogs = new ArrayList<>();
        if (house.getHouseRightName() == null) {
            house.setHouseRightName("");
        }
        if (oldHouse.getHouseRightName() == null) {
            oldHouse.setHouseRightName("");
        }
        if (!house.getHouseRightName().equals(oldHouse.getHouseRightName())) {
            CCAIUpdateLog ccaiUpdateLog = new CCAIUpdateLog();
            ccaiUpdateLog.setHouseID(house.getHouseID());
            ccaiUpdateLog.setOldValue(oldHouse.getHouseRightName());
            ccaiUpdateLog.setNewValue(house.getHouseRightName());
            ccaiUpdateLog.setUpdateLog(String.format("【编辑】【房号产证名】由{%s}改成{%s},%s,%s",
                    oldHouse.getHouseRightName(), house.getHouseRightName(), getEstateName(estatePo), getBuildingName(buildingPo)));
            ccaiUpdateLogs.add(ccaiUpdateLog);
        } else if (StringUtils.isEmpty(oldHouse.getHouseRightName()) && house.getRoomNo() != null && !house.getRoomNo().equals(oldHouse.getRoomNo())) {
            CCAIUpdateLog ccaiUpdateLog = new CCAIUpdateLog();
            ccaiUpdateLog.setHouseID(house.getHouseID());
            ccaiUpdateLog.setOldValue(oldHouse.getRoomNo());
            ccaiUpdateLog.setNewValue(house.getRoomNo());
            ccaiUpdateLog.setUpdateLog(String.format("【编辑】【房间号】由{%s}改成{%s},%s,%s"
                    , oldHouse.getRoomNo(), house.getRoomNo(), getEstateName(estatePo), getBuildingName(buildingPo)));
            ccaiUpdateLogs.add(ccaiUpdateLog);
        }
        batchInsert(ccaiUpdateLogs);
    }

    public void addBuildingBatchTransfer(List<BuildingPo> buildingPoList, EstatePo estate, EstatePo oldEstate) {
        if (estate.getCertName() == null) {
            estate.setCertName("");
        }
        if (oldEstate.getCertName() == null) {
            oldEstate.setCertName("");
        }
        List<CCAIUpdateLog> ccaiUpdateLogs = new ArrayList<>();
        for (BuildingPo building : buildingPoList) {
            CCAIUpdateLog ccaiUpdateLog = new CCAIUpdateLog();
            ccaiUpdateLog.setBuildingID(building.getBuildingID());
            ccaiUpdateLog.setOldValue(building.getBuildingName());
            ccaiUpdateLog.setNewValue(building.getBuildingName());
            ccaiUpdateLog.setUpdateLog(String.format("【转移】【栋座名称】{%s}【接收方楼盘产证名】{%s}【接收方楼盘名】{%s}", building.getBuildingName(), estate.getCertName(), estate.getEstateName()));
            ccaiUpdateLogs.add(ccaiUpdateLog);
        }
        batchInsert(ccaiUpdateLogs);
    }


    public void addHouseBatchTransfer(List<HousePo> housePoList, EstatePo estate, EstatePo oldEstate, BuildingPo building, BuildingPo oldBuilding) {
        if (estate.getCertName() == null) {
            estate.setCertName("");
        }
        if (oldEstate.getCertName() == null) {
            oldEstate.setCertName("");
        }
        if (building.getCertName() == null) {
            building.setCertName("");
        }
        if (oldBuilding.getCertName() == null) {
            oldBuilding.setCertName("");
        }
        List<CCAIUpdateLog> ccaiUpdateLogs = new ArrayList<>();
        for (HousePo house : housePoList) {
            CCAIUpdateLog ccaiUpdateLog = new CCAIUpdateLog();
            ccaiUpdateLog.setHouseID(house.getHouseID());
            ccaiUpdateLog.setOldValue(house.getRoomNo());
            ccaiUpdateLog.setNewValue(house.getRoomNo());
            ccaiUpdateLog.setUpdateLog(String.format("【转移】【房间号】{%s}【接收方楼盘名】{%s}【接收方楼盘产证名】{%s}【接收方栋座名】{%s}【接收方栋座产证名】{%s}"
                    , house.getRoomNo()
                    , estate.getEstateName()
                    , estate.getCertName()
                    , building.getBuildingName()
                    , building.getCertName()));
            ccaiUpdateLogs.add(ccaiUpdateLog);
        }
        batchInsert(ccaiUpdateLogs);
    }


    private String getEstateName(EstatePo estatePo) {
        if (estatePo == null)
            return "";
        if (!StringUtils.isEmpty(estatePo.getEstateName())) {
            return String.format("【楼盘名】{%s}", estatePo.getEstateName());
        }
        return "";
    }

    private String getBuildingName(BuildingPo buildingPo) {
        if (buildingPo == null)
            return "";
        if (!StringUtils.isEmpty(buildingPo.getBuildingName())) {
            return String.format("【栋座名】{%s}", buildingPo.getBuildingName());
        }
        return "";
    }

    /**
     * 批量插入
     */
    private void batchInsert(List<CCAIUpdateLog> list) {
        if (!CollectionUtils.isEmpty(list)) {
            ccaiUpdateMapper.batchInsert(list);
        }
    }
}