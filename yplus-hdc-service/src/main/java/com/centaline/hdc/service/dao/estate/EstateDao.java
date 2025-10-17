package com.centaline.hdc.service.dao.estate;

import com.baomidou.dynamic.datasource.annotation.DS;
import com.centaline.hdc.entity.po.criteria.*;
import com.centaline.hdc.entity.po.estate.*;
import com.github.pagehelper.PageHelper;
import com.github.pagehelper.PageInfo;
import com.centaline.hdc.entity.constants.StringConstants;
import com.centaline.hdc.entity.dto.request.estate.GetEstateImgReguest;
import com.centaline.hdc.entity.po.baseInfo.AuthorizedUserPo;
import com.centaline.hdc.service.utils.AuthUserUtils;
import com.centaline.hdc.entity.constants.HDCEnumConstants;
import com.centaline.hdc.entity.dto.ResultCode;
import com.centaline.hdc.entity.po.building.BatchBuildingFloorPo;
import com.centaline.hdc.entity.po.building.BuildingPo;
import com.centaline.hdc.entity.po.building.ORMBuildingID;
import com.centaline.hdc.entity.po.enumItem.EnumItemPo;
import com.centaline.hdc.entity.po.house.HousePo;
import com.centaline.hdc.entity.po.house.HouseTypeImgPo;
import com.centaline.hdc.entity.po.house.ORMHouseIDPo;
import com.centaline.hdc.service.config.ServiceAppConfig;
import com.centaline.hdc.service.impl.IBaseDao;
import com.centaline.hdc.service.mapper.BuildingMapper;
import com.centaline.hdc.service.mapper.EnumItemMapper;
import com.centaline.hdc.service.mapper.EstateMapper;
import com.centaline.hdc.service.mapper.HouseMapper;
import org.apache.commons.lang3.StringUtils;
import org.apache.ibatis.annotations.Param;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Component;
import org.springframework.util.CollectionUtils;

import javax.annotation.Resource;
import java.math.BigDecimal;
import java.util.*;
import java.util.stream.Collectors;

/**
 * 楼盘
 */
@Component
@DS("hdc")
public class EstateDao implements IBaseDao<EstatePo, Integer> {
    @Resource
    private EstateMapper estateMapper;
    @Resource
    private BuildingMapper buildingMapper;
    @Resource
    private HouseMapper houseMapper;
    @Resource
    private EnumItemMapper enumItemMapper;

    @Resource
    private AuthUserUtils authUserUtils;

    @Autowired
    private ServiceAppConfig serviceAppConfig;


    @Override
    public EstatePo insert(EstatePo t) {
        t.setCreateTime(new Date());
        t.setUpdateTime(new Date());
        t.setCityID(t.getCityID());
        AuthorizedUserPo authorizedUserPo = authUserUtils.getCurrentUserInfo();
        t.setCreateUserName(authorizedUserPo.getUserName());
        t.setCreateUserNo(authorizedUserPo.getUserNo());
        //DB走下面的字段
        t.setUpdateUserName(authorizedUserPo.getUserName());
        t.setUpdateUserNo(authorizedUserPo.getUserNo());

        if (StringUtils.isEmpty(t.getDetailAddress()) && !CollectionUtils.isEmpty(t.getDetailAddressList())) {
            //地址为空时 默认设置第一个
            t.setDetailAddress(t.getDetailAddressList().stream().findFirst().get().getAddress());
        }
        Integer result = estateMapper.addEstate(t);
        t.setEstateID(result);
        return t;
    }

    @Override
    public Integer markForDelete(Integer integer) {
        return null;
    }


    @Override
    public Integer updateById(EstatePo t) {
        t.setUpdateTime(new Date());
        AuthorizedUserPo authorizedUserPo = authUserUtils.getCurrentUserInfo();
        t.setUpdateUserName(authorizedUserPo.getUserName());
        t.setUpdateUserNo(authorizedUserPo.getUserNo());
        return estateMapper.updateById(t);
    }

    @Override
    public EstatePo getById(Integer integer) {
        return estateMapper.getById(integer);
    }


    /**
     * 删除楼盘到回收站
     */
    public Integer trashEstate(List<Integer> list) {
        AuthorizedUserPo authorizedUserPo = authUserUtils.getCurrentUserInfo();
        return estateMapper.trashEstate(list, authorizedUserPo.getUserName(), authorizedUserPo.getUserNo());
    }

