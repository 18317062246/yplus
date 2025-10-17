package com.centaline.hdc.service.service.third;

import com.alibaba.fastjson.JSONObject;
import com.centaline.hdc.apidubbo.dto.HdcResultCode;
import com.centaline.hdc.apidubbo.dto.request.*;
import com.centaline.hdc.apidubbo.dto.response.HdcApiDataResult;
import com.centaline.hdc.apidubbo.dto.response.HdcHouseTypeImgThirdResponse;
import com.centaline.hdc.entity.constants.HDCEnumConstants;
import com.centaline.hdc.entity.constants.StringConstants;
import com.centaline.hdc.entity.dto.ResultCode;
import com.centaline.hdc.entity.enums.FunctionModuleEnum;
import com.centaline.hdc.entity.enums.OperationItemEnum;
import com.centaline.hdc.entity.enums.OpertionTypeEnum;
import com.centaline.hdc.entity.po.building.BuildingFloorPo;
import com.centaline.hdc.entity.po.building.BuildingPo;
import com.centaline.hdc.entity.po.building.ORMBuildingID;
import com.centaline.hdc.entity.po.criteria.EnumItemCriteria;
import com.centaline.hdc.entity.po.criteria.HdcEstateHouseTypeImgCriteria;
import com.centaline.hdc.entity.po.criteria.UniqueHouseNoCriteria;
import com.centaline.hdc.entity.po.enumItem.EnumItemPo;
import com.centaline.hdc.entity.po.enumItem.ORMEnumItemIDPo;
import com.centaline.hdc.entity.po.estate.EstateMappingPlusIDPo;
import com.centaline.hdc.entity.po.estate.EstatePo;
import com.centaline.hdc.entity.po.house.*;
import com.centaline.hdc.service.dao.baseInfo.EnumItemDao;
import com.centaline.hdc.service.dao.baseInfo.RecycleBinDao;
import com.centaline.hdc.service.dao.estate.BuildingDao;
import com.centaline.hdc.service.dao.estate.BuildingFloorDao;
import com.centaline.hdc.service.dao.estate.EstateDao;
import com.centaline.hdc.service.dao.estate.HouseDao;
import com.centaline.hdc.service.service.baseInfo.OperationLogService;
import com.centaline.hdc.utils.DataValidationUtils;
import lombok.extern.slf4j.Slf4j;
import org.apache.commons.lang3.StringUtils;
import org.springframework.beans.BeanUtils;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;
import org.springframework.util.CollectionUtils;

import java.util.*;
import java.util.stream.Collectors;

/**
 * A+服务
 * */
@Service
@Slf4j
public class HdcService {

    @Autowired
    private HouseDao houseDao;
    @Autowired
    private EnumItemDao enumItemDao;
    @Autowired
    private BuildingDao buildingDao;
    @Autowired
    private BuildingFloorDao buildingFloorDao;
    @Autowired
    private EstateDao estateDao;

    @Autowired
    private OperationLogService operationLogService;
    @Autowired
    private RecycleBinDao recycleBinDao;

