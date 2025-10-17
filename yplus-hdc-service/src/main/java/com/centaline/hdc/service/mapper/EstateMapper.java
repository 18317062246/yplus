package com.centaline.hdc.service.mapper;

import com.centaline.hdc.entity.dto.request.estate.GetEstateImgReguest;
import com.centaline.hdc.entity.po.building.BatchBuildingFloorPo;
import com.centaline.hdc.entity.po.criteria.EstateAddressCriteria;
import com.centaline.hdc.entity.po.criteria.EstateCriteria;
import com.centaline.hdc.entity.po.criteria.HdcEstateHouseTypeImgCriteria;
import com.centaline.hdc.entity.po.enumItem.EnumItemPo;
import com.centaline.hdc.entity.po.estate.*;
import com.centaline.hdc.entity.po.house.HouseTypeImgPo;
import org.apache.ibatis.annotations.Param;
import org.springframework.stereotype.Repository;

import java.util.List;

/**
 * 小区
 * */
@Repository
public interface EstateMapper {
    /**
     * 获取单个信息
     */
    EstatePo getById(Integer estateId);

    /**
     * 删除楼盘
     */
    Integer deleteEstate(@Param("ids") List<Integer> list, @Param("userName") String userName, @Param("userNo") String userNo);

    /**
     * 删除楼盘到回收站
     */
    Integer trashEstate(@Param("ids") List<Integer> list, @Param("userName") String userName, @Param("userNo") String userNo);

    /**
     * 批量添加楼盘图片
     */
    List<Integer> batchInsertEstateImg(InsertEstateImgPo po);

    /**
     * 替换现有户型图
     */
    List<Integer> batchInsertHouseTypeImg(InsertHouseTypeImgPo po);

    /**
     * 判断楼盘是否存在
     */
    Integer existsEstate(@Param("cityId") Integer cityID, @Param("districtID") Integer districtID, @Param("estateName") String estateName, @Param("estateId") Integer estateId, @Param("isBigEstate") Boolean isBigEstate);

    /**
     * 根据学校id获取关联栋座的小区信息
     */
    List<EstateSchoolPo> getBuildingEstateBySchoolId(Integer schoolId);

    /**
     * 根据楼盘id获取楼盘小区图片 栋座图片信息
     */
    List<EstateImgPo> getEstateImgByEstateId(GetEstateImgReguest estateImgRequest);

    List<EstateImgPo> getEstateImgByAPlusID(String aPlusID);

    /**
     * 根据楼盘id获取楼盘小区默认图片 栋座图片信息
     */
    EstateImgPo getDefaultEstateImgByEstateId(Integer estateId);

    /**
     * 根据楼盘id获取行家楼盘 端口对应信息
     */
    List<EstatePeerCompanyEstatePo> getEstatePeerCompanyByEstateId(Integer estateId);


    /**
     * 根据楼盘id获取楼盘对应地铁线路 站点信息
     */
    List<EstateStationPo> getEstateStationByEstateId(Integer estateId);

    /**
     * 根据线路id 站点id获取地铁站点楼盘信息
     */
    List<EstateStationPo> getEstateStationByLineId(@Param("lineId") Integer lineId, @Param("stationId") Integer stationId);

    /**
     * 根据楼盘id获取户型图信息
     */
    List<HouseTypeImgPo> getHouseTypeImgByEstateId(Integer estateId);

    /**
     * 查找正在使用的户型图
     */
    List<Long> getInUseHouseTypeImgByEstateId(Integer estateId);

    /**
     * 根据keyid 获取houseid
     */
    EstateMappingPlusIDPo getORMEstateID(String keyId);

    /**
     * 添加楼盘
     */
    Integer addEstate(EstatePo t);

    /**
     * 根据楼盘id 更新楼盘信息
     */
    Integer updateById(EstatePo t);

    /**
     * 分页查询
     */
    List<EstatePo> searchByCriteria(EstateCriteria criteria);

    List<EstatePo> searchByCriteriaByShopZoneId(EstateCriteria criteria);

    List<EstatePo> searchByCriteriaByZoneId(EstateCriteria criteria);

    List<EstatePo> searchByCriteriaByOfficeZoneId(EstateCriteria criteria);


    /**
     * 根据楼盘EstateCode 集合查询楼盘信息
     */
    List<EstatePo> searchEstateByCode(EstateCriteria criteria);

    /**
     * 楼盘二级市场转三级市场
     */
    List<Integer> setMarketLevelToThreeByEstateId(@Param("estateIds") List<Integer> estateIds);

    /**
     * 楼盘二级市场转三级市场
     */
    Integer batchEditBuildingFloor(@Param("floorPos") List<BatchBuildingFloorPo> floorPos);


    /**
     * 计算栋座下房间数量
     */
    Integer calcBuildingNumber(@Param("estateIds") List<Integer> estateIds);

    Integer setEstatePublicState(@Param("estateIds") List<Integer> estateIds, @Param("isPublic") Boolean isPublic, @Param("userNo") String userNo, @Param("userName") String userName);