    /**
     * 删除楼盘
     */
    public Integer deleteEstate(List<Integer> list) {
        AuthorizedUserPo authorizedUserPo = authUserUtils.getCurrentUserInfo();
        return estateMapper.deleteEstate(list, authorizedUserPo.getUserName(), authorizedUserPo.getUserNo());
    }

    /**
     * 批量转移楼盘区域
     */
    public Integer transferEstate(List<Integer> list, Integer gscopeID) {
        return estateMapper.transferEstate(list, gscopeID);
    }

    /**
     * 判断楼盘是否存在
     */
    public Integer existsEstate(Integer cityId, Integer districtID, String estateName, Integer estateId, Boolean isBigEstate) {
        return estateMapper.existsEstate(cityId, districtID, estateName, estateId, isBigEstate);
    }

    /**
     * 判断楼盘是否存在 - 住宅战区
     */
    public Integer existsEstateBusinessDistrictID(Integer cityId, Integer businessDistrictID, String estateName, Boolean isBigEstate, Integer estateId) {
        return estateMapper.existsEstateBusinessDistrictID(cityId, businessDistrictID, estateName, isBigEstate, estateId);
    }

    /**
     * 判断楼盘是否存在 - 商铺战区
     */
    public Integer existsEstateShopDistrictID(Integer cityId, Integer shopDistrictID, String estateName, Boolean isBigEstate, Integer estateId) {
        return estateMapper.existsEstateShopDistrictID(cityId, shopDistrictID, estateName, isBigEstate, estateId);
    }

    /**
     * 判断楼盘是否存在 - 写字楼战区
     */
    public Integer existsEstateOfficeDistrictID(Integer cityId, Integer officeDistrictID, String estateName, Boolean isBigEstate, Integer estateId) {
        return estateMapper.existsEstateOfficeDistrictID(cityId, officeDistrictID, estateName, isBigEstate, estateId);
    }

    /**
     * 分页查询
     */
    public PageInfo<EstatePo> searchByCriteria(EstateCriteria search) {
        if (search.getPageIndex() == null) {
            search.setPageIndex(1);
        }
        if (search.getPageSize() == null) {
            search.setPageSize(20);
        }
        PageHelper.startPage(search.getPageIndex(), search.getPageSize());
        List<EstatePo> resultList = estateMapper.searchByCriteria(search);
        PageInfo<EstatePo> pageResult = new PageInfo<EstatePo>(resultList);
        return pageResult;
    }

    public PageInfo<EstatePo> searchByCriteriaByZoneId(EstateCriteria search) {
        PageHelper.startPage(search.getPageIndex(), search.getPageSize());
        List<EstatePo> resultList = estateMapper.searchByCriteriaByZoneId(search);
        PageInfo<EstatePo> pageResult = new PageInfo<EstatePo>(resultList);
        return pageResult;
    }

    public PageInfo<EstatePo> searchByCriteriaByShopZoneId(EstateCriteria search) {
        PageHelper.startPage(search.getPageIndex(), search.getPageSize());
        List<EstatePo> resultList = estateMapper.searchByCriteriaByShopZoneId(search);
        PageInfo<EstatePo> pageResult = new PageInfo<EstatePo>(resultList);
        return pageResult;
    }

    public PageInfo<EstatePo> searchByCriteriaByOfficeZoneId(EstateCriteria search) {
        PageHelper.startPage(search.getPageIndex(), search.getPageSize());
        List<EstatePo> resultList = estateMapper.searchByCriteriaByOfficeZoneId(search);
        PageInfo<EstatePo> pageResult = new PageInfo<EstatePo>(resultList);
        return pageResult;
    }

    /**
     * 根据楼盘code集合查询楼盘信息
     */
    public List<EstatePo> searchByEstateCode(EstateCriteria criteria) {
        List<EstatePo> resultList = estateMapper.searchEstateByCode(criteria);
        return resultList;
    }

    /**
     * 根据楼盘id获取楼盘对应地铁线路 站点信息
     */
    public List<EstateStationPo> getEstateStationByEstateId(Integer estateId) {
        return estateMapper.getEstateStationByEstateId(estateId);
    }

    /**
     * 根据线路id 站点id获取地铁站点楼盘信息
     */
    public List<EstateStationPo> getEstateStationByLineId(Integer lineId, Integer stationId) {
        return estateMapper.getEstateStationByLineId(lineId, stationId);
    }


