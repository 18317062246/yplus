package com.centaline.hdc.service.dao.estate;

import com.baomidou.dynamic.datasource.annotation.DS;
import com.centaline.hdc.entity.po.house.*;
import com.github.pagehelper.PageHelper;
import com.github.pagehelper.PageInfo;
import com.centaline.hdc.entity.po.baseInfo.AuthorizedUserPo;
import com.centaline.hdc.service.utils.AuthUserUtils;
import com.centaline.hdc.entity.po.criteria.BatchTransferHouseCriteria;
import com.centaline.hdc.entity.po.criteria.HouseCriteria;
import com.centaline.hdc.entity.po.criteria.UniqueHouseNoCriteria;
import com.centaline.hdc.entity.po.estate.EstateHouseTypeImgPo;
import com.centaline.hdc.service.impl.IBaseDao;
import com.centaline.hdc.service.mapper.HouseMapper;
import org.apache.commons.lang3.StringUtils;
import org.springframework.stereotype.Component;

import javax.annotation.Resource;
import java.util.Date;
import java.util.List;

/**
 * 房间
 */
@Component
@DS("hdc")
public class HouseDao implements IBaseDao<HousePo, Long> {
    @Resource
    private HouseMapper houseMapper;
    @Resource
    private AuthUserUtils authUserUtils;

    @Override
    public HousePo insert(HousePo t) {
        t.setUpdateTime(new Date());
        if (StringUtils.isEmpty(t.getCreateUserName())) {
            AuthorizedUserPo authorizedUserPo = authUserUtils.getCurrentUserInfo();
            //DB走下面的字段
            t.setUpdateUserName(authorizedUserPo.getUserName());
            t.setUpdateUserNo(authorizedUserPo.getUserNo());
        }
        if (StringUtils.isEmpty(t.getHouseRightName())) {
            t.setHouseRightName(t.getRoomNo());
        }
        Long id = houseMapper.insert(t);
        t.setHouseID(id);
        return t;
    }

    @Override
    public Integer markForDelete(Long aLong) {
        return null;
    }

    @Override
    public Integer updateById(HousePo t) {
        t.setUpdateTime(new Date());
        //DB走下面的字段
        AuthorizedUserPo authorizedUserPo = authUserUtils.getCurrentUserInfo();
        t.setUpdateUserName(authorizedUserPo.getUserName());
        t.setUpdateUserNo(authorizedUserPo.getUserNo());

        if (StringUtils.isEmpty(t.getHouseRightName())) {
            t.setHouseRightName(t.getRoomNo());
        }
        return houseMapper.updateById(t);
    }

    @Override
    public HousePo getById(Long aLong) {
        return houseMapper.getById(aLong);
    }

    public List<HousePo> getByIds(List<Long> aLong) {
        return houseMapper.getByIds(aLong);
    }


    public List<String> isContractProperty(List<Long> houseIDs, List<Long> buildingIDs) {
        return houseMapper.isContractProperty(houseIDs, buildingIDs);
    }

    /**
     * 根据栋座id 锁定下面所有房间
     */
    public Integer lockHouseByBuildingId(Long buildingId) {
        return houseMapper.lockHouseByBuildingId(buildingId);
    }

    /**
     * 分页查询
     */
    public PageInfo<HousePo> searchByCriteria(HouseCriteria criteria) {
        PageHelper.startPage(criteria.getPageIndex(), criteria.getPageSize());
        List<HousePo> resultList = houseMapper.searchByCriteria(criteria);
        PageInfo<HousePo> pageResult = new PageInfo<HousePo>(resultList);
        return pageResult;
    }

    /**
     * 根据查询条件查询房间信息 不分页
     */
    public List<HousePo> searchHouseByEstateId(HouseCriteria criteria) {
        return houseMapper.searchHouseByEstateId(criteria);
    }

    /**
     * 批量生成房间
     */
    public List<Integer> batchGenerateHouse(GenerateHousePo house) {
        AuthorizedUserPo authorizedUserPo = authUserUtils.getCurrentUserInfo();
        house.setUserName(authorizedUserPo.getUserName());
        house.setUserNo(authorizedUserPo.getUserNo());
        return houseMapper.batchGenerateHouse(house);
    }

