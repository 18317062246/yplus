package com.centaline.hdc.service.service.estate;

import com.centaline.aplus.property.PropertyDataResult;
import com.centaline.aplus.property.command.property.PropertyHouseMergeRpcCmd;
import com.centaline.aplus.property.service.PropertyCommandService;
import com.centaline.hdc.entity.dto.request.house.*;
import com.centaline.hdc.entity.dto.response.house.GetSimpleHouseResponse;
import com.centaline.hdc.entity.po.building.BuildingMappingFloor;
import com.centaline.hdc.entity.po.house.*;
import com.centaline.hdc.entity.po.operationLog.CCAIUpdateLog;
import com.centaline.hdc.service.config.ServiceAppConfig;
import com.centaline.hdc.service.dao.baseInfo.CCAIUpdateDao;
import com.centaline.hdc.service.dao.baseInfo.EnumItemDao;
import com.centaline.hdc.service.dao.baseInfo.RecycleBinDao;
import com.centaline.hdc.service.dao.estate.BuildingDao;
import com.centaline.hdc.service.dao.estate.BuildingFloorDao;
import com.centaline.hdc.service.dao.estate.EstateDao;
import com.centaline.hdc.service.dao.estate.HouseDao;
import com.centaline.hdc.service.utils.CompareUtils.CompareUtils;
import com.github.pagehelper.PageInfo;
import com.centaline.hdc.entity.constants.StringConstants;
import com.centaline.hdc.entity.po.building.BuildingFloorPo;
import com.centaline.hdc.entity.constants.HDCEnumConstants;
import com.centaline.hdc.entity.dto.ResultCode;
import com.centaline.hdc.entity.enums.FunctionModuleEnum;
import com.centaline.hdc.entity.enums.MarketLevelEnum;
import com.centaline.hdc.entity.enums.OperationItemEnum;
import com.centaline.hdc.entity.enums.OpertionTypeEnum;
import com.centaline.hdc.entity.po.building.BuildingPo;
import com.centaline.hdc.entity.po.criteria.BatchTransferHouseCriteria;
import com.centaline.hdc.entity.po.criteria.EnumItemCriteria;
import com.centaline.hdc.entity.po.criteria.HouseCriteria;
import com.centaline.hdc.entity.po.criteria.UniqueHouseNoCriteria;
import com.centaline.hdc.entity.po.enumItem.EnumItemPo;
import com.centaline.hdc.entity.po.estate.EstateHouseTypeImgPo;
import com.centaline.hdc.entity.po.estate.EstatePo;
import com.centaline.hdc.service.service.baseInfo.OperationLogService;
import com.centaline.hdc.utils.ConstantUtils;
import com.centaline.hdc.utils.DataValidationUtils;
import org.apache.commons.lang3.StringUtils;
import org.apache.dubbo.config.annotation.DubboReference;
import org.springframework.beans.BeanUtils;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;
import org.springframework.util.CollectionUtils;

import java.util.*;
import java.util.stream.Collectors;

/**
 * 房间服务
 * */
@Service
public class HouseService {
    @Autowired
    private HouseDao houseDao;
    @Autowired
    private BuildingDao buildingDao;
    @Autowired
    private EstateDao estateDao;
    @Autowired
    private EnumItemDao enumItemDao;
    @Autowired
    private ServiceAppConfig serviceAppConfig;
    @Autowired
    private BuildingFloorDao buildingFloorDao;


    @Autowired
    private RecycleBinDao recycleBinDao;


    @Autowired
    private OperationLogService operationLogService;
    @Autowired
    private CompareUtils<HousePo> housePoCompareUtils;

    //A+ 房间接口
    @DubboReference(interfaceClass = PropertyCommandService.class, registry = ConstantUtils.PROPERTY)
    private PropertyCommandService propertyCommandService;
    @Autowired
    private CCAIUpdateDao ccaiUpdateDao;

    /**
     * 房间列表分页查询
     */
    public PageInfo<HousePo> searchHouse(SearchHouseRequest request) {
        HouseCriteria criteria = new HouseCriteria();
        BeanUtils.copyProperties(request, criteria);
        return houseDao.searchByCriteria(criteria);
    }

    /**
     * 房间列表集合
     */
    public List<HousePo> searchHouseList(SearchHouseListRequest request) {
        HouseCriteria criteria = new HouseCriteria();
        BeanUtils.copyProperties(request, criteria);
        return houseDao.searchHouseByEstateId(criteria);
    }