    /**
     * 根据学校id获取关联栋座的小区信息
     */
    public List<EstateSchoolPo> getBuildingEstateBySchoolId(Integer schoolId) {
        return estateMapper.getBuildingEstateBySchoolId(schoolId);
    }

    /**
     * 根据楼盘id获取行家楼盘 端口对应信息
     */
    public List<EstatePeerCompanyEstatePo> getPeerCompanyByEstateId(Integer estateId) {
        return estateMapper.getEstatePeerCompanyByEstateId(estateId);
    }

    /**
     * 根据keyid 获取houseid
     */
    public EstateMappingPlusIDPo getOrmEstateId(String keyId) {
        return estateMapper.getORMEstateID(keyId);
    }

    /**
     * 批量添加楼盘图片
     */
    public Integer batchInsertEstateImg(Integer estateId, Integer imageType, List<EstateImgPo> list) {
        InsertEstateImgPo pos = new InsertEstateImgPo();
        pos.setEstateID(estateId);
        pos.setEstateImgs(list);
        pos.setImageType(imageType);
        AuthorizedUserPo authorizedUserPo = authUserUtils.getCurrentUserInfo();
        pos.setUserName(authorizedUserPo.getUserName());
        pos.setUserNo(authorizedUserPo.getUserNo());
        if (!CollectionUtils.isEmpty(list)) {
            for (EstateImgPo po : pos.getEstateImgs()) {
                po.setUserName(authorizedUserPo.getUserName());
                po.setUserNo(authorizedUserPo.getUserNo());
                po.setCreateTime(new Date());
            }
        }
        List<Integer> result = estateMapper.batchInsertEstateImg(pos);
        return result == null ? 0 : result.size();
    }

    /**
     * 替换现有户型图
     */
    public Integer batchInsertHouseTypeImg(Integer estateId, List<HouseTypeImgPo> list) {
        List<Long> houseTypeImgs = new ArrayList<>();
        if (!CollectionUtils.isEmpty(list)) {
            houseTypeImgs = list.stream().map(x -> x.getHouseTypeImgID()).collect(Collectors.toList());
        }
        AuthorizedUserPo authorizedUserPo = authUserUtils.getCurrentUserInfo();
        List<Integer> result = null;
        estateMapper.deleteHouseTypeImg(estateId, houseTypeImgs, authorizedUserPo.getUserName(), authorizedUserPo.getUserNo());
        if (!CollectionUtils.isEmpty(list)) {
            InsertHouseTypeImgPo po = new InsertHouseTypeImgPo();
            po.setEstateID(estateId);
            po.setUserName(authorizedUserPo.getUserName());
            po.setUserNo(authorizedUserPo.getUserNo());
            po.setHouseTypeImgs(list);
            result = estateMapper.batchInsertHouseTypeImg(po);
//            if (houseTypeImgs.size() != result.size()) {
//                Throwable throwable = new Throwable("插入户型图数量异常 实际应为" + houseTypeImgs.size() + ",返回为:" + result.size());
//                throw new RuntimeException(ResultCode.Fail.getCode().toString(), throwable);
//            }
        }
        return result == null ? 0 : result.size();
    }

    /**
     * 根据楼盘id获取楼盘小区图片 栋座图片信息
     */
    public List<EstateImgPo> getEstateImgByEstateId(GetEstateImgReguest estateImgRequest) {
        return estateMapper.getEstateImgByEstateId(estateImgRequest);
    }

    /**
     * 根据楼盘id获取楼盘小区图片 栋座图片信息
     */
    public List<EstateImgPo> getEstateImgByAPlusID(String aPlusID) {
        return estateMapper.getEstateImgByAPlusID(aPlusID);
    }


    /**
     * 根据楼盘id获取楼盘小区默认图片 栋座图片信息
     */
    public EstateImgPo getDefaultEstateImgByEstateId(Integer estateId) {
        return estateMapper.getDefaultEstateImgByEstateId(estateId);
    }

    /**
     * 根据楼盘id获取户型图信息
     */
    public List<HouseTypeImgPo> getHouseTypeImgByEstateId(Integer estateId) {
        return estateMapper.getHouseTypeImgByEstateId(estateId);
    }

    /**
     * 获取户型图信息 A+
     */
    public List<HouseTypeImgPo> searchHouseTypeImgForEstate(HdcEstateHouseTypeImgCriteria search) {
        return estateMapper.searchHouseTypeImgForEstate(search);
    }