    /**
     * 根据楼盘Keyid或房间keyid获取户型图
     */
    public HdcApiDataResult<List<HdcHouseTypeImgThirdResponse>> houseTypeImg(HdcHouseTypeImgReguest request) {
        List<HdcHouseTypeImgThirdResponse> result = new ArrayList<>();
        try {
            List<HouseTypeImgPo> temp = null;
            if (!StringUtils.isEmpty(request.getHouseKeyId())) {
                ORMHouseIDPo ormHouse = houseDao.getOrmHouseId(request.getHouseKeyId());
                if (ormHouse == null) {
                    return HdcApiDataResult.Fail(0x00000014, "找不到A+中对应的房源！", result);
                }
                temp = houseDao.getHouseTypeImgs(ormHouse.getHouseID());
            }
            if (!StringUtils.isEmpty(request.getEstateKeyId()) && CollectionUtils.isEmpty(temp)) {
                EstateMappingPlusIDPo ormestate = estateDao.getOrmEstateId(request.getEstateKeyId());
                if (ormestate == null) {
                    return HdcApiDataResult.Fail(0x00000002, "获取楼盘对象失败!", result);
                }
                HdcEstateHouseTypeImgCriteria criteria = new HdcEstateHouseTypeImgCriteria();
                criteria.setEstateID(ormestate.getEstateID());
                criteria.setHouseTypeName(request.getHouseTypeName());
                criteria.setRoomNumber(request.getRoomNumber());
                temp = estateDao.searchHouseTypeImgForEstate(criteria);
            }
            if (temp == null) {
                return HdcApiDataResult.Success(result);
            }
            temp.forEach(x -> {
                HdcHouseTypeImgThirdResponse pov = new HdcHouseTypeImgThirdResponse();
                BeanUtils.copyProperties(x, pov);
                result.add(pov);
            });
            return HdcApiDataResult.Success(result);
        } catch (Exception ex) {
            log.error(ex.getMessage() + "Json:" + JSONObject.toJSONString(request));
            return HdcApiDataResult.Fail(HdcResultCode.Fail.getCode(), ex.getMessage(), null);
        }
    }


    /**
     * 根据房间标识修改 栋座 楼梯类型 楼层 用电、用水类型
     **/
    public HdcApiDataResult<Boolean> updateBuildingAndFloorByHouseAPlusId(UpdateBuildingAndFloorByHouseAPlusIdRequest request) {
        ORMHouseIDPo ormHouseId = houseDao.getOrmHouseId(request.getHouseAPlusId());
        if (ormHouseId == null) {
            return HdcApiDataResult.Fail(0x00000014, "找不到A+中对应的房间！", false);
        }
        HousePo housePo = houseDao.getById(ormHouseId.getHouseID());
        if (housePo == null) {
            return HdcApiDataResult.Fail(0x00000014, "找不到A+中对应的房间！", false);
        }
        if (housePo.getFloorID() == null || housePo.getFloorID() == 0) {
            return HdcApiDataResult.Fail(0x00000015, "找不到房间楼层对应关系！", false);
        }
        if (housePo.getBuildingID() == null || housePo.getBuildingID() == 0) {
            return HdcApiDataResult.Fail(0x00000016, "找不到房间栋座对应关系！", false);
        }
        if (StringUtils.isEmpty(request.getStairType())) {
            request.setStairType(null);
        }
        if (StringUtils.isEmpty(request.getElectricityType())) {
            request.setElectricityType(null);
        }
        if (StringUtils.isEmpty(request.getWaterType())) {
            request.setWaterType(null);
        }
        UpdateBuildingAndFloorByHouseAPlusIdPo po = new UpdateBuildingAndFloorByHouseAPlusIdPo();
        BeanUtils.copyProperties(request, po);
        po.setFloorID(housePo.getFloorID());
        po.setBuildingID(housePo.getBuildingID());
        if (po.getFloorID() != null && po.getFloorID() > 0
                && !StringUtils.isEmpty(po.getElectricityType())
                && !StringUtils.isEmpty(po.getWaterType())) {
            buildingFloorDao.updateBuildingFloorElectricityAndWaterTypeForHouseId(po);
        }
        if (po.getBuildingID() != null && po.getBuildingID() > 0) {
            if (!StringUtils.isEmpty(request.getStairType())) {
                EnumItemCriteria enumItemCriteria = new EnumItemCriteria();
                enumItemCriteria.setEnumName(HDCEnumConstants.STAIR_TYPE);
                List<EnumItemPo> listEnumItem = enumItemDao.searchByCriteria(enumItemCriteria);
                List<Integer> enumItems = listEnumItem.stream()
                        .filter((x) -> x.getItemName().equals(request.getStairType()))
                        .map((y) -> y.getItemID())
                        .collect(Collectors.toList());
                if (!CollectionUtils.isEmpty(enumItems)) {
                    po.setStairType(enumItems.get(0));
                }
            }
            if (po.getStairType() != null && po.getStairType() > 0) {
                buildingDao.updateBuildingStairTypeForHouseId(po);
            }
        }
        return HdcApiDataResult.Success(true);
    }
    /**
     * 判断房间标识，图片地址，房间号，实勘优先级
     * 获取A+对应的房间
     *         找房间对应的栋座
     * 初始化户型图信息
     * 根据A+图片标识 获取户型图ID  ------- [dbo].[ORM_HouseTypeImgID]  WHERE B.AplusHouseTypeImgKeyID
     * 存在取消关联 -------DELETE FROM [dbo].[ORM_HouseTypeImgID] WHERE [HouseTypeImgID]
     * 删除户型图  -------UPDATE [dbo].[EST_HouseTypeImg] SET [IsDelete]=1, UpdateTime= GETDATE() WHERE [HouseTypeImgID]
     * 获取户型图关系------- B.[HouseID] FROM  [dbo].[ORM_House_HouseTypeImg] B WITH(NOLOCK)  WHERE B.[HouseTypeImgID]
     * 删除户型图关系 ------- DELETE FROM [dbo].[ORM_House_HouseTypeImg] WHERE [HouseID] IN
     * 取消是否关联户型图标识 -------UPDATE [EST_House] SET UpdateTime= GETDATE() ,[IsHouseTypeImgLinked] = 0 WHERE [HouseID] IN
     * 根据 HouseTypePrimary 删除 -------[dbo].[EST_HouseTypeImg],[dbo].[ORM_HouseTypeImgID]
     * DELETE FROM [dbo].[ORM_HouseTypeImgID] WHERE [HouseTypeImgID] IN (
     *         SELECT HouseTypeImgID  FROM [dbo].[EST_HouseTypeImg] WITH(NOLOCK) WHERE [HouseTypePrimary]= #{value}
     * 			);
     * UPDATE [dbo].[EST_HouseTypeImg] SET [IsDelete]=1, UpdateTime= GETDATE() WHERE [HouseTypePrimary]= #{value};
     * 添加户型图
     * INSERT INTO [dbo].[EST_HouseTypeImg]
     * 添加户型图关系
     * INSERT INTO [dbo].[ORM_HouseTypeImgID]
     *         ([HouseTypeImgID]
     *         ,[AplusHouseTypeImgKeyID])
     **/