    /**
     * 批量添加房间
     */
    public Boolean batchGenerateHouse(BatchGenerateHouseRequest request) {
        //参数检查
        if (request == null || request.getModel().getBuildingID() == null || request.getModel().getBuildingID() == 0) {
            throw new RuntimeException(ResultCode.HouseParameterError.getCode().toString());
        }
        GenerateHousePo dto = request.getModel();
        //获取栋座
        BuildingPo building = buildingDao.getById(dto.getBuildingID());
        if (building == null) {
            throw new RuntimeException(ResultCode.BuildingNotFound.getCode().toString());
        }
        //获取楼盘
        EstatePo estate = estateDao.getById(building.getEstateID());
        if (estate == null) {
            throw new RuntimeException(ResultCode.EstateNotFound.getCode().toString());
        }
        dto.setEstateID(estate.getEstateID());
        //获取栋座类型对象
        EnumItemCriteria enumItemCriteria = new EnumItemCriteria();
        enumItemCriteria.setEnumName(HDCEnumConstants.BUILDING_TYPE);
        List<EnumItemPo> enumItems = enumItemDao.searchByCriteria(enumItemCriteria);

        //检验房名称在所属栋座范围内是否唯一
        List<String> nos = new ArrayList<>();
        List<Integer> cheWei = enumItems.stream().filter(x -> x.getItemName().equals(StringConstants.CHE_WEI)).map(y -> y.getItemID()).collect(Collectors.toList());
        if (!CollectionUtils.isEmpty(cheWei)
                && cheWei.get(0).equals(building.getBuildingType())) {
            if (request.getModel().getRoomNoFrom() == null || request.getModel().getRoomNoTo() == null) {
                throw new RuntimeException(ResultCode.HouseParameterError.getCode().toString());
            }
            Integer roomNoFrom = Integer.parseInt(dto.getRoomNoFrom());
            Integer roomNoTo = Integer.parseInt(dto.getRoomNoTo());
            if (roomNoFrom == null || roomNoTo == null || roomNoFrom > roomNoTo) {
                throw new RuntimeException(ResultCode.HouseParameterError.getCode().toString());
            } else {
                //新增车位
                if (dto.getNamePrefix() == null) {
                    dto.setNamePrefix("");
                }
                for (Integer i = roomNoFrom; i <= roomNoTo; i++) {
                    nos.add(dto.getNamePrefix() + i.toString());
                }
            }
        } else {
            if (request.getModel().getFloorFrom() == null || request.getModel().getFloorTo() == null
                    || request.getModel().getFloorFrom() < 0 || request.getModel().getFloorFrom() > request.getModel().getFloorTo()) {
                throw new RuntimeException(ResultCode.HouseParameterError.getCode().toString());
            }
            //房号规则是否支持批量新增验证
            EnumItemCriteria roomNoRuleCriteria = new EnumItemCriteria();
            roomNoRuleCriteria.setEnumName(HDCEnumConstants.ROOMNO_RULE);
            List<EnumItemPo> roomNoRuleListEnumItem = enumItemDao.searchByCriteria(roomNoRuleCriteria);
            List<EnumItemPo> roomNoRuleItems = roomNoRuleListEnumItem.stream().filter(i -> i.getItemID().equals(building.getRoomNoRule())).collect(Collectors.toList());
            if (CollectionUtils.isEmpty(roomNoRuleItems)) {
                throw new RuntimeException(ResultCode.HouseRuleError.getCode().toString());
            }
            EnumItemPo roomNoRuleItem = roomNoRuleItems.get(0);
            //26个英文字母
            List<String> arr = Arrays.asList("A", "B", "C", "D", "E", "F", "G", "H", "I", "J", "K", "L", "M", "N", "O", "P", "Q", "R", "S", "T", "U", "V", "W", "X", "Y", "Z");
            if (roomNoRuleItem == null ||
                    (!roomNoRuleItem.getItemName().trim().equals("楼层（2位）+房间号(2位数字)")
                            && !roomNoRuleItem.getItemName().trim().equals("楼层（2位）+房间号(1位字母)"))) {
                throw new RuntimeException(ResultCode.HouseRuleNoAdd.getCode().toString());
            }
            //检验是否超过栋座下最大房间数量
            Integer maxHouseCount = 5000;
            Integer newHouseCount = dto.getFloorTo() - dto.getFloorFrom() + 1;
            if ((building.getRoomNumber() + newHouseCount) > maxHouseCount) {
                Throwable throwable = new Throwable(String.format("批量新增后栋座【%s】下的房间超过最大房间数量【%s】，不能批量新增！", building.getBuildingName(), maxHouseCount));
                throw new RuntimeException(throwable);
            }
            if (StringUtils.isEmpty(dto.getRoomNoTo())) {
                for (Integer i = dto.getFloorFrom(); i <= dto.getFloorTo(); i++) {
                    if (roomNoRuleItem.getItemName().trim().equals("楼层（2位）+房间号(2位数字)")) //楼层（2位）+房间号(2位数字)
                    {
                        nos.add(StringUtils.leftPad(i.toString(), 2, '0') + StringUtils.leftPad(dto.getRoomNoFrom(), 2, '0'));
                    } else if (roomNoRuleItem.getItemName().trim().equals("楼层（2位）+房间号(1位字母)"))//楼层（2位）+房间号(1位字母)
                    {
                        nos.add(StringUtils.leftPad(i.toString(), 2, '0') + dto.getRoomNoFrom());
                    }
                }
            } else if (roomNoRuleItem.getItemName().trim().equals("楼层（2位）+房间号(2位数字)"))//楼层（2位）+房间号(2位数字)
            {
                if (!DataValidationUtils.checkInteger(dto.getRoomNoFrom()) || !DataValidationUtils.checkInteger(dto.getRoomNoTo())) {
                    throw new RuntimeException(ResultCode.HouseRuleMustInt.getCode().toString());
                }
                for (Integer i = dto.getFloorFrom(); i <= dto.getFloorTo(); i++) {
                    for (Integer j = Integer.parseInt(dto.getRoomNoFrom()); j <= Integer.parseInt(dto.getRoomNoTo()); j++) {
                        String houseNo = StringUtils.leftPad(i.toString(), 2, '0') + StringUtils.leftPad(j.toString(), 2, '0');
                        nos.add(houseNo);
                    }
                }
            } else if (roomNoRuleItem.getItemName().trim().equals("楼层（2位）+房间号(1位字母)"))//楼层（2位）+房间号(1位字母)
            {
                if (!arr.contains(dto.getRoomNoFrom().toUpperCase(Locale.ROOT)) || !arr.contains(dto.getRoomNoTo().toUpperCase(Locale.ROOT))) {
                    throw new RuntimeException(ResultCode.HouseRoomNoNotLetter.getCode().toString());
                }
                if (arr.indexOf(dto.getRoomNoFrom().toUpperCase(Locale.ROOT)) > arr.indexOf(dto.getRoomNoTo().toUpperCase(Locale.ROOT))) {
                    throw new RuntimeException(ResultCode.HouseRoomNoNotOrder.getCode().toString());
                }
                for (Integer i = dto.getFloorFrom(); i <= dto.getFloorTo(); i++) {
                    for (Integer j = arr.indexOf(dto.getRoomNoFrom().toUpperCase(Locale.ROOT)); j <= arr.indexOf(dto.getRoomNoTo().toUpperCase(Locale.ROOT)); j++) {
                        nos.add(StringUtils.leftPad(i.toString(), 2, '0') + arr.get(j));
                    }
                }
            }
        }

        //TODO: 2019.04.30 广州上线hdc需求. 批量新增时,如果有重复不阻止,直接跳过该房间.  (该处注释做短暂存留,可以直接删除
        ////房号唯一性验证
        //PO.UniqueHouseNoCriteria uniqueHouse = new PO.UniqueHouseNoCriteria
        //{
        //    BuildingID = building.BuildingID,
        //    IncludedRoomNos = nos,
        //    ExcludedHouseIds = null
        //};
        //int isExists = dao.IsUniqueHouseNo(uniqueHouse);
        //if (isExists > 0)
        //{
        //    return ApiResult.Fail<bool>(ErrorCode.HouseUniqueHouseNoMsg, ErrorCode.HouseUniqueHouseNo);
        //}

        if (serviceAppConfig.cityShortEname.equals("cd")) {
            //根据栋座id 查询回收站所有房间xupptodo
            Boolean recyclees = recycleBinDao.isHouseExitsRecycle(dto.getBuildingID(), nos);
            if (recyclees) {
                throw new RuntimeException(ResultCode.HouseInRecycle.getCode().toString());
            }
        }

        //设置户型信息
        if (dto.getHouseTypeImgID() != null && dto.getHouseTypeImgID() > 0) {
            List<HouseTypeImgPo> houseTypeImages = estateDao.getHouseTypeImgByEstateId(dto.getEstateID());
            List<HouseTypeImgPo> houseTypeImage = houseTypeImages.stream().filter(x -> x.getHouseTypeImgID().equals(dto.getHouseTypeImgID())).collect(Collectors.toList());
            if (CollectionUtils.isEmpty(houseTypeImage)) {
                throw new RuntimeException(ResultCode.HouseTypeImgNotFound.getCode().toString());
            }
            dto.setRoomNumber(houseTypeImage.get(0).getRoomNumber());
            dto.setHallNumber(houseTypeImage.get(0).getHallNumber());
            dto.setKitchenNumber(houseTypeImage.get(0).getKitchenNumber());
            dto.setGardenNumber(houseTypeImage.get(0).getGardenNumber());
            dto.setToiletNumber(houseTypeImage.get(0).getToiletNumber());
            dto.setBalconyNumber(houseTypeImage.get(0).getBalconyNumber());
        }

        //批量insert
        try {

            //补全缺失楼层
            List<String> floorExists = new ArrayList<>();
            for (Integer f = request.getModel().getFloorFrom(); f <= request.getModel().getFloorTo(); f++) {
                //排除跳过的楼层
                if (request.getModel().excludeFloorNumber == null || f.toString().indexOf(request.getModel().excludeFloorNumber.toString()) < 0) {
                    floorExists.add(f.toString());
                }
            }
            AddNotExistsBuildingFloor(building, floorExists);

            List<Integer> result = houseDao.batchGenerateHouse(dto);
        } catch (Exception ex) {
            Throwable throwable = new Throwable(ex.getMessage());
            throw new RuntimeException(throwable);

        }
        List<String> logList = new ArrayList<>();
        nos.forEach(x -> {
            String logDetail = String.format("增%s-%s-%s批量新房间：%s<br/>",
                    estate.getEstateCode(), estate.getEstateName(), building.getBuildingName(), x);
            logList.add(logDetail);
        });
        operationLogService.batchInsert(FunctionModuleEnum.EstateFrame, OperationItemEnum.Room, OpertionTypeEnum.Add, logList);
        return true;
    }