    /**
     * 计算栋座下房间数量
     */
    public Integer calcBuildingNumber(List<Integer> list) {
        return estateMapper.calcBuildingNumber(list);
    }

    /**
     * 校验导入楼盘数据
     */
    public String checkImportEstate(List<ImportEstatePo> estatePos) {
        if (CollectionUtils.isEmpty(estatePos)) {
            return "导入楼盘数据为空";
        }
        List<String> estateCodes = new ArrayList<>();
        for (ImportEstatePo po : estatePos) {
            if (!estateCodes.contains(po.getEstateCode())) {
                estateCodes.add(po.getEstateCode());
            }
        }
        //根据estatecode 集合查询楼盘
        EstateCriteria estateCriteria = new EstateCriteria();
        estateCriteria.setEstateCodes(estateCodes);
        List<EstatePo> estates = estateMapper.searchEstateByCode(estateCriteria);
        if (CollectionUtils.isEmpty(estates)) {
            return "找不到导入的楼盘数据";
        }

        //根据楼盘id 查询栋座信息
        BuildingCriteria buildingCriteria = new BuildingCriteria();
        buildingCriteria.setIncludedEstateId(estates.stream().map(x -> x.getEstateID()).collect(Collectors.toList()));

        List<BuildingPo> buildings = buildingMapper.searchBuildingByEstateId(buildingCriteria);
        if (CollectionUtils.isEmpty(buildings)) {
            return "栋座信息查询为空";
        }

        //过滤非法数据，整理需要导入的栋座DataTable和房间DataTable
        for (ImportEstatePo po : estatePos) {
            List<EstatePo> estate = estates.stream()
                    .filter((x) -> x.getEstateCode().equals(po.getEstateCode()) && x.getEstateName().equals(po.getEstateName()))
                    .collect(Collectors.toList());

            if (CollectionUtils.isEmpty(estate)) {
                return "找不到楼盘：编号为" + po.getEstateCode();
            }
            List<BuildingPo> building = buildings.stream()
                    .filter((x) -> x.getEstateID().equals(estate.get(0).getEstateID()) && x.getBuildingName().equals(po.getBuildingName()))
                    .collect(Collectors.toList());
            if (CollectionUtils.isEmpty(building)) {
                return "找不到栋座：" + po.getBuildingName();
            }
            int totalFloors = building.get(0).getTotalFloors();
            String floorAll = po.getFloorAll();
            if (Objects.equals(totalFloors, floorAll)) {
                return "栋座名称为：" + po.getBuildingName() + "总楼层为：" + totalFloors + "导入为：" + floorAll + "错误";
            }
        }
        return null;
    }