    /**
     * 添加户型实勘图片，关联户型图
     *
     * 上海添加户型图 ORM_House_HouseTypeImg 房间的户型图关系不绑定，他们再楼盘字典绑定，所以调用houseTypeImg接口查询时，只传递housekeyid是找不到的
     **/
    public HdcApiDataResult<Boolean> addHouseTypeImgBySurvey(HdcAddHouseTypeImgBySurveyRequest request) {
        if (StringUtils.isEmpty(request.getHouseKeyId())) {
            return HdcApiDataResult.Fail(0x00000001, "房间标识不能为空！", false);
        }
        if (CollectionUtils.isEmpty(request.getKeyPaths())) {
            return HdcApiDataResult.Fail(0x00000002, "图片地址不能为空！", false);
        }
        for (HdcAddHouseTypeImgKeyPathRequest pathRequest : request.getKeyPaths()) {
            if (StringUtils.isEmpty(pathRequest.getImgPath())) {
                return HdcApiDataResult.Fail(0x00000012, "图片地址不能为空！", false);
            }
            if (StringUtils.isEmpty(pathRequest.getAPlusHouseTypeImgKeyID())) {
                return HdcApiDataResult.Fail(0x00000013, "A+图片标识不能为空！", false);
            }
        }
        if (StringUtils.isEmpty(request.getRoomNo())) {
            return HdcApiDataResult.Fail(0x00000003, "房间号不能为空！", false);
        }
        if (request.getGrade() == null) {
            return HdcApiDataResult.Fail(0x00000004, "实勘优先级不能为空！", false);
        }
        if (StringUtils.isEmpty(request.getUserNo()) || StringUtils.isEmpty(request.getUserName())) {
            return HdcApiDataResult.Fail(0x00000006, "修改人员信息不能为空！", false);
        }
        if (request.getGrade().equals(-1)) {
            return HdcApiDataResult.Fail(0x00000007, "租实勘的户型图无需处理！", true);
        }
        ORMHouseIDPo ormHouseId = houseDao.getOrmHouseId(request.getHouseKeyId());
        if (ormHouseId == null) {
            return HdcApiDataResult.Fail(0x00000014, "找不到A+中对应的房间！", false);
        }
        HousePo housePo = houseDao.getById(ormHouseId.getHouseID());
        if (housePo == null) {
            return HdcApiDataResult.Fail(0x00000014, "找不到A+中对应的房间！", false);
        }
        BuildingPo buildingPo = buildingDao.getById(housePo.getBuildingID());
        if (buildingPo == null) {
            return HdcApiDataResult.Fail(0x00000014, "找不到栋座信息！", false);
        }
        //获取栋座类型对象（住宅）
//        EnumItemCriteria enumItemCriteria = new EnumItemCriteria();
//        enumItemCriteria.setEnumName(HDCEnumConstants.BUILDING_TYPE);
//        List<EnumItemPo> listEnumItem = enumItemDao.searchByCriteria(enumItemCriteria);
//        Optional<EnumItemPo> enumItems = listEnumItem.stream()
//                .filter((x) -> x.getItemName().equals(StringConstants.ZHU_ZHAI))
//                .findFirst();
//        if (!enumItems.isPresent()) {
//            return HdcApiDataResult.Fail(0x00000016, "住宅类型字典筛选错误！", false);
//        }
//        if (!enumItems.get().getItemID().equals(buildingPo.getBuildingType())) {
//            return HdcApiDataResult.Fail(0x00000017, "该房间所属栋座不是住宅类型！", false);
//        }
        //楼层（2位）+房间号(2位数字)
        //楼层（2位）+房间号(1位字母)
        //房号规则是否支持批量新增验证
//        EnumItemCriteria roomNoRuleCriteria = new EnumItemCriteria();
//        roomNoRuleCriteria.setEnumName(HDCEnumConstants.ROOMNO_RULE);
//        List<EnumItemPo> roomNoRuleListEnumItem = enumItemDao.searchByCriteria(roomNoRuleCriteria);
//        Optional<EnumItemPo> roomNoRuleItems = roomNoRuleListEnumItem.stream().filter(i -> i.getItemID().equals(buildingPo.getRoomNoRule())).findFirst();
//        if (!roomNoRuleItems.isPresent()) {
//            return HdcApiDataResult.Fail(0x00000018, "栋座房号规则获取失败！", false);
//        }
//        EnumItemPo roomNoRuleItem = roomNoRuleItems.get();
//        if (roomNoRuleItem == null ||
//                (!roomNoRuleItem.getItemName().trim().equals("楼层（2位）+房间号(2位数字)")
//                        && !roomNoRuleItem.getItemName().trim().equals("楼层（2位）+房间号(1位字母)"))) {
//            return HdcApiDataResult.Fail(0x00000019, "该房间所属栋座房间号规则不属于楼层（2位）+房间号(2位数字)/房间号(1位字母)！", false);
//        }
//        int roomNoLength = roomNoRuleItem.getItemName().trim().equals("楼层（2位）+房间号(2位数字)") ? 4 : 3;
//        if (request.getRoomNo().length() != roomNoLength) {
//            return HdcApiDataResult.Fail(0x00000020, "入参房间号不符合规则：" +
//                    (roomNoLength == 4 ? "楼层（2位）+房间号(2位数字)" : "楼层（2位）+房间号(1位字母)") + "！", false);
//        }
        String mathRoom = request.getRoomNo().length() > 1 ? request.getRoomNo().substring(2) : request.getRoomNo();
        HouseTypeImgPo po = new HouseTypeImgPo();
        BeanUtils.copyProperties(housePo, po);
        po.setUserNo(request.getUserNo());
        po.setUserName(request.getUserName());
        //栋座名称+房号位-后1/2位作为楼盘管理
        po.setHouseTypeName(buildingPo.getBuildingName() + mathRoom);
        //栋座名称+房号位-后1/2位作为楼盘管理-户型图-户型名称
        po.setHouseTypePrimary(request.getHouseKeyId());
        po.setGrade(request.getGrade());
        po.setEstateID(buildingPo.getEstateID());
        po.setRoomNumber(request.getRoomNumber());
        po.setHallNumber(request.getHallNumber());
        po.setToiletNumber(request.getToiletNumber());
        po.setBalconyNumber(request.getBalconyNumber());
        po.setBuildingArea(request.getBuildingArea());
        po.setActualArea(request.getActualArea());
//        Integer count = houseDao.getHouseTypeByGradeCount(po.getGrade(), po.getHouseTypePrimary());
//        if (count > 0) {
//            return HdcApiDataResult.Fail(0x00000015, "已拥有更高的实勘优先级户型图！", false);
//        }
//        List<HousePo> housePoList = houseDao.searchAPlusEstTypeImage(buildingPo.getBuildingID(), roomNoLength, mathRoom);
//        if (CollectionUtils.isEmpty(housePoList)) {
//            return HdcApiDataResult.Fail(0x00000021, "未找到符合的房间列表！", false);
//        }
        List<HouseTypeImgPo> poList = new ArrayList<>();
        List<Long> houseTypeImgIdList = houseDao.getBatchId(StringConstants.HOUSE_Type_Image, request.getKeyPaths().size());
        int index = 0;
        List<HouseTypeAPlusImgPo> addHouseTypeAPlusImgList = new ArrayList<>();
        List<String> aplusHouseTypeImgKeys = new ArrayList<>();
        for (HdcAddHouseTypeImgKeyPathRequest pathRequest : request.getKeyPaths()) {
            HouseTypeImgPo poTemp = new HouseTypeImgPo();
            BeanUtils.copyProperties(po, poTemp);
            poTemp.setImgPath(pathRequest.getImgPath());
            poTemp.setHouseTypeImgID(houseTypeImgIdList.get(index));
            poList.add(poTemp);
            HouseTypeAPlusImgPo houseTypeAPlusImgPo = new HouseTypeAPlusImgPo();
            houseTypeAPlusImgPo.setHouseTypeImgID(houseTypeImgIdList.get(index));
            houseTypeAPlusImgPo.setAPlusHouseTypeImgKeyID(pathRequest.getAPlusHouseTypeImgKeyID());
            addHouseTypeAPlusImgList.add(houseTypeAPlusImgPo);
            aplusHouseTypeImgKeys.add(pathRequest.getAPlusHouseTypeImgKeyID());
            index++;
        }

//        if (poList.size() == 1) {
//            //删除历史户型图
//            houseDao.updateHouseTypeImageForAPlus(poList.get(0).getHouseTypePrimary());
//        }
        //获取aplusHouseTypeImgKey存在的数据
        //此处理是防止同步户型图时 因重复key导致失败
        List<Long> aplusHouseTypeImgKeyList = houseDao.getHouseTypeImgIDByAplusHouseTypeImgKey(aplusHouseTypeImgKeys);
        if (!CollectionUtils.isEmpty(aplusHouseTypeImgKeyList)) {
            houseDao.deleteAPlusHouseTypeImg(aplusHouseTypeImgKeyList);
            List<Long> houseIds = houseDao.getHouseIdByAplusHouseTypeImgKey(aplusHouseTypeImgKeyList);
            if (!CollectionUtils.isEmpty(houseIds)) {
                houseDao.deleteAPlusHouseTypeImgByHouseIds(houseIds);
            }
        }
        //根据 HouseTypePrimary 删除 [dbo].[EST_HouseTypeImg],[dbo].[ORM_HouseTypeImgID]
        houseDao.deleteHouseTypeImageForAPlusByhouseTypePrimary(po.getHouseTypePrimary());
        //添加户型图
        houseDao.addHouseTypeImageForAPlus(poList);
        houseDao.setAPlusHouseTypeImgIDList(addHouseTypeAPlusImgList);
        //单张修改关系 ，多张不修改
//        if (poList.size() == 1) {
//
//            //添加符合条件的房间关系
//            //house集合
//            List<Long> canUpdateHouseIds = housePoList.stream().map(x -> x.getHouseID()).collect(Collectors.toList());
//            //不能修改的
//            List<Long> canNotUpdateHouseIds = houseDao.getAPlusNotUpdateHouse(canUpdateHouseIds);
//            if (!CollectionUtils.isEmpty(canNotUpdateHouseIds)) {
//                for (Long removeid : canNotUpdateHouseIds) {
//                    canUpdateHouseIds.remove(removeid);
//                }
//            }
//            List<Long> deleteHouseTypeImg = new ArrayList<>();
//            for (HousePo va : housePoList) {
//                if (canUpdateHouseIds.contains(va.getHouseID())) {
//                    deleteHouseTypeImg.add(va.getHouseTypeImgID());
//                }
//            }
//            if (!CollectionUtils.isEmpty(canUpdateHouseIds)) {
//                //添加绑定ORM_House_HouseTypeImg
//                // houseDao.setAPlusHouseTypeImgLink(canUpdateHouseIds, poList.get(0).getHouseTypeImgID());
//            }
//            //添加ORM_HouseTypeImgID
//            houseDao.setAPlusHouseTypeImgID(addHouseTypeAPlusImgList.get(0).getHouseTypeImgID(), addHouseTypeAPlusImgList.get(0).getAPlusHouseTypeImgKeyID(), deleteHouseTypeImg);
//        } else {
//            //多张直接添加
//            houseDao.setAPlusHouseTypeImgIDList(addHouseTypeAPlusImgList);
//        }

        return HdcApiDataResult.Success(true);
    }