    /**
     * 编辑房间
     */
    public Boolean editHouse(EditHouseRequest request) {
        if (request.getModel() == null || request.getModel().getHouseID() == null || request.getModel().getHouseID() <= 0) {
            throw new RuntimeException(ResultCode.HouseParameterError.getCode().toString());
        }
        HousePo dto = request.getModel();
        //获取栋座类型对象（住宅）
        EnumItemCriteria enumItemCriteria = new EnumItemCriteria();
        enumItemCriteria.setEnumName(HDCEnumConstants.BUILDING_TYPE);
        List<EnumItemPo> listEnumItem = enumItemDao.searchByCriteria(enumItemCriteria);

        //获取房间
        HousePo house = houseDao.getById(dto.getHouseID());
        if (house == null) {
            throw new RuntimeException(ResultCode.HouseNotFound.getCode().toString());
        }

        //获取栋座
        BuildingPo building = buildingDao.getById(house.getBuildingID());
        if (building == null) {
            throw new RuntimeException(ResultCode.BuildingNotFound.getCode().toString());
        }


        //去掉楼层验证
//        List<EnumItemPo> filterCheWeiEnum = listEnumItem.stream().filter(x -> x.getItemName().equals(StringConstants.CHE_WEI)).collect(Collectors.toList())
//                .stream().filter(y -> y.getItemID().equals(building.getBuildingType())).collect(Collectors.toList());
//        if (CollectionUtils.isEmpty(filterCheWeiEnum)) {
//            if (buildingFloorDao.getByBuildingIdCount(building.getBuildingID()) == 0) {
//                throw new RuntimeException(ResultCode.BuildingFloorNotExists.getCode().toString());
//            }
//            if (request.getModel().getFloor() != null) {
//                List<BuildingFloorPo> buildingFloorPos = buildingFloorDao.getByBuildingId(building.getBuildingID());
//                BuildingFloorPo buildingFloorPo = buildingFloorPos.stream().filter(t -> Objects.equals(t.getFloorName(), request.getModel().getFloor().toString())).findFirst().orElse(null);
//                if (buildingFloorPo == null) {
//                    throw new RuntimeException(ResultCode.HouseFloorNotFound.getCode().toString());
//                }
//            }
//        }
        //获取楼盘
        EstatePo estate = estateDao.getById(building.getEstateID());
        if (estate == null) {
            throw new RuntimeException(ResultCode.EstateNotFound.getCode().toString());
        }

        dto.setEstateID(estate.getEstateID());
        dto.setBuildingID(building.getBuildingID());
        //房号规则验证
        List<EnumItemPo> filterEnum = listEnumItem.stream().filter(x -> x.getItemName().equals(StringConstants.ZHU_ZHAI)).collect(Collectors.toList())
                .stream().filter(y -> y.getItemID().equals(building.getBuildingType())).collect(Collectors.toList());

        if (!CollectionUtils.isEmpty(filterEnum)) {
            //获取房号规则系统参数
            EnumItemCriteria roomNoRuleCriteria = new EnumItemCriteria();
            roomNoRuleCriteria.setEnumName(HDCEnumConstants.ROOMNO_RULE);
            List<EnumItemPo> roomNoRuleListEnumItem = enumItemDao.searchByCriteria(roomNoRuleCriteria);
            Integer roomNoRule = building.getRoomNoRule();
            if (dto.getFloor() != null) {
                BuildingFloorPo buildingFloorPo = buildingFloorDao.getBuildingFloorByFloorName(building.getBuildingID(), dto.getFloor().toString());
                if (buildingFloorPo != null && buildingFloorPo.getRoomNoRule() != null && buildingFloorPo.getRoomNoRule() > 0) {
                    roomNoRule = buildingFloorPo.getRoomNoRule();
                }
            }
            Integer finalRoomNoRule = roomNoRule;
            List<EnumItemPo> roomNoRuleItems = roomNoRuleListEnumItem.stream().filter(x -> x.getItemID().equals(finalRoomNoRule)).collect(Collectors.toList());
            EnumItemPo roomNoRuleItem = null;
            if (CollectionUtils.isEmpty(roomNoRuleItems)) {
                throw new RuntimeException(ResultCode.BuildingRoomNoRuleNotExists.getCode().toString());
            }
            roomNoRuleItem = roomNoRuleItems.get(0);
            if ((dto.getIsSpecialRoomNo() == null || dto.getIsSpecialRoomNo() == false)
                    && !StringUtils.isEmpty(roomNoRuleItem.getItemValue())
                    && !DataValidationUtils.isMatch(dto.getRoomNo(), roomNoRuleItem.getItemValue())) {
                throw new RuntimeException(ResultCode.HouseNoError.getCode().toString());
            }
        }
        //验证房间号是否唯一
        UniqueHouseNoCriteria uniqueHouse = new UniqueHouseNoCriteria();
        uniqueHouse.setBuildingID(building.getBuildingID());
        uniqueHouse.setIncludedRoomNos(new ArrayList<>());
        uniqueHouse.getIncludedRoomNos().add(dto.getRoomNo());
        uniqueHouse.setUnitName(dto.getUnitName());
        uniqueHouse.setExcludedHouseIds(new ArrayList<>());
        uniqueHouse.getExcludedHouseIds().add(dto.getHouseID());

        Integer isExists = houseDao.isUniqueHouseNo(uniqueHouse);
        if (isExists > 0) {
            throw new RuntimeException(ResultCode.HouseUniqueHouseNo.getCode().toString());
        }
        if (!StringUtils.isEmpty(dto.getHouseRightName())) {
            //验证房间产证名是否唯一
            UniqueHouseNoCriteria uniqueHouseRightName = new UniqueHouseNoCriteria();
            uniqueHouseRightName.setBuildingID(building.getBuildingID());
            uniqueHouseRightName.setIncludedHouseRightNames(new ArrayList<>());
            uniqueHouseRightName.getIncludedHouseRightNames().add(dto.getHouseRightName());
            uniqueHouseRightName.setUnitName(dto.getUnitName());
            uniqueHouseRightName.setExcludedHouseIds(new ArrayList<>());
            uniqueHouseRightName.getExcludedHouseIds().add(dto.getHouseID());

            Integer isExistsHouseRightName = houseDao.isUniqueHouseNo(uniqueHouseRightName);
            if (isExistsHouseRightName > 0) {
                throw new RuntimeException(ResultCode.HouseUniqueHouseRightName.getCode().toString());
            }
        }

        //该栋座已被禁止修改
        if (building.getDenyAdd() != null && building.getDenyDelete() != null &&
                ((building.getDenyAdd() != null && building.getDenyAdd()) || (building.getDenyDelete() != null && building.getDenyDelete())) && !house.getRoomNo().equals(dto.getRoomNo())) {
            throw new RuntimeException(ResultCode.BuildingNotUpdate.getCode().toString());
        }

        StringBuilder logDetail = new StringBuilder(200);

        String compareMsg = housePoCompareUtils.compare(house, dto);
        logDetail.append(compareMsg + "<br/>");

        // 2、【楼盘编号】栋座单元房间号锁定\解锁
        // 例：BJ01010联合大厦01栋01单元房间0101锁定\解锁
        if (dto.getIsLock() != null) {
            if (dto.getIsLock() && !house.getIsLock()) {
                logDetail.append(String.format("房间%s:锁定。", house.getRoomNo()));
            } else if (!dto.getIsLock() && house.getIsLock()) {
                logDetail.append(String.format("房间%s:解锁。", house.getRoomNo()));
            }
        }
        Integer result = houseDao.updateById(dto);

        // 记录操作日志
        if (result > 0) {
            operationLogService.insert(FunctionModuleEnum.EstateFrame, OperationItemEnum.Room, OpertionTypeEnum.Change, String.format("%s-%s-%s房间 %s编辑房间信息:<br/>%s", estate.getEstateCode(), estate.getEstateName(), building.getBuildingName(), house.getRoomNo(), logDetail));
        }
        ccaiUpdateDao.addHouseChange(dto, house, estate, building);
        return result > 0;
    }