    /**
     * 删除房间
     */
    public Integer deleteHouse(List<Long> list) {
        AuthorizedUserPo authorizedUserPo = authUserUtils.getCurrentUserInfo();
        return houseMapper.deleteHouse(list, authorizedUserPo.getUserName(), authorizedUserPo.getUserNo());
    }

    /**
     * 批量锁定房间
     */
    public Integer batchSetLockHouse(Boolean isLock, List<Long> houseIds) {
        return houseMapper.batchSetLockHouse(isLock, houseIds);
    }

    /**
     * 批量设置一手房源
     */
    public Integer batchSetIsNewHouse(List<Long> houseIds) {
        return houseMapper.batchSetIsNewHouse(houseIds);
    }

    /**
     * 批量转移房间
     */
    public Integer batchTransferHouse(BatchTransferHouseCriteria creteria) {
        return houseMapper.batchTransferHouse(creteria);
    }

    /**
     * 合并房间
     */
    public Integer mergeHouse(Long houseId, Long originBuildingId, Integer estateID) {
        return houseMapper.mergeHouse(houseId, originBuildingId, estateID);
    }

    /**
     * 验证房号是否唯一
     */
    public Integer isUniqueHouseNo(UniqueHouseNoCriteria uniqueHouse) {
        return houseMapper.isUniqueHouseNo(uniqueHouse);
    }

    /**
     * 关联户型图
     */
    public Integer setHouseTypeImgLink(List<Long> houseIDs, Long houseTypeImgID, Byte marketLevel) {
        return houseMapper.setHouseTypeImgLink(houseIDs, houseTypeImgID, marketLevel);
    }

    /**
     * 取消户型图关联
     */
    public Integer cancelHouseTypeImgLink(List<Long> HouseIds) {
        return houseMapper.cancelHouseTypeImgLink(HouseIds);
    }

    /**
     * 查看关联户型图
     */
    public List<EstateHouseTypeImgPo> viewHouseTypeImgLink(Long houseId) {
        return houseMapper.viewHouseTypeImgLink(houseId);
    }

    /**
     * 批量修改房间信息
     */
    public Integer batchUpdateHouse(BatchUpdateHousePo house) {
        return houseMapper.batchUpdateHouseInfo(house);
    }

    /**
     * ///
     */
    public ORMHouseIDPo getOrmHouseId(String keyId) {
        return houseMapper.getOrmHouseId(keyId);
    }


    /**
     * 根据keyid集合 获取映射信息
     */
    public List<ORMHouseIDPo> getORMHouseIDByKeyIds(List<Long> list) {
        return houseMapper.getORMHouseIDByKeyIds(list);
    }


    /**
     * 根据房间id获取关联户型图，返回EST_HouseTypeImg类型
     */
    public List<HouseTypeImgPo> getHouseTypeImgs(Long houseId) {
        return houseMapper.getHouseTypeImgs(houseId);
    }


    /**
     * 获取栋座下的所有房源的单元名
     */
    public List<String> getUnitNamesByBuildingId(Long buildingId) {
        return houseMapper.getUnitNamesByBuildingId(buildingId);
    }

    /**
     * 获取是否大于该等级的户型图
     */
    public Integer getHouseTypeByGradeCount(Integer grade, String houseTypePrimary) {
        return houseMapper.getHouseTypeByGradeCount(grade, houseTypePrimary);
    }

    /**
     * 获取A+需要刷新户型图的房间列表
     */
    public List<HousePo> searchAPlusEstTypeImage(Long buildingID,
                                                 Integer roomLength,
                                                 String roomNoSub) {
        return houseMapper.searchAPlusEstTypeImage(buildingID, roomLength, roomNoSub);
    }

    /**
     * 批量获取houseid
     */
    public List<Long> getBatchId(String idType, Integer idCount) {
        return houseMapper.getBatchId(idType, idCount);
    }