    public HdcApiDataResult<Boolean> updateHouseInfoForAplus(HdcUpdateHouseInfoRequest request) {
        if (StringUtils.isEmpty(request.getHouseKeyId())) {
            return HdcApiDataResult.Fail(0x00000001, "房间标识不能为空！", false);
        }
        if (StringUtils.isEmpty(request.getUpdateUserName())) {
            return HdcApiDataResult.Fail(0x00000003, "修改人不能为空！", false);
        }
        ORMHouseIDPo ormHouse = houseDao.getOrmHouseId(request.getHouseKeyId());
        if (ormHouse == null) {
            return HdcApiDataResult.Fail(0x00000004, "找不到A+中对应的房源！", false);
        }
        HousePo housePo = houseDao.getById(ormHouse.getHouseID());
        if (housePo == null) {
            return HdcApiDataResult.Fail(0x00000005, "找不到房间信息!", false);
        }
        EstatePo estatePo = estateDao.getById(housePo.getEstateID());
        if (estatePo == null) {
            return HdcApiDataResult.Fail(0x00000006, "找不到房间对应的楼盘!", false);
        }
        BuildingPo buildingPo = buildingDao.getById(housePo.getBuildingID());
        if (buildingPo == null) {
            return HdcApiDataResult.Fail(0x00000007, "找不到房间对应的栋座!", false);
        }


        UpdateHouseApulsPo updateHouseApulsPo = new UpdateHouseApulsPo();
        BeanUtils.copyProperties(request, updateHouseApulsPo);
        updateHouseApulsPo.setHouseId(housePo.getHouseID());
        if (!StringUtils.isEmpty(request.getDirectionKeyId())) {
            ORMEnumItemIDPo enumItemIDPo = enumItemDao.getOrmEnumItemId(request.getDirectionKeyId());
            if (enumItemIDPo != null) {
                updateHouseApulsPo.setDirection(enumItemIDPo.getItemID());
            }
        }
        int result = houseDao.updateHouseAplus(updateHouseApulsPo);
        if (result > -1) {
            String log = String.format("A+编辑[%s]%s-%s 栋座下%s房面积信息回写。建筑面积:%s,%s室%s厅",
                    estatePo.getEstateCode(), estatePo.getEstateName(), buildingPo.getBuildingName()
                    , housePo.getRoomNo(), updateHouseApulsPo.getBuildingArea(), updateHouseApulsPo.getRoomNumber(), updateHouseApulsPo.getHallNumber());
            operationLogService.insert(FunctionModuleEnum.EstateManager, OperationItemEnum.Room, OpertionTypeEnum.Change, request.getUpdateUserName(), log);
        }
        return HdcApiDataResult.Success(result > -1);
    }