    /**
     * 添加房间
     */
    public Boolean addHouse(AddHouseRequest request) {

        if (request.getModel() == null || request.getModel().getBuildingID() == null || request.getModel().getBuildingID() == 0) {
            throw new RuntimeException(ResultCode.HouseParameterError.getCode().toString());
        }
        HousePo dto = request.getModel();

        //获取栋座类型对象（住宅）
        EnumItemCriteria enumItemCriteria = new EnumItemCriteria();
        enumItemCriteria.setEnumName(HDCEnumConstants.BUILDING_TYPE);
        List<EnumItemPo> listEnumItem = enumItemDao.searchByCriteria(enumItemCriteria);    //获取栋座
        //获取栋座
        BuildingPo building = buildingDao.getById(dto.getBuildingID());
        if (building == null) {
            throw new RuntimeException(ResultCode.BuildingNotFound.getCode().toString());
        }

        if (building.getDenyAdd() != null && building.getDenyAdd()) {
            throw new RuntimeException(ResultCode.HouseFloorDenyAdd.getCode().toString());
        }

        //去掉 楼层验证
//        List<EnumItemPo> filterCheWeiEnum = listEnumItem.stream().filter(x -> x.getItemName().equals(StringConstants.CHE_WEI)).collect(Collectors.toList())
//                .stream().filter(y -> y.getItemID().equals(building.getBuildingType())).collect(Collectors.toList());
//        if (CollectionUtils.isEmpty(filterCheWeiEnum)) {
//            if (buildingFloorDao.getByBuildingIdCount(building.getBuildingID()) == 0) {
//                throw new RuntimeException(ResultCode.BuildingFloorNotExists.getCode().toString());
//            }
//            if (request.getModel().getFloor() != null) {
//                List<BuildingFloorPo> buildingFloorPos = buildingFloorDao.getByBuildingId(building.getBuildingID());
//                BuildingFloorPo buildingFloorPo = buildingFloorPos.stream().filter(t -> Objects.equals(t.getFloorName(), request.getModel().getFloor().toString())).findFirst().orElse(null);
//                if (buildingFloorPo == null) {
//                    throw new RuntimeException(ResultCode.HouseFloorNotFound.getCode().toString());
//                }
//            }
//        }
        //获取楼盘
        EstatePo estate = estateDao.getById(building.getEstateID());
        if (estate == null) {
            throw new RuntimeException(ResultCode.EstateNotFound.getCode().toString());
        }
        dto.setEstateID(estate.getEstateID());
        dto.setBuildingID(building.getBuildingID());

        //根据栋座id和房间号 查询回收站是否存在 xupptodo
        List<String> rooms = new ArrayList<>();
        rooms.add(dto.getRoomNo());
        Boolean recyclees = recycleBinDao.isHouseExitsRecycle(dto.getBuildingID(), rooms);
        if (recyclees) {
            throw new RuntimeException(ResultCode.HouseInRecycle.getCode().toString());
        }

        //房号规则验证
        List<EnumItemPo> filterEnum = listEnumItem.stream().filter(x -> x.getItemName().equals(StringConstants.ZHU_ZHAI)).collect(Collectors.toList())
                .stream().filter(y -> y.getItemID().equals(building.getBuildingType())).collect(Collectors.toList());


        if (!CollectionUtils.isEmpty(filterEnum)) {
            Integer roomNoRule = building.getRoomNoRule();
            if (dto.getFloor() != null) {
                BuildingFloorPo buildingFloorPo = buildingFloorDao.getBuildingFloorByFloorName(building.getBuildingID(), dto.getFloor().toString());
                if (buildingFloorPo != null && buildingFloorPo.getRoomNoRule() != null && buildingFloorPo.getRoomNoRule() > 0) {
                    roomNoRule = buildingFloorPo.getRoomNoRule();
                }
            }

            //获取房号规则系统参数
            EnumItemCriteria roomNoRuleCriteria = new EnumItemCriteria();
            roomNoRuleCriteria.setEnumName(HDCEnumConstants.ROOMNO_RULE);
            List<EnumItemPo> roomNoRuleListEnumItem = enumItemDao.searchByCriteria(roomNoRuleCriteria);
            Integer finalRoomNoRule = roomNoRule;
            List<EnumItemPo> roomNoRuleItems = roomNoRuleListEnumItem.stream().filter(x -> x.getItemID()
                    .equals(finalRoomNoRule)).collect(Collectors.toList());

            EnumItemPo roomNoRuleItem = null;
            if (CollectionUtils.isEmpty(roomNoRuleItems)) {
                throw new RuntimeException(ResultCode.BuildingRoomNoRuleNotExists.getCode().toString());
            }
            roomNoRuleItem = roomNoRuleItems.get(0);
            if ((dto.getIsSpecialRoomNo() == null || dto.getIsSpecialRoomNo() == false)
                    && !StringUtils.isEmpty(roomNoRuleItem.getItemValue())
                    && !DataValidationUtils.isMatch(dto.getRoomNo(), roomNoRuleItem.getItemValue())) {
                throw new RuntimeException(ResultCode.HouseNoError.getCode().toString());
            }
        }

        UniqueHouseNoCriteria uniqueHouse = new UniqueHouseNoCriteria();
        uniqueHouse.setBuildingID(building.getBuildingID());
        uniqueHouse.setIncludedRoomNos(new ArrayList<>());
        uniqueHouse.getIncludedRoomNos().add(dto.getRoomNo());
        uniqueHouse.setUnitName(dto.getUnitName());

        Integer isExists = houseDao.isUniqueHouseNo(uniqueHouse);
        if (isExists > 0) {
            throw new RuntimeException(ResultCode.HouseUniqueHouseNo.getCode().toString());
        }
        if (!StringUtils.isEmpty(dto.getHouseRightName())) {
            //验证房间产证名是否唯一
            UniqueHouseNoCriteria uniqueHouseRightName = new UniqueHouseNoCriteria();
            uniqueHouseRightName.setBuildingID(building.getBuildingID());
            uniqueHouseRightName.setIncludedHouseRightNames(new ArrayList<>());
            String[] houseRightNameArray = dto.getHouseRightName().split(",");
            uniqueHouseRightName.setIncludedHouseRightNames(Arrays.asList(houseRightNameArray));
            uniqueHouseRightName.setUnitName(dto.getUnitName());

            Integer isExistsHouseRightName = houseDao.isUniqueHouseNo(uniqueHouseRightName);
            if (isExistsHouseRightName > 0) {
                throw new RuntimeException(ResultCode.HouseUniqueHouseRightName.getCode().toString());
            }
        }

        if (dto.getHouseTypeImgID() != null && dto.getHouseTypeImgID() > 0) {
            List<HouseTypeImgPo> houseTypeImages = estateDao.getHouseTypeImgByEstateId(dto.getEstateID());
            List<HouseTypeImgPo> houseTypeImage = houseTypeImages.stream().filter(x -> x.getHouseTypeImgID().equals(dto.getHouseTypeImgID())).collect(Collectors.toList());
            if (CollectionUtils.isEmpty(houseTypeImage)) {
                throw new RuntimeException(ResultCode.HouseTypeImgNotFound.getCode().toString());
            }
            dto.setRoomNumber(houseTypeImage.get(0).getRoomNumber());
            dto.setHallNumber(houseTypeImage.get(0).getHallNumber());
            dto.setKitchenNumber(houseTypeImage.get(0).getKitchenNumber());
            dto.setGardenNumber(houseTypeImage.get(0).getGardenNumber());
            dto.setToiletNumber(houseTypeImage.get(0).getToiletNumber());
            dto.setBalconyNumber(houseTypeImage.get(0).getBalconyNumber());
        }

        //补全缺失楼层
        List<String> floorExists = new ArrayList<>();
        floorExists.add(request.getModel().getFloor().toString());
        AddNotExistsBuildingFloor(building, floorExists);

        HousePo result = houseDao.insert(dto);
        //写日志
        String logDetail = String.format("%s-%s-%s新增房间：%s", estate.getEstateCode(), estate.getEstateName(), building.getBuildingName(), dto.getRoomNo());
        if (result.getHouseID() > 0) {
            operationLogService.insert(FunctionModuleEnum.EstateFrame, OperationItemEnum.Room, OpertionTypeEnum.Add, logDetail);
        }
        return result.getHouseID() > 0;
    }

    /**
     * 根据房间id 获取房间信息
     */
    public HousePo getHouseById(GetHouseByIdRequest request) {

        if (request.getHouseId() == null || request.getHouseId() == 0) {
            throw new RuntimeException(ResultCode.HouseParameterError.getCode().toString());
        }
        HousePo house = houseDao.getById(request.getHouseId());

        if (house == null) {
            throw new RuntimeException(ResultCode.HouseNotFound.getCode().toString());
        }
        EstatePo estate = estateDao.getById(house.getEstateID());

        if (estate == null) {
            throw new RuntimeException(ResultCode.EstateNotFound.getCode().toString());
        }
        if (estate.getRoomNoRule() != null && estate.getRoomNoRule() > 0) {
            EnumItemCriteria roomNoRuleCriteria = new EnumItemCriteria();
            roomNoRuleCriteria.setEnumName(HDCEnumConstants.ROOMNO_RULE);
            List<EnumItemPo> roomNoRuleListEnumItem = enumItemDao.searchByCriteria(roomNoRuleCriteria);
            List<EnumItemPo> roomNoRuleItem = roomNoRuleListEnumItem.stream().filter(x -> x.getItemID().equals(estate.getRoomNoRule())).collect(Collectors.toList());
            if (!CollectionUtils.isEmpty(roomNoRuleItem)) {
                house.setHouseRoomNoRule(roomNoRuleItem.get(0).getItemValue());
            }

        }
        BuildingPo building = buildingDao.getById(house.getBuildingID());
        if (building == null) {
            throw new RuntimeException(ResultCode.BuildingNotFound.getCode().toString());
        }
        house.setBuildingType(building.getBuildingType());
        house.setBuildingTypeName(building.getBuildingTypeName());
        house.setStartFloor(building.getStartFloor());
        if ((building.getDenyAdd() != null && building.getDenyAdd())
                || (building.getDenyDelete() != null && building.getDenyDelete())
                || (building.getDenyUpdate() != null && building.getDenyUpdate())) {
            house.setIsNotUpdateRoomNo(true);
        }
        return house;
    }