    /**
     * 导入楼盘数据
     */
    public List<String> importEstate(List<ImportEstatePo> estatePos) {
        if (CollectionUtils.isEmpty(estatePos)) {
            Throwable throwable = new Throwable("导入楼盘数据为空");
            throw new RuntimeException(ResultCode.Fail.getCode().toString(), throwable);
        }
        List<String> estateCodes = new ArrayList<>();
        for (ImportEstatePo po : estatePos) {
            if (!estateCodes.contains(po.getEstateCode())) {
                estateCodes.add(po.getEstateCode());
            }
        }
        //根据estatecode 集合查询楼盘
        EstateCriteria estateCriteria = new EstateCriteria();
        estateCriteria.setEstateCodes(estateCodes);
        List<EstatePo> estates = estateMapper.searchEstateByCode(estateCriteria);
        if (CollectionUtils.isEmpty(estates)) {
            return null;
        }

        //根据楼盘id 查询栋座信息
        BuildingCriteria buildingCriteria = new BuildingCriteria();
        buildingCriteria.setIncludedEstateId(estates.stream().map(x -> x.getEstateID()).collect(Collectors.toList()));

        List<BuildingPo> buildings = buildingMapper.searchBuildingByEstateId(buildingCriteria);
        if (CollectionUtils.isEmpty(buildings)) {
            return null;
        }


        //根据楼盘keyid 查询导入楼盘信息
        HouseCriteria houseCriteria = new HouseCriteria();
        houseCriteria.setIncludedEstateId(buildingCriteria.getIncludedEstateId());
        List<HousePo> houses = houseMapper.searchHouseByEstateId(houseCriteria);
        if (CollectionUtils.isEmpty(houses)) {
            return null;
        }
        //获取栋座类型对象（住宅）
        EnumItemCriteria enumItemCriteria = new EnumItemCriteria();
        enumItemCriteria.setEnumName(HDCEnumConstants.BUILDING_TYPE);
        List<EnumItemPo> listEnumItem = enumItemMapper.searchByCriteria(enumItemCriteria);
        List<EnumItemPo> enumItems = listEnumItem.stream()
                .filter((x) -> x.getItemName().equals(StringConstants.ZHU_ZHAI))
                .collect(Collectors.toList());
        if (CollectionUtils.isEmpty(enumItems)) {
            return null;
        }
        EnumItemPo enumItem = enumItems.get(0);


        //成功导入的楼盘数据
        HashMap<String, Integer> estatesDic = new HashMap<>();
        HashMap<Long, Integer> buildingFloor = new HashMap<>();
        List<Long> houseIdList = houseMapper.getBatchId(StringConstants.HOUSE, estatePos.size());
        List<BuildingPo> importBuildings = new ArrayList<>();
        List<ORMBuildingID> importORMBuildings = new ArrayList<>();
        List<HousePo> importHouses = new ArrayList<>();
        List<ORMHouseIDPo> importOrmHouses = new ArrayList<>();

        //过滤非法数据，整理需要导入的栋座DataTable和房间DataTable
        int index = 0;
        for (ImportEstatePo temp : estatePos) {
            String estateCode = temp.getEstateCode().trim();
            String estateName = temp.getEstateName().trim();
            String buildingName = temp.getBuildingName().trim();
            String houseNo = temp.getHouseNo().trim();
            Integer floor = Integer.parseInt(temp.getFloor());
            Integer floorAll = Integer.parseInt(temp.getFloorAll());
            Boolean isNewHouse = Boolean.getBoolean(temp.getIsNewHouse());
            BigDecimal square = new BigDecimal(temp.getSquare());
            BigDecimal insideSquare = new BigDecimal(temp.getInsideSquare());

            List<EstatePo> estateFilter = estates.stream().filter((x) -> x.getEstateCode().equals(estateCode) &&
                    x.getEstateName().equals(estateName)).collect(Collectors.toList());
            if (CollectionUtils.isEmpty(estateFilter)) {
                continue;
            }
            EstatePo estate = estateFilter.get(0);
            Long buildingId = 0l;
            Boolean houseNotFound = false;
            BuildingPo building = null;
            List<BuildingPo> buildingFilter = buildings.stream().filter(a -> a.getBuildingName().equals(buildingName) &&
                    a.getEstateID().equals(estate.getEstateID())).collect(Collectors.toList());
            if (!CollectionUtils.isEmpty(buildingFilter)) {
                building = buildingFilter.get(0);
            }
            if (building == null) {
                buildingId = buildingMapper.getBuildingId(StringConstants.BUILDING);
                building = new BuildingPo();
                building.setBuildingID(buildingId);
                building.setEstateID(estate.getEstateID());
                building.setBuildingName(buildingName);
                building.setCertName("");
                building.setPropertyUsages(null);//物业类型
                building.setBuildingType(enumItem.getItemID());//栋座类型
                building.setFloorHeightType(0); //建筑层高类型
                building.setArchitectureType(0);//建筑类型
                building.setUnitNumber(0);//单元数
                building.setRoomNumber(0);//房间数
                building.setElevatorNumber(0);//电梯数
                building.setElevatorRoomNumber(0);//电梯对应的户数
                building.setTotalFloors(floorAll);//总层数
                building.setPropertyManagementFee(new BigDecimal(0));//物业管理费
                building.setLongitudes(BigDecimal.ZERO);
                building.setLatitudes(BigDecimal.ZERO);
                building.setCompleteYear(null);
                building.setOwnHouseType(null);
                building.setStairType(0);
                building.setStartFloor(null);
                building.setArchitecturalStructure(0);
                building.setBasementFloor(0);
                building.setDataSource("1");
                building.setDenyAdd(false);
                building.setDenyUpdate(false);
                building.setDenyDelete(false);
                building.setIsInheritUpdate(false);
                building.setIsRecycleBin(false);
                building.setIsDelete(false);
                AuthorizedUserPo authorizedUserPo = authUserUtils.getCurrentUserInfo();
                building.setCreateUserNo(authorizedUserPo.getUserNo());
                building.setCreateUserName(authorizedUserPo.getUserName());
                building.setUpdateUserNo(building.getCreateUserNo());
                building.setUpdateUserName(building.getCreateUserName());
                building.setCreateTime(new Date());
                building.setUpdateTime(new Date());
                importBuildings.add(building);
                ORMBuildingID ormBuildingID = new ORMBuildingID();
                ormBuildingID.setBuildingID(buildingId);
                ormBuildingID.setBuildingCode("B" + String.valueOf(serviceAppConfig.cityId).substring(0, 4) +
                        StringUtils.leftPad(convert10To36(buildingId), 6, '0'));
                ormBuildingID.setAPlusID(UUID.randomUUID().toString());
                ormBuildingID.setCreateTime(new Date());
                ormBuildingID.setUpdateTime(new Date());
                importORMBuildings.add(ormBuildingID);
            } else {
                buildingId = building.getBuildingID();
                //修改栋座不一致

                if (!Objects.equals(building.getTotalFloors(), floorAll) && !buildingFloor.containsKey(building.getBuildingID())) {
                    buildingFloor.put(building.getBuildingID(), floorAll);
                }
                Long finalBuildingId = buildingId;
                if (CollectionUtils.isEmpty(houses.stream().filter(x -> x.getRoomNo().equals(houseNo)
                        && finalBuildingId.equals(x.getBuildingID())).collect(Collectors.toList()))) {
                    houseNotFound = true;
                }
            }
            if (houseNotFound) {
                HousePo housePo = new HousePo();
                housePo.setHouseID(houseIdList.get(index));
                housePo.setEstateID(estate.getEstateID());
                housePo.setBuildingID(buildingId);
                housePo.setRoomNo(houseNo);
                housePo.setHouseRightName(houseNo);
                housePo.setUnitName(buildingName);
                housePo.setIsNewHouse(isNewHouse);
                housePo.setIsDuplexHouse(false);
                housePo.setPropertyUsage(0);
                housePo.setHouseTypeImgID(0L);
                housePo.setShareArea(new BigDecimal(0));
                housePo.setBuildingArea(square);//建筑面积
                housePo.setActualArea(insideSquare);  //实用面积
                housePo.setHouseType(0);
                housePo.setFloor(floor);
                housePo.setTotalFloor(floorAll);
                housePo.setFloorName(null);
                housePo.setDirection(null);
                housePo.setRoomNumber(0);
                housePo.setHallNumber(0);
                housePo.setToiletNumber(0);
                housePo.setBalconyNumber(0);
                housePo.setKitchenNumber(0);
                housePo.setGardenNumber(0);
                housePo.setTerrace(null);
                housePo.setGarden(null);
                housePo.setParking(0);
                housePo.setParkingLocation(null);
                housePo.setDataSource("1");
                housePo.setIsLock(false);
                housePo.setIsRecycleBin(false);
                housePo.setIsDelete(false);
                housePo.setIsHouseTypeImgLinked(false);
                AuthorizedUserPo authorizedUserPo = authUserUtils.getCurrentUserInfo();
                housePo.setCreateUserNo(authorizedUserPo.getUserNo());
                housePo.setCreateUserName(authUserUtils.getCurrentUserInfo().getUserName());
                housePo.setUpdateUserNo(housePo.getCreateUserNo());
                housePo.setUpdateUserName(housePo.getCreateUserName());
                housePo.setCreateTime(new Date());
                housePo.setUpdateTime(new Date());
                importHouses.add(housePo);
                ORMHouseIDPo ormHouseRow = new ORMHouseIDPo();
                ormHouseRow.setHouseID(housePo.getHouseID());
                ormHouseRow.setHouseCode("H" + String.valueOf(serviceAppConfig.cityId).substring(0, 4) +
                        StringUtils.leftPad(convert10To36(buildingId), 6, '0'));
                ormHouseRow.setAPlusID(UUID.randomUUID().toString());
                ormHouseRow.setCreateTime(new Date());
                ormHouseRow.setUpdateTime(new Date());
                importOrmHouses.add(ormHouseRow);
                //将导入房间记录字典
                if (estatesDic.containsKey(estate.getEstateCode() + estate.getEstateName())) {
                    estatesDic.put(estate.getEstateCode() + estate.getEstateName(),
                            estatesDic.get(estate.getEstateCode() + estate.getEstateName()) + 1);
                } else {
                    estatesDic.put(estate.getEstateCode() + estate.getEstateName(), 1);
                }
                index++;
            }
        }

        List<Integer> estatesids = estates.stream().map(x -> x.getEstateID()).collect(Collectors.toList());
        estateMapper.calcBuildingNumber(estatesids);
        List<BatchBuildingFloorPo> batchListBuliding = new ArrayList<>();
        for (Map.Entry<Long, Integer> entry : buildingFloor.entrySet()) {
            BatchBuildingFloorPo f = new BatchBuildingFloorPo();
            f.setBuildingID(entry.getKey());
            f.setTotalFloors(entry.getValue());
            batchListBuliding.add(f);
        }
        if (!CollectionUtils.isEmpty(batchListBuliding)) {
            estateMapper.batchEditBuildingFloor(batchListBuliding);//更新不一致楼层
        }
        buildingMapper.batchInsert(importBuildings, importORMBuildings);
        houseMapper.batchInsert(importHouses, importOrmHouses);

        //记录导入日志
        List<String> logList = new ArrayList<>();
        for (Map.Entry<String, Integer> entry : estatesDic.entrySet()) {
            logList.add(String.format("成功导入%s%s个房间。", entry.getKey(), entry.getValue()));
        }

        return logList;
    }


