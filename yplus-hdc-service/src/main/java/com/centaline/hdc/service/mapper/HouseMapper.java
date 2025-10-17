package com.centaline.hdc.service.mapper;

import com.centaline.hdc.entity.po.criteria.BatchTransferHouseCriteria;
import com.centaline.hdc.entity.po.criteria.HouseCriteria;
import com.centaline.hdc.entity.po.criteria.UniqueHouseNoCriteria;
import com.centaline.hdc.entity.po.estate.EstateHouseTypeImgPo;
import com.centaline.hdc.entity.po.house.*;
import org.apache.ibatis.annotations.Param;
import org.springframework.stereotype.Repository;

import java.util.List;

/**
 * 房间
 * */
@Repository
public interface HouseMapper {
     List<String> isContractProperty(@Param("houseIDs") List<Long> houseIDs, @Param("buildingIDs") List<Long> buildingIDs);

     /**
      * 根据栋座id 锁定下面所有房间
      */
     Integer lockHouseByBuildingId(Long buildingId);

     HousePo getById(Long buildingId);

     List<HousePo> getByIds(@Param("houseIds") List<Long> aLong);

     Integer updateById(HousePo po);

     /**
      * 分页查询
      */
     List<HousePo> searchByCriteria(HouseCriteria criteria);


     /**
      * 根据查询条件查询房间信息 不分页
      */
     List<HousePo> searchHouseByEstateId(HouseCriteria criteria);

     /**
      * 添加house
      */
     Long insert(HousePo po);

     /**
      * 批量生成房间
      */
     List<Integer> batchGenerateHouse(GenerateHousePo po);

     /**
      * 删除房间
      */
     Integer deleteHouse(@Param("ids") List<Long> list, @Param("userName") String userName, @Param("userNo") String userNo);

     /**
      * 批量锁定房间
      */
     Integer batchSetLockHouse(@Param("isLock") Boolean isLock, @Param("houseIds") List<Long> houseIds);

     /**
      * 批量设置一手房源
      */
     Integer batchSetIsNewHouse(@Param("houseIds") List<Long> houseIds);

     /**
      * 批量转移房间
      */
     Integer batchTransferHouse(BatchTransferHouseCriteria creteria);

     /**
      * 合并房间
      */
     Integer mergeHouse(@Param("houseID") Long houseid, @Param("originBuildingId") Long originBuildingId, @Param("estateID") int estateID);

     /**
      * 验证房号是否唯一
      */
     Integer isUniqueHouseNo(UniqueHouseNoCriteria creteria);


     /**
      * 关联户型图
      */
     Integer setHouseTypeImgLink(@Param("houseIds") List<Long> houseIDs, @Param("houseTypeImgID") Long houseTypeImgID, @Param("marketLevel") Byte marketLevel);


     /**
      * 关联户型图
      */
     Integer cancelHouseTypeImgLink(@Param("houseIds") List<Long> houseIDs);

     /**
      * 查看关联户型图
      */
     List<EstateHouseTypeImgPo> viewHouseTypeImgLink(Long houseId);

     /**
      * 批量修改房间信息
      */
     Integer batchUpdateHouseInfo(BatchUpdateHousePo po);


     /**
      * 根据房间映射表查询栋座信息
      */
     ORMHouseIDPo getOrmHouseId(String keyid);

     /**
      * 根据keyid集合 获取映射信息
      */
     List<ORMHouseIDPo> getORMHouseIDByKeyIds(@Param("houseIds") List<Long> list);


     /**
      * 批量获取houseid
      */
     List<Long> getBatchId(@Param("idType") String idType, @Param("idCount") Integer idCount);

     /**
      * 根据房间id获取关联户型图，返回EST_HouseTypeImg类型
      */
     List<HouseTypeImgPo> getHouseTypeImgs(Long houseId);


     /**
      * 获取栋座下的所有房源的单元名
      */
     List<String> getUnitNamesByBuildingId(Long buildingId);

     /**
      * 批量导入新增
      */
     Integer batchInsert(@Param("houses") List<HousePo> houses, @Param("ormHouseIds") List<ORMHouseIDPo> ormHouseIds);

     /**
      * 获取是否大于该等级的户型图
      */
     Integer getHouseTypeByGradeCount(@Param("grade") Integer grade, @Param("houseTypePrimary") String houseTypePrimary);


     /**
      * 获取A+需要刷新户型图的房间列表
      */
     List<HousePo> searchAPlusEstTypeImage(@Param("buildingID") Long buildingID,
                                           @Param("roomLength") Integer roomLength,
                                           @Param("roomNoSub") String roomNoSub);


     /**
      * 添加Aplus户型图
      */
     Integer addHouseTypeImageForAPlus(@Param("poList") List<HouseTypeImgPo> poList);
     /**
      * 根据HouseTypePrimary标识删除户型图
      * */
     Integer deleteHouseTypeImageForAPlusByhouseTypePrimary(String houseTypePrimary);

     /**
      * 更新Aplus户型图
      */
     Integer updateHouseTypeImageForAPlus(String houseTypePrimary);

     /**
      * 获取A+不能更新的房间ID
      */
     List<Long> getAPlusNotUpdateHouse(@Param("houseIds") List<Long> houseIds);

     /**
      * 关联A+户型图
      */
     Integer setAPlusHouseTypeImgLink(@Param("houseIds") List<Long> houseIDs, @Param("houseTypeImgID") Long houseTypeImgID);

     /**
      * 关联APlus 户型图
      */
     Integer setAPlusHouseTypeImgID(@Param("houseTypeImgID") Long houseTypeImgID, @Param("aplusHouseTypeImgKeyID") String aplusHouseTypeImgKeyID, @Param("deleteHouseTypeImgIds") List<Long> deleteHouseTypeImg);

     /**
      * 关联APlus 户型图
      */
     Integer setAPlusHouseTypeImgIDList(@Param("addHouseTypeImg") List<HouseTypeAPlusImgPo> addHouseTypeImg);

     /**
      * 根据栋座ID 获取房间名称
      */
     List<SimpleHousePo> getSimpleHouseByBuildingId(Long buildingId);


     /**
      * 批量修改房间号
      */
     Integer batchUpdateHouseRoomNo(@Param("poList") List<SimpleHousePo> poList, @Param("userNo") String userNo, @Param("userName") String userName);


     /**
      * 根据 AplusHouseTypeImgKeyID 获取房间号
      */
     List<Long> getHouseTypeImgIDByAplusHouseTypeImgKey(@Param("imgKeys") List<String> imgKeys);


     /**
      * 根据 HouseTypeImgKeyID 删除户型图关系
      */
     Integer deleteAPlusHouseTypeImg(@Param("houseImgIds") List<Long> houseImgIds);

     /**
      * 获取HouseID 根据 HouseTypeImgKeyID
      */
     List<Long> getHouseIdByAplusHouseTypeImgKey(@Param("houseImgKeys") List<Long> houseImgKeys);
     /**
      *  获取获取HouseID 删除关系
      */
     Integer deleteAPlusHouseTypeImgByHouseIds(@Param("houseIds") List<Long> houseIds);
     /**
      *  A+修改房间信息
      */
     Integer updateHouseAplus(UpdateHouseApulsPo updateHouseApulsPo);

     /**
      * 根据keyid 获取映射信息
      */
     ORMHouseIDPo getORMHouseIDByKeyId(Long houseId);
}