    /**
     * 删除房间
     */
    public Boolean deleteHouse(DeleteHouseRequest request) {

        if (CollectionUtils.isEmpty(request.getIds())) {
            throw new RuntimeException(ResultCode.HouseParameterError.getCode().toString());
        }
        HouseCriteria houseCriteria = new HouseCriteria();
        houseCriteria.setIncludedHouseId(request.getIds());
        List<HousePo> houses = houseDao.searchHouseByEstateId(houseCriteria);
        if (CollectionUtils.isEmpty(houses)) {
            throw new RuntimeException(ResultCode.EstateNotFound.getCode().toString());
        }
        EstatePo estate = estateDao.getById(houses.get(0).getEstateID());

        if (estate == null) {
            throw new RuntimeException(ResultCode.EstateNotFound.getCode().toString());
        }
        BuildingPo building = buildingDao.getById(houses.get(0).getBuildingID());
        if (building == null) {
            throw new RuntimeException(ResultCode.BuildingNotFound.getCode().toString());
        }

        if (building.getDenyDelete() != null && building.getDenyDelete()) {
            throw new RuntimeException(ResultCode.HouseFloorDenyDelete.getCode().toString());
        }

        if (estate.getMarketLevel() != null && Objects.equals(estate.getMarketLevel(), MarketLevelEnum.XinFang.getValue())) {
            List<String> houseCodes = houseDao.isContractProperty(request.getIds(), null);
            if (!CollectionUtils.isEmpty(houseCodes)) {
                Throwable throwable = new Throwable(String.format("该房间CCES已为非不可售，不能删除！房间Code：%s", StringUtils.join(houseCodes.toArray(), ",")));
                throw new RuntimeException(throwable);
            }
        }
        List<String> logList = new ArrayList<>();
        houses.forEach(x -> {
            // 删除【楼盘编号】楼盘栋座单元房间号名称   例;删除 BJ0101联合大厦01栋01单元房间0101
            String logDetail = String.format("%s-%s-%s删除房间：%s<br/>",
                    estate.getEstateCode(), estate.getEstateName(), building.getBuildingName(), x.getRoomNo());
            logList.add(logDetail);
        });
        Integer result = houseDao.deleteHouse(request.getIds());
        operationLogService.batchInsert(FunctionModuleEnum.EstateFrame, OperationItemEnum.Room, OpertionTypeEnum.Delete, logList);
        return result > -1;
    }

    /**
     * 批量转移房间
     */
    public Boolean batchTransferHouse(BatchTransferHouseRequest request) {

        if (CollectionUtils.isEmpty(request.getHouseIds()) || request.getOriginBuildingId() == null || request.getTargetBuildingId() == null
                || request.getOriginBuildingId() == 0 || request.getTargetBuildingId() == 0) {
            throw new RuntimeException(ResultCode.HouseParameterError.getCode().toString());
        }
        //获取源栋座对象
        BuildingPo originBuilding = buildingDao.getById(request.getOriginBuildingId());
        if (originBuilding == null) {
            throw new RuntimeException(ResultCode.BuildingNotFound.getCode().toString());
        }

        //获取目标栋座对象
        BuildingPo targetBuilding = buildingDao.getById(request.getTargetBuildingId());
        if (targetBuilding == null) {
            throw new RuntimeException(ResultCode.BuildingNotFound.getCode().toString());
        }
        EstatePo originEstate = estateDao.getById(originBuilding.getEstateID());
        if (originEstate == null) {
            throw new RuntimeException(ResultCode.EstateNotFound.getCode().toString());
        }
        EstatePo targetEstate = estateDao.getById(targetBuilding.getEstateID());
        if (targetEstate == null) {
            throw new RuntimeException(ResultCode.EstateNotFound.getCode().toString());
        }
        if (originBuilding.getBuildingType() == null || !originBuilding.getBuildingType().equals(targetBuilding.getBuildingType())) {
            throw new RuntimeException(ResultCode.BuildingAndTargetNotType.getCode().toString());
        }
        BatchTransferHouseCriteria batchTransferHouseCriteria = new BatchTransferHouseCriteria();

        batchTransferHouseCriteria.setHouseIds(request.getHouseIds());
        batchTransferHouseCriteria.setOriginBuildingId(request.getOriginBuildingId());
        batchTransferHouseCriteria.setTargetBuildingId(request.getTargetBuildingId());
        batchTransferHouseCriteria.setTargetEstateId(targetBuilding.getEstateID());
        batchTransferHouseCriteria.setRoomNumber(request.getHouseIds().size());
        batchTransferHouseCriteria.setOriginEstateId(originEstate.getEstateID());
        HouseCriteria houseCriteria = new HouseCriteria();
        houseCriteria.setIncludedHouseId(request.getHouseIds());
        List<HousePo> houses = houseDao.searchHouseByEstateId(houseCriteria);
        try {
            Integer result = houseDao.batchTransferHouse(batchTransferHouseCriteria);
        } catch (Exception ex) {
            Throwable throwable = new Throwable(ex.getMessage());
            throw new RuntimeException(throwable);
        }

        List<String> logList = new ArrayList<>();
        houses.forEach(x -> {
            String logDetail = String.format("转移%s-%s-%s房间%s到%s-%s-%s",
                    originEstate.getEstateCode(), originEstate.getEstateName(), originBuilding.getBuildingName(),
                    x.getRoomNo(), targetEstate.getEstateCode(), targetEstate.getEstateName(), targetBuilding.getBuildingName());
            logList.add(logDetail);

        });
        operationLogService.batchInsert(FunctionModuleEnum.EstateFrame, OperationItemEnum.Room, OpertionTypeEnum.Change, logList);
        ccaiUpdateDao.addHouseBatchTransfer(houses, targetEstate, originEstate, targetBuilding, originBuilding);
        return true;
    }

    /**
     * 合并房间
     */
    public Boolean mergeHouse(MergeHouseRequest request) {

        if (request.getOriginBuildingId() == null || request.getOriginHouseId() == null || request.getTargetHouseId() == null
                || request.getOriginBuildingId() == 0 || request.getOriginHouseId() == 0
                || request.getTargetHouseId() == 0) {
            throw new RuntimeException(ResultCode.HouseParameterError.getCode().toString());
        }

        //获取源栋座对象
        BuildingPo originBuilding = buildingDao.getById(request.getOriginBuildingId());
        if (originBuilding == null) {
            throw new RuntimeException(ResultCode.BuildingNotFound.getCode().toString());
        }

        //获取源房对象
        HousePo originHouse = houseDao.getById(request.getOriginHouseId());
        if (originHouse == null) {
            throw new RuntimeException(ResultCode.HouseNotFound.getCode().toString());
        }
        //获取目标房对象
        HousePo targetHouse = houseDao.getById(request.getTargetHouseId());
        if (targetHouse == null) {
            throw new RuntimeException(ResultCode.HouseNotFound.getCode().toString());
        }
        EstatePo estate = estateDao.getById(originBuilding.getEstateID());
        if (estate == null) {
            throw new RuntimeException(ResultCode.EstateNotFound.getCode().toString());
        }


        PropertyHouseMergeRpcCmd propertyHouseMergeRpcCmd = new PropertyHouseMergeRpcCmd();
        //合并内容 0 跟进 1 联系人 2 实勘 3 委托 4 钥匙 5 成交记录
        List<Integer> houseMergeContents = new ArrayList<Integer>();
        if (request.isMergeFollow) {
            houseMergeContents.add(0);
        }
        if (request.isMergeContact) {
            houseMergeContents.add(1);
        }
        if (request.isMergeSurvey) {
            houseMergeContents.add(2);
        }
        if (request.isMergeEntrust) {
            houseMergeContents.add(3);
        }
        if (request.isMergeKey) {
            houseMergeContents.add(4);
        }
        if (request.isMergeDeal) {
            houseMergeContents.add(5);
        }
        propertyHouseMergeRpcCmd.setMergeContents(houseMergeContents);
        propertyHouseMergeRpcCmd.setFromHouseKeyId(originHouse.getAplusID());
        propertyHouseMergeRpcCmd.setToHouseKeyId(targetHouse.getAplusID());
//            propertyHouseMergeRpcCmd.setChiefKeyid(request.getPropertyChiefKeyId());
//            propertyHouseMergeRpcCmd.setChiefDeptKeyid(request.getPropertyChiefDeptKeyId());
        PropertyDataResult baseResponse = null;
        try {
            baseResponse = propertyCommandService.mergeHouse(propertyHouseMergeRpcCmd);
        } catch (Exception ex) {
            Throwable throwable = new Throwable(String.format(ResultCode.HouseMerageError.getMessage(), ex.getMessage()));
            throw new RuntimeException(ResultCode.HouseMerageError.getCode().toString(), throwable);
        }
        if (baseResponse.getFlag() == false) {
            Throwable throwable = new Throwable(String.format(ResultCode.HouseMerageError.getMessage(), baseResponse.getErrorMessage()));
            throw new RuntimeException(ResultCode.HouseMerageError.getCode().toString(), throwable);
        }
        Integer result = houseDao.mergeHouse(request.getOriginHouseId(), originBuilding.getBuildingID(), originBuilding.getEstateID());
        List<Long> houseIds = new ArrayList<>();
        houseIds.add(request.getOriginHouseId());
        //取消户型图关联
        houseDao.deleteAPlusHouseTypeImgByHouseIds(houseIds);
        result = baseResponse.getFlag() ? 1 : -2;
        if (result > -1) {
            String logDetail = String.format("%s-%s-%s合并房间：%s→%s",
                    estate.getEstateCode(), estate.getEstateName(), originBuilding.getBuildingName(), originHouse.getRoomNo(), targetHouse.getRoomNo());
            operationLogService.insert(FunctionModuleEnum.EstateFrame, OperationItemEnum.Room, OpertionTypeEnum.Change, logDetail);
        }
        return result > -1;
    }