    public HdcApiDataResult<String> addHouse(HdcAddHouseRequest request) {
        if (StringUtils.isEmpty(request.getBuildingKeyId()) || StringUtils.isEmpty(request.getRoomNo()) || StringUtils.isEmpty(request.getCreateUserName())) {
            return HdcApiDataResult.Fail(0x00000001, "栋座KeyId/房间号/创建人不能为空！", null);
        }
        ORMBuildingID ormBuildingID = buildingDao.getOrmBuildingId(request.getBuildingKeyId());
        if (ormBuildingID == null) {
            return HdcApiDataResult.Fail(0x00000002, "找不到A+中对应的栋座！", null);
        }
        EnumItemCriteria enumItemCriteria = new EnumItemCriteria();
        enumItemCriteria.setEnumName(HDCEnumConstants.BUILDING_TYPE);
        List<EnumItemPo> listEnumItem = enumItemDao.searchByCriteria(enumItemCriteria);
        BuildingPo buildingPo = buildingDao.getById(ormBuildingID.getBuildingID());
        if (buildingPo == null) {
            return HdcApiDataResult.Fail(0x00000003, "栋座未找到!", null);
        }
        HousePo housePo = new HousePo();
        BeanUtils.copyProperties(request, housePo);
        EstatePo estatePo = estateDao.getById(buildingPo.getEstateID());
        if (estatePo == null) {
            return HdcApiDataResult.Fail(0x00000004, "获取楼盘对象失败!", null);
        }
        housePo.setBuildingID(buildingPo.getBuildingID());
        housePo.setEstateID(estatePo.getEstateID());
        ArrayList<String> roomNoTempArr = new ArrayList<String>();
        roomNoTempArr.add(housePo.getRoomNo());
        Boolean recyclees = recycleBinDao.isHouseExitsRecycle(housePo.getBuildingID(), roomNoTempArr);
        if (recyclees) {
            return HdcApiDataResult.Fail(0x00000005, "当前房间已存在回收站当中，无法新增!", null);
        }
        //房号规则验证
        List<EnumItemPo> filterEnum = listEnumItem.stream().filter(x -> x.getItemName().equals(StringConstants.ZHU_ZHAI)).collect(Collectors.toList())
                .stream().filter(y -> y.getItemID().equals(buildingPo.getBuildingType())).collect(Collectors.toList());
        if (!CollectionUtils.isEmpty(filterEnum)) {
            {
                Integer roomNoRule = buildingPo.getRoomNoRule();
                if (housePo.getFloor() != null) {
                    BuildingFloorPo buildingFloorPo = buildingFloorDao.getBuildingFloorByFloorName(buildingPo.getBuildingID(), housePo.getFloor().toString());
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
                    return HdcApiDataResult.Fail(ResultCode.BuildingRoomNoRuleNotExists.getCode()
                            , ResultCode.BuildingRoomNoRuleNotExists.getMessage(), null);
                }
                roomNoRuleItem = roomNoRuleItems.get(0);
                if ((housePo.getIsSpecialRoomNo() == null || housePo.getIsSpecialRoomNo() == false)
                        && !StringUtils.isEmpty(roomNoRuleItem.getItemValue())
                        && !DataValidationUtils.isMatch(housePo.getRoomNo(), roomNoRuleItem.getItemValue())) {
                    return HdcApiDataResult.Fail(ResultCode.HouseNoError.getCode()
                            , ResultCode.HouseNoError.getMessage(), null);
                }
            }
        }
        UniqueHouseNoCriteria uniqueHouse = new UniqueHouseNoCriteria();
        uniqueHouse.setBuildingID(buildingPo.getBuildingID());
        uniqueHouse.setIncludedRoomNos(new ArrayList<>());
        uniqueHouse.getIncludedRoomNos().add(housePo.getRoomNo());
        uniqueHouse.setUnitName(housePo.getUnitName());

        Integer isExists = houseDao.isUniqueHouseNo(uniqueHouse);
        if (isExists > 0) {
            return HdcApiDataResult.Fail(ResultCode.HouseUniqueHouseNo.getCode()
                    , ResultCode.HouseUniqueHouseNo.getMessage(), null);
        }
        if (!StringUtils.isEmpty(housePo.getHouseRightName())) {
            //验证房间产证名是否唯一
            UniqueHouseNoCriteria uniqueHouseRightName = new UniqueHouseNoCriteria();
            uniqueHouseRightName.setBuildingID(buildingPo.getBuildingID());
            uniqueHouseRightName.setIncludedHouseRightNames(new ArrayList<>());
            String[] houseRightNameArray = housePo.getHouseRightName().split(",");
            uniqueHouseRightName.setIncludedHouseRightNames(Arrays.asList(houseRightNameArray));
            uniqueHouseRightName.setUnitName(housePo.getUnitName());

            Integer isExistsHouseRightName = houseDao.isUniqueHouseNo(uniqueHouseRightName);
            if (isExistsHouseRightName > 0) {
                return HdcApiDataResult.Fail(ResultCode.HouseUniqueHouseRightName.getCode()
                        , ResultCode.HouseUniqueHouseRightName.getMessage(), null);
            }
        }
        if (!StringUtils.isEmpty(request.getDirectionKeyId())) {
            ORMEnumItemIDPo directionOrm = enumItemDao.getOrmEnumItemId(request.getDirectionKeyId());
            if (directionOrm != null) {
                housePo.setDirection(directionOrm.getItemID());
            }
        }
        housePo.setCreateUserNo(request.getCreateUserNo());
        housePo.setCreateUserName(request.getCreateUserName());
        housePo.setUpdateUserNo(request.getUpdateUserNo());
        housePo.setUpdateUserName(request.getUpdateUserName());
        housePo.setCreateTime(new Date());
        housePo.setUpdateTime(new Date());
        HousePo result = houseDao.insert(housePo);
        if (result != null && result.getHouseID() > -1) {
            String log = String.format("A+ 新增%s-%s-%s房间%s。",
                    estatePo.getEstateCode(), estatePo.getEstateName(), buildingPo.getBuildingName()
                    , housePo.getRoomNo());
            operationLogService.insert(FunctionModuleEnum.EstateManager, OperationItemEnum.Room, OpertionTypeEnum.Add, request.getCreateUserName(), log);
            ORMHouseIDPo ormHouseIDPo = houseDao.getORMHouseIDByKeyId(result.getHouseID());
            if (ormHouseIDPo != null) {
                return HdcApiDataResult.Success(ormHouseIDPo.getAPlusID());
            }
        }
        return HdcApiDataResult.Fail(0x00000007, "新增房间失败!", null);
    }
}