    /**
     * 添加Aplus户型图
     */
    public Integer addHouseTypeImageForAPlus(List<HouseTypeImgPo> poList) {
        return houseMapper.addHouseTypeImageForAPlus(poList);
    }
    /**
     * 根据HouseTypePrimary标识删除户型图
     * */
    public Integer deleteHouseTypeImageForAPlusByhouseTypePrimary(String houseTypePrimary) {
        return houseMapper.deleteHouseTypeImageForAPlusByhouseTypePrimary(houseTypePrimary);
    }

    /**
     * 更新状态Aplus户型图
     */
    public Integer updateHouseTypeImageForAPlus(String houseTypePrimary) {
        return houseMapper.updateHouseTypeImageForAPlus(houseTypePrimary);
    }

    /**
     * 获取A+不能更新的房间ID
     */
    public List<Long> getAPlusNotUpdateHouse(List<Long> houseIds) {
        return houseMapper.getAPlusNotUpdateHouse(houseIds);
    }

    /**
     * 关联A+户型图
     */
    public Integer setAPlusHouseTypeImgLink(List<Long> houseIDs, Long houseTypeImgID) {
        return houseMapper.setAPlusHouseTypeImgLink(houseIDs, houseTypeImgID);
    }

    /**
     * 关联APlus 户型图
     */
    public Integer setAPlusHouseTypeImgID(Long houseTypeImgID, String aplusHouseTypeImgKeyID, List<Long> deleteHouseTypeImg) {
        return houseMapper.setAPlusHouseTypeImgID(houseTypeImgID, aplusHouseTypeImgKeyID, deleteHouseTypeImg);
    }

    public Integer setAPlusHouseTypeImgIDList(List<HouseTypeAPlusImgPo> addHouseTypeImg) {
        return houseMapper.setAPlusHouseTypeImgIDList(addHouseTypeImg);
    }


    /**
     * 根据栋座ID 获取房间名称
     */
    public List<SimpleHousePo> getSimpleHouseByBuildingId(Long buildingId) {
        return houseMapper.getSimpleHouseByBuildingId(buildingId);
    }


    /**
     * 批量修改房间号
     */
    public Integer batchUpdateHouseRoomNo(List<SimpleHousePo> poList) {
        AuthorizedUserPo authorizedUserPo = authUserUtils.getCurrentUserInfo();
        return houseMapper.batchUpdateHouseRoomNo(poList, authorizedUserPo.getUserNo(), authorizedUserPo.getUserName());
    }


    /**
     * 根据 AplusHouseTypeImgKeyID 获取房间号
     */
    public List<Long> getHouseTypeImgIDByAplusHouseTypeImgKey(List<String> imgKeys) {
        return houseMapper.getHouseTypeImgIDByAplusHouseTypeImgKey(imgKeys);
    }

    /**
     * 根据 AplusHouseTypeImgKeyID 删除户型图相关关系
     */
    public Integer deleteAPlusHouseTypeImg(List<Long> houseImgIds) {
        return houseMapper.deleteAPlusHouseTypeImg(houseImgIds);
    }

    /**
     * 获取HouseID 根据 HouseTypeImgKeyID
     */
    public List<Long> getHouseIdByAplusHouseTypeImgKey(List<Long> houseImgKeys) {
        return houseMapper.getHouseIdByAplusHouseTypeImgKey(houseImgKeys);
    }

    /**
     * /**
     * 获取获取HouseID 删除关系
     */
    public Integer deleteAPlusHouseTypeImgByHouseIds(List<Long> houseIds) {
        return houseMapper.deleteAPlusHouseTypeImgByHouseIds(houseIds);
    }
    /**
     *  A+修改房间信息
     */
    public Integer updateHouseAplus(UpdateHouseApulsPo updateHouseApulsPo) {
        return houseMapper.updateHouseAplus(updateHouseApulsPo);
    }
    /**
     * 根据keyid 获取映射信息
     */
    public ORMHouseIDPo getORMHouseIDByKeyId(Long houseId){
        return houseMapper.getORMHouseIDByKeyId(houseId);
    }
}