    /**
     * 获取房间号，对应A+关联号
     */
    public List<ORMHouseIDPo> getAPlusHouseMapping(GetAPlusHouseMappingRequest request) {

        if (CollectionUtils.isEmpty(request.getHouseId())) {
            throw new RuntimeException(ResultCode.HouseParameterError.getCode().toString());
        }
        List<ORMHouseIDPo> list = houseDao.getORMHouseIDByKeyIds(request.getHouseId());
        if (CollectionUtils.isEmpty(list)) {
            throw new RuntimeException(ResultCode.HouseParameterError.getCode().toString());
        }
        return list;
    }
//    /**
//     * 获取房间对应房源归属人信息
//     */
//    public List<HousePropertyChiefPo> housePropertyChief(HousePropertyChiefRequest request) {
//
//        if (CollectionUtils.isEmpty(request.getHouseIds())) {
//            throw new RuntimeException(ResultCode.HouseParameterError.getCode().toString());
//        }
//        List<ORMHouseIDPo> list = houseDao.getORMHouseIDByKeyIds(request.getHouseIds());
//        if (CollectionUtils.isEmpty(list)) {
//            throw new RuntimeException(ResultCode.HouseParameterError.getCode().toString());
//        }
//        List<String> houseKeyIds = list.stream().map(x -> x.getAPlusID()).collect(Collectors.toList());
//
//        AuthorizedUserPo authorizedUserPo= authUserUtils.getCurrentUserInfo();
//          String url = serviceAppConfig.URL_APlusApi + "property-chiefs";
//        StringBuilder sbParameters = new StringBuilder();
//        sbParameters.append("{ 'HouseKeyIds': ");
//        sbParameters.append(JSONUtils.toJSONString(houseKeyIds));
//        sbParameters.append(",");
//        sbParameters.append("'EmployeeNo':");
//        sbParameters.append("'" + authorizedUserPo.getUserNo() + "'");
//        sbParameters.append("}");
//        String parameters = sbParameters.toString();
//        HousePropertyChiefResultPo listHousePropertyChief = restTemplateUtils.postReturnStringEntity(url, parameters, HousePropertyChiefResultPo.class);
//        if (listHousePropertyChief != null && listHousePropertyChief.getFlag() && !CollectionUtils.isEmpty(listHousePropertyChief.getResult())) {
//            return listHousePropertyChief.getResult();
//        } else {
//            throw new RuntimeException(ResultCode.HouseORMNotFound.getCode().toString());
//        }
//    }


    /**
     * 根据房间id集合设置房间锁定/解锁
     */
    public Boolean batchSetLockHouse(BatchSetLockHouseRequest request) {

        if (CollectionUtils.isEmpty(request.getHouseIds())) {
            throw new RuntimeException(ResultCode.HouseParameterError.getCode().toString());
        }
        HouseCriteria criteria = new HouseCriteria();
        criteria.setIncludedHouseId(request.getHouseIds());
        List<HousePo> houses = houseDao.searchHouseByEstateId(criteria);

        if (CollectionUtils.isEmpty(houses)) {
            throw new RuntimeException(ResultCode.HouseParameterError.getCode().toString());
        }
        Integer estateid = houses.get(0).getEstateID();
        Long buildingid = houses.get(0).getBuildingID();

        EstatePo estate = estateDao.getById(estateid);
        if (estate == null) {
            throw new RuntimeException(ResultCode.EstateNotFound.getCode().toString());
        }
        BuildingPo building = buildingDao.getById(buildingid);
        if (building == null) {
            throw new RuntimeException(ResultCode.BuildingNotFound.getCode().toString());
        }
        Integer result = houseDao.batchSetLockHouse(request.getIsLock(), request.getHouseIds());

        String logDetailPart = request.getIsLock() ? "锁定房间" : "解锁房间";

        List<String> logList = new ArrayList<>();
        houses.forEach(x -> {
            String logDetail = String.format("%s-%s-%s房号%s设置为：%s<br/>",
                    estate.getEstateCode(), estate.getEstateName(), building.getBuildingName(), x.getRoomNo(), logDetailPart);
            logList.add(logDetail);
        });
        if (result > -1) {
            operationLogService.batchInsert(FunctionModuleEnum.EstateFrame, OperationItemEnum.Room, OpertionTypeEnum.Change, logList);
        }
        return result > -1;
    }

    /**
     * 根设置户型图关联
     */
    public Boolean setHouseTypeImgLink(SetHouseTypeImgLinkRequest request) {

        if (CollectionUtils.isEmpty(request.getHouseTypeImgs())) {
            throw new RuntimeException(ResultCode.HouseParameterError.getCode().toString());
        }
        SetHouseTypeImgLinkPo houseImg = request.getHouseTypeImgs().get(0);
        HousePo house = houseDao.getById(houseImg.getHouseID());
        if (house == null) {
            throw new RuntimeException(ResultCode.HouseNotFound.getCode().toString());
        }
        EstatePo estate = estateDao.getById(house.getEstateID());
        if (estate == null) {
            throw new RuntimeException(ResultCode.EstateNotFound.getCode().toString());
        }
        List<HouseTypeImgPo> estateHouseTypeImgs = estateDao.getHouseTypeImgByEstateId(estate.getEstateID());
        if (CollectionUtils.isEmpty(estateHouseTypeImgs)) {
            throw new RuntimeException(ResultCode.HouseTypeImgNotFound.getCode().toString());
        }
        boolean vis = false;
        for (HouseTypeImgPo po : estateHouseTypeImgs) {
            if (po.getHouseTypeImgID().equals(houseImg.getHouseTypeImgID())) {
                vis = true;
                break;
            }
        }
        if (vis == false) {
            throw new RuntimeException(ResultCode.HouseTypeImgNotFound.getCode().toString());
        }
        BuildingPo building = buildingDao.getById(house.getBuildingID());
        if (building == null) {
            throw new RuntimeException(ResultCode.BuildingNotFound.getCode().toString());
        }
        String logDetail = String.format("新增%s-%s-%s 栋座下房间户型图关联。",
                estate.getEstateCode(), estate.getEstateName(), building.getBuildingName());
        Integer result = houseDao.setHouseTypeImgLink(request.getHouseTypeImgs().stream().map(x -> x.getHouseID()).distinct().collect(Collectors.toList()),
                houseImg.getHouseTypeImgID(), estate.getMarketLevel());
        if (result > -1) {
            operationLogService.insert(FunctionModuleEnum.EstateFrame, OperationItemEnum.Room, OpertionTypeEnum.Change, logDetail);
        }
        return result > -1;
    }

    /**
     * 取消户型图关联
     */
    public Boolean cancelHouseTypeImgLink(CancelHouseTypeImgLinkRequest request) {

        if (CollectionUtils.isEmpty(request.getHouseIds())) {
            throw new RuntimeException(ResultCode.HouseParameterError.getCode().toString());
        }
        Long houseID = request.getHouseIds().get(0);
        HousePo house = houseDao.getById(houseID);
        if (house == null) {
            throw new RuntimeException(ResultCode.HouseNotFound.getCode().toString());
        }
        EstatePo estate = estateDao.getById(house.getEstateID());
        if (estate == null) {
            throw new RuntimeException(ResultCode.EstateNotFound.getCode().toString());
        }
        BuildingPo building = buildingDao.getById(house.getBuildingID());
        if (building == null) {
            throw new RuntimeException(ResultCode.BuildingNotFound.getCode().toString());
        }
        String logDetail = String.format("取消%s-%s-%s栋座下房间户型图关联。",
                estate.getEstateCode(), estate.getEstateName(), building.getBuildingName());
        Integer result = houseDao.cancelHouseTypeImgLink(request.getHouseIds());
        if (result > -1) {
            operationLogService.insert(FunctionModuleEnum.EstateFrame, OperationItemEnum.Room, OpertionTypeEnum.Change, logDetail);
        }
        return result > -1;
    }


    /**
     * 根据房间id 获取关联户型图信息
     */
    public List<EstateHouseTypeImgPo> getHouseTypeImgById(GetHouseTypeImgByIdRequest request) {

        if (request.getHouseId() == null || request.getHouseId() == 0) {
            throw new RuntimeException(ResultCode.HouseParameterError.getCode().toString());
        }
        List<EstateHouseTypeImgPo> list = houseDao.viewHouseTypeImgLink(request.getHouseId());
        if (CollectionUtils.isEmpty(list)) {
            throw new RuntimeException(ResultCode.HouseTypeImgNotFound.getCode().toString());
        }
        return list;
    }