    /**
     * 0进制转36进制
     */
    private String convert10To36(Long intNum10) {
        HashMap<String, String> hashtable = new HashMap<String, String>();
        hashtable.put("0", "0");
        hashtable.put("1", "1");
        hashtable.put("2", "2");
        hashtable.put("3", "3");
        hashtable.put("4", "4");
        hashtable.put("5", "5");
        hashtable.put("6", "6");
        hashtable.put("7", "7");
        hashtable.put("8", "8");
        hashtable.put("9", "9");
        hashtable.put("10", "A");
        hashtable.put("11", "B");
        hashtable.put("12", "C");
        hashtable.put("13", "D");
        hashtable.put("14", "E");
        hashtable.put("15", "F");
        hashtable.put("16", "G");
        hashtable.put("17", "H");
        hashtable.put("18", "I");
        hashtable.put("19", "J");
        hashtable.put("20", "K");
        hashtable.put("21", "L");
        hashtable.put("22", "M");
        hashtable.put("23", "N");
        hashtable.put("24", "O");
        hashtable.put("25", "P");
        hashtable.put("26", "Q");
        hashtable.put("27", "R");
        hashtable.put("28", "S");
        hashtable.put("29", "T");
        hashtable.put("30", "U");
        hashtable.put("31", "V");
        hashtable.put("32", "W");
        hashtable.put("33", "X");
        hashtable.put("34", "Y");
        hashtable.put("35", "Z");
        String strNum36 = "";
        Long result = intNum10 / 36;
        Long remain = intNum10 % 36;
        if (hashtable.containsKey(remain.toString())) {
            strNum36 = hashtable.get(remain.toString()) + "" + strNum36.toString();
        }
        intNum10 = result;
        while (intNum10 / 36 != 0) {
            result = intNum10 / 36;
            remain = intNum10 % 36;
            if (hashtable.containsKey(remain.toString())) {
                strNum36 = hashtable.get(remain.toString()) + "" + strNum36.toString();
            }
            intNum10 = result;
        }
        if (intNum10 > 0 && intNum10 < 36 && hashtable.containsKey(intNum10.toString())) {
            strNum36 = hashtable.get(intNum10.toString()) + "" + strNum36.toString();
        }
        return strNum36.toUpperCase(Locale.ROOT);
    }