    /**
     * 批量转移楼盘区域
     */
    Integer transferEstate(@Param("estateIds") List<Integer> list, @Param("gscopeID") Integer gscopeID);

    /**
     * 删除户型图
     */
    Integer deleteHouseTypeImg(@Param("estateID") Integer estateID, @Param("allHouseTypeImg") List<Long> list, @Param("userName") String userName, @Param("userNo") String userNo);

    /**
     * 获取楼盘物业用途
     */
    List<EnumItemPo> getPropertyUsagesByEstateId(@Param("estateID") Integer estateID);

    /**
     * 更新楼盘学校
     */
    Boolean editEstateSchools(@Param("estateID") Integer estateID, @Param("schoolIds") List<Integer> schools);

    /**
     * 获取楼盘文书
     */
    List<EstateFilePo> getAllEstateFileByEstateId(@Param("estateID") Integer estateID);

    /**
     * 删除楼盘文书
     */
    Integer deleteEstateFile(@Param("estateFileID") Long estateFileID, @Param("userNo") String userNo, @Param("userName") String userName);

    /**
     * 添加楼盘文书
     */
    Integer addEstateFile(EstateFilePo po);

    /**
     * 是否包含楼盘优势
     */
    Integer containsEstateAdditionInfo(Integer estateID);

    /**
     * 添加楼盘优势
     */
    Integer addEstateAdvantage(@Param("estateID") Integer estateID, @Param("estateAdvantage") String estateAdvantage);

    /**
     * 修改楼盘优势
     */
    Integer updateEstateAdvantage(@Param("estateID") Integer estateID, @Param("estateAdvantage") String estateAdvantage);

    /**
     * 获取楼盘优势
     */
    String getEstateAdvantage(Integer estateID);

    /**
     * 获取关联楼盘
     */
    List<SimpleEstatePo> getSubEstateByParentId(@Param("estateId") Integer estateId, @Param("parentEstateId") Integer parentEstateId, @Param("isBigEstate") Integer isBigEstate);

    /*
     * @Author huzq
     * @Description  根据id批量获取
     * @Date 14:33 2022/10/8
     * @Param [estateIds]
     * @return java.util.List<com.centaline.hdc.entity.po.estate.EstatePo>
     **/
    List<EstatePo> getByIds(@Param("estateIds") List<Integer> estateIds);

    /**
     * 获取楼盘地址列表
     */
    List<EstateAddressPo> getEstateAddressByIds(@Param("estateIds") List<Integer> estateIds);

    /**
     * 判断楼盘地址是否存在
     */
    Integer existEstateAddress(String address);

    /**
     * 添加地址
     */
    Integer insertEstateAddress(String address);

    /**
     * 获取产权性质
     */
    List<Integer> getPropertyRightByEstateId(Integer estateId);

    /**
     * 搜索楼盘地址
     */
    List<EstateAddressPo> searchEstateAddress(EstateAddressCriteria criteria);


    /**
     * 转移楼盘图片
     */
    Integer transferEstateImages(@Param("sourceEstateId") Integer sourceEstateId, @Param("targetEstateId") Integer targetEstateId, @Param("imgTypes") List<Integer> imgTypes);

    /**
     * 转移户型图
     */
    Integer transferEstateImagesForHouseType(@Param("sourceEstateId") Integer sourceEstateId, @Param("targetEstateId") Integer targetEstateId);

    /**
     * 验证户型图是否被房间使用
     **/
    Integer checkHouseTypeImageUseHouse(Long houseTypeImgID);

    /**
     * 获取户型图信息 A+
     */
    List<HouseTypeImgPo> searchHouseTypeImgForEstate(HdcEstateHouseTypeImgCriteria search);

    /**
     * 判断楼盘是否存在 - 住宅战区
     */
    Integer existsEstateBusinessDistrictID(@Param("cityId") Integer cityID, @Param("businessDistrictID") Integer businessDistrictID, @Param("estateName") String estateName, @Param("isBigEstate") Boolean isBigEstate, @Param("estateId") Integer estateId);

    /**
     * 判断楼盘是否存在 - 商铺战区
     */
    Integer existsEstateShopDistrictID(@Param("cityId") Integer cityID, @Param("shopDistrictID") Integer shopDistrictID, @Param("estateName") String estateName, @Param("isBigEstate") Boolean isBigEstate, @Param("estateId") Integer estateId);

    /**
     * 判断楼盘是否存在 - 写字楼战区
     */
    Integer existsEstateOfficeDistrictID(@Param("cityId") Integer cityID, @Param("officeDistrictID") Integer officeDistrictID, @Param("estateName") String estateName, @Param("isBigEstate") Boolean isBigEstate, @Param("estateId") Integer estateId);
    /**
     * 修改端口房源
     */
    Integer updatePeerCompanyEstateById(@Param("estateID") Integer estateID, @Param("estatePeerCompanyEstates") List<EstatePeerCompanyEstatePo> estatePeerCompanyEstates);
}