    /**
     * 批量修改房间信息
     */
    public Boolean batchUpdateHouse(BatchUpdateHouseRequest request) {

        if (CollectionUtils.isEmpty(request.getHouseIds())) {
            throw new RuntimeException(ResultCode.HouseParameterError.getCode().toString());
        }
        HouseCriteria criteria = new HouseCriteria();
        criteria.setIncludedHouseId(request.getHouseIds());
        List<HousePo> houses = houseDao.searchHouseByEstateId(criteria);
        if (CollectionUtils.isEmpty(houses)) {
            throw new RuntimeException(ResultCode.HouseNotFound.getCode().toString());
        }
        Integer estateId = houses.get(0).getEstateID();
        Long buildingId = houses.get(0).getBuildingID();
        EstatePo estate = estateDao.getById(estateId);
        if (estate == null) {
            throw new RuntimeException(ResultCode.EstateNotFound.getCode().toString());
        }
        BuildingPo building = buildingDao.getById(buildingId);
        if (building == null) {
            throw new RuntimeException(ResultCode.BuildingNotFound.getCode().toString());
        }

        //获取栋座类型对象（住宅）
        EnumItemCriteria enumItemCriteria = new EnumItemCriteria();
        enumItemCriteria.setEnumName(HDCEnumConstants.BUILDING_TYPE);
        List<EnumItemPo> listEnumItem = enumItemDao.searchByCriteria(enumItemCriteria);
        //去掉楼层验证
//        List<EnumItemPo> filterCheWeiEnum = listEnumItem.stream().filter(x -> x.getItemName().equals(StringConstants.CHE_WEI)).collect(Collectors.toList())
//                .stream().filter(y -> y.getItemID().equals(building.getBuildingType())).collect(Collectors.toList());
//        if (CollectionUtils.isEmpty(filterCheWeiEnum)) {
//            if (buildingFloorDao.getByBuildingIdCount(building.getBuildingID()) == 0) {
//                throw new RuntimeException(ResultCode.BuildingFloorNotExists.getCode().toString());
//            }
//        }
        List<String> logList = new ArrayList<>();
        houses.forEach(x -> {
            String logDetail = String.format("批量编辑%s-%s-%s 栋座下%s房面积户型信息。",
                    estate.getEstateCode(), estate.getEstateName(), building.getBuildingName(), x.getRoomNo());
            logList.add(logDetail);
        });
        BatchUpdateHousePo bh = new BatchUpdateHousePo();
        bh.setActualArea(request.getActualArea());
        bh.setBuildingArea(request.getBuildingArea());
        bh.setHallNumber(request.getHallNumber());
        bh.setRoomNumber(request.getRoomNumber());
        bh.setToiletNumber(request.getToiletNumber());
        bh.setBalconyNumber(request.getBalconyNumber());
        bh.setDirection(request.getDirection());
        bh.setHouseIds(request.getHouseIds());
        bh.setNoPublicRent(request.getNoPublicRent());
        bh.setNoPublicSale(request.getNoPublicSale());
        bh.setHouseIds(request.getHouseIds());
        Integer result = houseDao.batchUpdateHouse(bh);
        if (result > -1) {
            operationLogService.batchInsert(FunctionModuleEnum.EstateFrame, OperationItemEnum.Room, OpertionTypeEnum.Change, logList);
        }
        return result > -1;
    }

    /**
     * 批量设置一手房
     */
    public Boolean batchSetIsNewHouse(BatchSetIsNewHouseRequest request) {

        if (CollectionUtils.isEmpty(request.getHouseIds())) {
            throw new RuntimeException(ResultCode.HouseParameterError.getCode().toString());
        }
        HouseCriteria criteria = new HouseCriteria();
        criteria.setIncludedHouseId(request.getHouseIds());
        List<HousePo> houses = houseDao.searchHouseByEstateId(criteria);
        if (CollectionUtils.isEmpty(houses)) {
            throw new RuntimeException(ResultCode.HouseNotFound.getCode().toString());
        }
        Integer estateId = houses.get(0).getEstateID();
        Long buildingId = houses.get(0).getBuildingID();
        EstatePo estate = estateDao.getById(estateId);
        if (estate == null) {
            throw new RuntimeException(ResultCode.EstateNotFound.getCode().toString());
        }
        BuildingPo building = buildingDao.getById(buildingId);
        if (building == null) {
            throw new RuntimeException(ResultCode.BuildingNotFound.getCode().toString());
        }
        List<String> logList = new ArrayList<>();
        houses.forEach(x -> {
            String logDetail = String.format("设置%s-%s-%s 栋座下%s房为:一手房。<br/>",
                    estate.getEstateCode(), estate.getEstateName(), building.getBuildingName(), x.getRoomNo());
            logList.add(logDetail);
        });
        Integer result = houseDao.batchSetIsNewHouse(request.getHouseIds());
        if (result > -1) {
            operationLogService.batchInsert(FunctionModuleEnum.EstateFrame, OperationItemEnum.Room, OpertionTypeEnum.Change, logList);
        }
        return result > -1;
    }

    /**
     * 根据栋座id获取单元名
     */
    public List<String> getUnitNamesByBuildingId(GetUnitNamesByBuildingIdRequest request) {
        if (request.getBuildingId() == null || request.getBuildingId() == 0) {
            throw new RuntimeException(ResultCode.HouseParameterError.getCode().toString());
        }
        return houseDao.getUnitNamesByBuildingId(request.getBuildingId());
    }

    /**
     * 补全确实楼层
     */
    private boolean AddNotExistsBuildingFloor(BuildingPo buildingPo, List<String> floor) {

        List<String> floorPos = buildingFloorDao.getSimpleByBuildingId(buildingPo.getBuildingID());
        List<String> notExistsFloors = new ArrayList<>();
        for (String f : floor) {
            if (!floorPos.contains(f)) {
                notExistsFloors.add(f);
            }
        }
        if (CollectionUtils.isEmpty(notExistsFloors)) {
            return true;
        }
        List<BuildingMappingFloor> floorMapping = buildingFloorDao.getMappingFloorByList(notExistsFloors);


        EnumItemCriteria enumItemCriteria = new EnumItemCriteria();
        enumItemCriteria.setPageIndex(1);
        enumItemCriteria.setPageSize(10);
        enumItemCriteria.setEnumId(serviceAppConfig.propertyUsageEnumId);
        List<EnumItemPo> enumItemPos = enumItemDao.searchByCriteria(enumItemCriteria);
        Integer propertyUsage = 203;
        Integer estateBusinessType = 381;
        if (!CollectionUtils.isEmpty(enumItemPos)) {
            propertyUsage = enumItemPos.stream().filter(x -> "住宅".equals(x.getItemName())).findFirst().get().itemID;
        }
        enumItemCriteria.setEnumId(serviceAppConfig.businessTypeEnumId);
        enumItemPos = enumItemDao.searchByCriteria(enumItemCriteria);
        if (!CollectionUtils.isEmpty(enumItemPos)) {
            estateBusinessType = enumItemPos.stream().filter(x -> "住宅".equals(x.getItemName())).findFirst().get().itemID;
        }
        for (String s : notExistsFloors) {
            BuildingFloorPo buildingFloorPo = new BuildingFloorPo();
            BeanUtils.copyProperties(buildingPo, buildingFloorPo);
            //3)物业用途、房号默认取栋座，划盘用途默认住宅
            if (buildingPo.getPropertyUsages() != null) {
                buildingFloorPo.setPropertyUsage(buildingPo.getPropertyUsages().stream().findFirst().get().itemID);
            } else {
                buildingFloorPo.setPropertyUsage(propertyUsage);
            }
            //划盘用途默认住宅
            buildingFloorPo.setEstateBusinessType(estateBusinessType);
            buildingFloorPo.setFloorName(s);
            List<BuildingMappingFloor> tempMapping = floorMapping.stream().filter(x -> x.FloorName.equals(s)).collect(Collectors.toList());
            if (!CollectionUtils.isEmpty(tempMapping)) {
                buildingFloorPo.setMappingFloorID(tempMapping.get(0).getMappingFloorID());
            }
            buildingFloorDao.insert(buildingFloorPo);
            operationLogService.insert(FunctionModuleEnum.EstateFrame, OperationItemEnum.BuildingFloor, OpertionTypeEnum.Add,
                    String.format("补全栋座楼层:栋座ID %s 楼层名称 %s", buildingPo.getBuildingID(), s));
        }
        return true;
    }