    /**
     * setEstatePublicState
     */
    public Integer setEstatePublicState(List<Integer> estateIds, Boolean isPublic) {
        return estateMapper.setEstatePublicState(estateIds, isPublic, authUserUtils.getCurrentUserInfo().getUserName(), authUserUtils.getCurrentUserInfo().getUserNo());
    }

    public List<Integer> setMarketLevelToThreeByEstateId(List<Integer> ids) {
        return estateMapper.setMarketLevelToThreeByEstateId(ids);
    }

    public List<Long> getInUseHouseTypeImgByEstateId(Integer estateId) {
        return estateMapper.getInUseHouseTypeImgByEstateId(estateId);
    }

    /**
     * 获取楼盘物业用途
     */
    public List<EnumItemPo> getPropertyUsagesByEstateId(Integer estateID) {
        return estateMapper.getPropertyUsagesByEstateId(estateID);
    }

    /**
     * 更新楼盘学校
     */
    public Boolean editEstateSchools(Integer estateID, List<Integer> schools) {
        if (CollectionUtils.isEmpty(schools)) {
            schools = new ArrayList<>();
            schools.add(0);//兼容存储过程
        }
        return estateMapper.editEstateSchools(estateID, schools);
    }


    /**
     * 获取楼盘文书
     */
    public List<EstateFilePo> getAllEstateFileByEstateId(Integer estateID) {
        if (estateID == null) {
            return new ArrayList<>();
        }
        return estateMapper.getAllEstateFileByEstateId(estateID);
    }