    public Boolean batchUpdateHouseRoomNo(BatchUpdateHouseRoomNoRequest request) {
        if (request.getBuildingID() == null || CollectionUtils.isEmpty(request.getRoomNoPos())) {
            throw new RuntimeException(ResultCode.HouseParameterError.getCode().toString());
        }
        List<SimpleHousePo> housePos = houseDao.getSimpleHouseByBuildingId(request.getBuildingID());
        List<BuildingFloorPo> mappingFloors= buildingFloorDao.getByBuildingId(request.getBuildingID());
        List<SimpleHousePo> updateInfos = new ArrayList<>();
        List<SimpleHousePo> oldInfos = new ArrayList<>();
        for (SimpleHousePo s : housePos) {

            List<SimpleHousePo> tempList = request.getRoomNoPos().stream().filter(x -> x.houseID.equals(s.houseID)).collect(Collectors.toList());
            if (CollectionUtils.isEmpty(tempList)) {
               continue;
            }
            SimpleHousePo temp = tempList.get(0);
            if (s.getHouseRightName() == null) {
                s.setHouseRightName("");
            }
            if (s.getRoomNo() == null) {
                s.setRoomNo("");
            }
            if (temp.getHouseRightName() == null) {
                temp.setHouseRightName("");
            }
            if (StringUtils.isEmpty(temp.getHouseRightName())) {
                temp.setHouseRightName(s.getHouseRightName());
            }
            if (StringUtils.isEmpty(temp.getRoomNo())) {
                temp.setRoomNo(s.getRoomNo());
            }
            if (temp.getFloor() == null || temp.getFloor() == 0) {
                temp.setFloor(s.getFloor());
            }
            if (!temp.getRoomNo().equals(s.getRoomNo()) || !temp.getHouseRightName().equals(s.getHouseRightName())
                    || !temp.getFloor().equals(s.getFloor())) {
                BuildingFloorPo mappingFloor = mappingFloors.stream().filter(x -> x.floorName.equals(temp.getFloor().toString())).findFirst().get();
                if (mappingFloor != null) {
                    temp.setFloorId(mappingFloor.getFloorID());
                }
                updateInfos.add(temp);
                oldInfos.add(s);
            }
        }
        //无修改 直接返回
        if(CollectionUtils.isEmpty(updateInfos)){
            return true;
        }

        BuildingPo building = buildingDao.getById(request.getBuildingID());
        EstatePo estate = estateDao.getById(building.getEstateID());

        //获取栋座类型对象（住宅）
        EnumItemCriteria enumItemCriteria = new EnumItemCriteria();
        enumItemCriteria.setEnumName(HDCEnumConstants.BUILDING_TYPE);
        List<EnumItemPo> listEnumItem = enumItemDao.searchByCriteria(enumItemCriteria);
        //房号规则验证
        //        List<EnumItemPo> filterEnum = listEnumItem.stream().filter(x -> x.getItemName().equals(StringConstants.ZHU_ZHAI)).collect(Collectors.toList())
        //                .stream().filter(y -> y.getItemID().equals(building.getBuildingType())).collect(Collectors.toList());

        List<Long> houseIds = new ArrayList<>();
        for (SimpleHousePo temp : updateInfos) {
            houseIds.add(temp.getHouseID());
        }

        List<HousePo> housePoList = houseDao.getByIds(houseIds);
        //验证房间号和产证
        for (HousePo dto : housePoList) {
            SimpleHousePo housePo = updateInfos.stream().filter(y -> y.getHouseID().equals(dto.getHouseID())).findFirst().get();
            //不能批量验证
            UniqueHouseNoCriteria uniqueHouse = new UniqueHouseNoCriteria();
            uniqueHouse.setBuildingID(building.getBuildingID());
            uniqueHouse.setIncludedRoomNos(new ArrayList<>());
            uniqueHouse.getIncludedRoomNos().add(housePo.getRoomNo());
            uniqueHouse.setUnitName(dto.getUnitName());
            uniqueHouse.setExcludedHouseIds(new ArrayList<>());
            uniqueHouse.getExcludedHouseIds().add(dto.getHouseID());
            Integer isExists = houseDao.isUniqueHouseNo(uniqueHouse);
            if (isExists > 0) {
                throw new RuntimeException(ResultCode.HouseUniqueHouseNo.getCode().toString());
            }
            if (!StringUtils.isEmpty(dto.getHouseRightName())) {
                //验证房间产证名是否唯一
                UniqueHouseNoCriteria uniqueHouseRightName = new UniqueHouseNoCriteria();
                uniqueHouseRightName.setBuildingID(building.getBuildingID());
                uniqueHouseRightName.setIncludedHouseRightNames(new ArrayList<>());
                String[] houseRightNameArray = housePo.getHouseRightName().split(",");
                uniqueHouseRightName.setIncludedHouseRightNames(Arrays.asList(houseRightNameArray));
                uniqueHouseRightName.setUnitName(dto.getUnitName());
                uniqueHouseRightName.setExcludedHouseIds(new ArrayList<>());
                uniqueHouseRightName.getExcludedHouseIds().add(dto.getHouseID());

                Integer isExistsHouseRightName = houseDao.isUniqueHouseNo(uniqueHouseRightName);
                if (isExistsHouseRightName > 0) {
                    throw new RuntimeException(ResultCode.HouseUniqueHouseRightName.getCode().toString());
                }
            }
        }
//        if (!CollectionUtils.isEmpty(filterEnum)) {
//            //获取房号规则系统参数
//            EnumItemCriteria roomNoRuleCriteria = new EnumItemCriteria();
//            roomNoRuleCriteria.setEnumName(HDCEnumConstants.ROOMNO_RULE);
//            List<EnumItemPo> roomNoRuleListEnumItem = enumItemDao.searchByCriteria(roomNoRuleCriteria);
//            Integer roomNoRule = building.getRoomNoRule();
//            for (HousePo dto : housePoList) {
//                SimpleHousePo housePo = updateInfos.stream().filter(y -> y.getHouseID().equals(dto.getHouseID())).findFirst().get();
//
//                if (dto.getFloor() != null) {
//                    BuildingFloorPo buildingFloorPo = buildingFloorDao.getBuildingFloorByFloorName(building.getBuildingID(), dto.getFloor().toString());
//                    if (buildingFloorPo != null && buildingFloorPo.getRoomNoRule() != null && buildingFloorPo.getRoomNoRule() > 0) {
//                        roomNoRule = buildingFloorPo.getRoomNoRule();
//                    }
//                }
//                Integer finalRoomNoRule = roomNoRule;
//                List<EnumItemPo> roomNoRuleItems = roomNoRuleListEnumItem.stream().filter(x -> x.getItemID().equals(finalRoomNoRule)).collect(Collectors.toList());
//                EnumItemPo roomNoRuleItem = null;
//                if (CollectionUtils.isEmpty(roomNoRuleItems)) {
//                    throw new RuntimeException(ResultCode.BuildingRoomNoRuleNotExists.getCode().toString());
//                }
//
//                roomNoRuleItem = roomNoRuleItems.get(0);
//                if ((dto.getIsSpecialRoomNo() == null || dto.getIsSpecialRoomNo() == false)
//                        && !StringUtils.isEmpty(roomNoRuleItem.getItemValue())
//                        && !DataValidationUtils.isMatch(housePo.getRoomNo(), roomNoRuleItem.getItemValue())) {
//                    throw new RuntimeException(ResultCode.HouseNoError.getCode().toString());
//                }
//            }
//        }

        houseDao.batchUpdateHouseRoomNo(updateInfos);
        List<String> logList = new ArrayList<>();
        updateInfos.forEach(x -> {
            SimpleHousePo housePo = housePos.stream().filter(y -> y.getHouseID().equals(x.getHouseID())).findFirst().get();
            String logDetail = String.format("【批量编辑】【房号产证名】由{%s}改成{%s},【房间号】由{%s}改成{%s},【楼层】由{%s}改成{%s},%s,%s",
                    housePo.getHouseRightName(), x.getHouseRightName(), housePo.getRoomNo(), x.getRoomNo(), housePo.getFloor(), x.getFloor(), estate.getEstateName(), building.getBuildingName());
            logList.add(logDetail);
        });

        ccaiUpdateDao.addHouseRoomChange(updateInfos, oldInfos, estate, building);
        operationLogService.batchInsert(FunctionModuleEnum.EstateFrame, OperationItemEnum.Room, OpertionTypeEnum.Change, logList);
        return true;
    }


    public GetSimpleHouseResponse getAllSimpleHouseByBuildingId(GetAllSimpleHouseByBuildingIdRequest request) {
        if(request.getBuildingID()==null)
        {
            throw new RuntimeException(ResultCode.HouseParameterError.getCode().toString());
        }
        GetSimpleHouseResponse response = new GetSimpleHouseResponse();
        response.setBuildingID(request.getBuildingID());
        List<SimpleHousePo> housePos = houseDao.getSimpleHouseByBuildingId(request.getBuildingID());
        response.setRoomNoPos(housePos);
        return response;
    }
}