    /**
     * 删除楼盘文书
     */
    public Integer deleteEstateFile(Long estateFileID) {
        if (estateFileID == null) {
            return -1;
        }
        return estateMapper.deleteEstateFile(estateFileID, authUserUtils.getCurrentUserInfo().getUserNo(), authUserUtils.getCurrentUserInfo().getUserName());
    }

    /**
     * 添加楼盘文书
     */
    public Integer addEstateFile(EstateFilePo po) {
        po.setUserNo(authUserUtils.getCurrentUserInfo().getUserNo());
        po.setUserName(authUserUtils.getCurrentUserInfo().getUserName());
        return estateMapper.addEstateFile(po);
    }


    /**
     * 是否包含楼盘优势
     */
    public Integer containsEstateAdditionInfo(Integer estateID) {
        return estateMapper.containsEstateAdditionInfo(estateID);
    }


    /**
     * 添加楼盘优势
     */
    public Integer addEstateAdvantage(Integer estateID, String estateAdvantage) {
        return estateMapper.addEstateAdvantage(estateID, estateAdvantage);
    }


    /**
     * 修改楼盘优势
     */
    public Integer updateEstateAdvantage(Integer estateID, String estateAdvantage) {
        return estateMapper.updateEstateAdvantage(estateID, estateAdvantage);
    }

    /**
     * 获取楼盘优势
     */
    public String getEstateAdvantage(Integer estateID) {
        return estateMapper.getEstateAdvantage(estateID);
    }


    /**
     * 获取关联楼盘
     */
    public List<SimpleEstatePo> getSubEstateByParentId(Integer estateId, Integer parentEstateId, Integer isBigEstate) {
        return estateMapper.getSubEstateByParentId(estateId, parentEstateId, isBigEstate);
    }

    /*
     * @Author huzq
     * @Description  根据id批量获取
     * @Date 14:30 2022/10/8
     * @Param [estateIds]
     * @return java.util.List<com.centaline.hdc.entity.po.estate.EstatePo>
     **/
    public List<EstatePo> getByIds(List<Integer> estateIds) {
        return estateMapper.getByIds(estateIds);
    }

    /**
     * 获取楼盘地址列表
     */
    public List<EstateAddressPo> getEstateAddressByIds(List<Integer> estateIds) {
        return estateMapper.getEstateAddressByIds(estateIds);
    }

    /**
     * 判断楼盘地址是否存在
     */
    public Integer existEstateAddress(String address) {
        return estateMapper.existEstateAddress(address);
    }

    /**
     * 添加地址
     */
    public Integer insertEstateAddress(String address) {
        return estateMapper.insertEstateAddress(address);
    }

    /**
     * 获取产权性质
     */
    public List<Integer> getPropertyRightByEstateId(Integer estateId) {
        return estateMapper.getPropertyRightByEstateId(estateId);
    }

    /**
     * 搜索楼盘地址
     */
    public List<EstateAddressPo> searchEstateAddress(EstateAddressCriteria criteria) {
        return estateMapper.searchEstateAddress(criteria);
    }

    /**
     * 转移楼盘图片
     */
    public Integer transferEstateImages(Integer sourceEstateId, Integer targetEstateId, List<Integer> imgTypes) {
        return estateMapper.transferEstateImages(sourceEstateId, targetEstateId, imgTypes);
    }

    /**
     * 转移户型图
     */
    public Integer transferEstateImagesForHouseType(Integer sourceEstateId, Integer targetEstateId) {
        return estateMapper.transferEstateImagesForHouseType(sourceEstateId, targetEstateId);
    }

    /**
     * 验证户型图是否被房间使用
     **/
    public Integer checkHouseTypeImageUseHouse(Long houseTypeImgID) {
        return estateMapper.checkHouseTypeImageUseHouse(houseTypeImgID);
    }

    /**
     * 修改端口房源
     */
    public Integer updatePeerCompanyEstateById(Integer estateId, List<EstatePeerCompanyEstatePo> estatePeerCompanyEstates) {
        return estateMapper.updatePeerCompanyEstateById(estateId, estatePeerCompanyEstates);
    }
}