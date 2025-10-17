package com.centaline.hdc.dubbo.impl.estate;

import com.centaline.hdc.entity.dto.request.estate.*;
import com.centaline.hdc.entity.dto.response.estate.SearchEstateAddressResponse;
import com.centaline.hdc.entity.po.estate.*;
import com.github.pagehelper.PageInfo;
import com.centaline.hdc.entity.dto.DataResult;
import com.centaline.hdc.entity.dto.request.file.ImportEstateReguest;
import com.centaline.hdc.entity.dto.response.clean.ImportEstateResult;
import com.centaline.hdc.entity.po.house.HouseTypeImgPo;

import java.util.List;

/**
 * 楼盘服务
 * */
public interface IEstateDubboService {

    /**
     * 楼盘列表分页查询
     */

    DataResult<PageInfo<EstatePo>> searchEstate(SearchEstateRequest request);

    /**
     * 添加楼盘
     */

    DataResult<Boolean> addEstate(AddEstateRequest request);

    /**
     * 修改楼盘信息
     */

    DataResult<Boolean> editEstate(EditEstateRequest request);


    /**
     * 根据楼盘id 获取楼盘信息
     */

    DataResult<EstatePo> getEstateById(GetEstateByIdRequest request);

    /**
     * 批量转移楼盘区域
     */

    DataResult<Boolean> transferEstate(TransferEstateRequest request);

    /**
     * 判断楼盘是否存在 存在true  不存在false
     */

    DataResult<Boolean> existsEstate(ExistsEstateRequest request);

    /**
     * 根据线路id和站点id获取楼盘id
     */

    DataResult<List<Integer>> estateLine(EstateLineRequest request);

    /**
     * 删除楼盘
     */

    DataResult<Boolean> deleteEstate(DeleteEstateRequest request);

    /**
     * 批量添加小区 栋座图片
     */

    DataResult<Boolean> addEstateImg(AddEstateImgRequest request);

    /**
     * 添加小区 图片
     */

    DataResult<Boolean> addSingleEstateImg(AddSingleEstateImgRequest request);

    /**
     * 替换现有户型图 图片
     */

    DataResult<Boolean> addHouseTypeImg(AddHouseTypeImgRequest request);

    /**
     * 添加户型图 图片
     */

    DataResult<Boolean> addSingleHouseTypeImg(AddSingleHouseTypeImgRequest request);

    /**
     * 根据楼盘id获取小区图 栋座图
     */

    DataResult<List<EstateImgPo>> getEstateImg(GetEstateImgReguest request);

    /**
     * 根据楼盘id获取户型图
     */

    DataResult<List<HouseTypeImgPo>> getHouseTypeImg(GetHouseTypeImgReguest request);

    /**
     * 根据EstaeKeyId 获取estateid
     */
    DataResult<EstateMappingPlusIDPo> estateKeyId(EstateKeyIdRequest request);


    /**
     * 设置楼盘Public
     */
    DataResult<Boolean> setEstatePublicState(SetEstatePublicStateRequest request);

    /**
     * 楼盘二级市场转三级市场
     */
    DataResult<Boolean> setMarketLevelToThreeByEstateId(SetMarketLevelToThreeByEstateIdRequest request);

    /**
     * 检查导入楼盘
     */
    DataResult<Boolean> checkImportEstate(CheckImportEstateReguest request);

    /**
     * 导入楼盘 ImportEstate
     */
    DataResult<ImportEstateResult> importEstate(ImportEstateReguest request);

    /**
     * 根据小区ID获取学校列表
     */
    DataResult<List<EstateSchoolPo>> getEstateSchoolByEstateId(GetEstateSchoolByEstateIdRequest request);

    /**
     * 编辑楼盘学校列表
     */
    DataResult<Boolean> editEstateSchools(EditEstateSchoolRequest request);

    /**
     * 新增楼盘学校列表
     */
    DataResult<Boolean> addEstateSchools(AddEstateSchoolRequest request);

    /**
     * 删除楼盘学校列表
     */
    DataResult<Boolean> deleteEstateSchools(DeleteEstateSchoolRequest request);

    /**
     * 添加楼盘文书
     */

    DataResult<Boolean> addEstateFile(AddEstateFileRequest request);

    /**
     * 删除楼盘文书
     */

    DataResult<Boolean> deleteEstateFile(DeleteEstateFileRequest request);

    /**
     * 获取楼盘文书
     */

    DataResult<List<EstateFilePo>> getEstateFileByEstateId(GetAllEstateFileRequest request);

    /**
     * 添加/修改楼盘优势
     */

    DataResult<Boolean> addOrUpdateEstateAdvantage(AddOrUpdateEstateAdvantageRequest request);

    /**
     * 获取楼盘优势
     */
    DataResult<String> getEstateAdvantage(GetEstateAdvantageRequest request);


    /**
     * 查看地址是否存在
     */
    DataResult<Boolean> existEstateAddress(String address);

    /**
     * 判断子盘是否使用过该地址
     */
    DataResult<Boolean> checkSubEstateUseAddress(CheckSubEstateUseAddressRequest request);

    /**
     * 楼盘地址搜索下拉
     */
    DataResult<SearchEstateAddressResponse> searchEstateAddress(SearchEstateAddressRequest request);
    /**
     * 转移楼盘图片
     */
    DataResult<Boolean> transferEstateImages(TransferEstateImagesRequest request);

    /**
     * 验证户型图是否有房间使用
     */
    DataResult<Boolean> checkHouseTypeImageUseHouse(CheckHouseTypeImageUseHouseRequest request);
    /**
     * 编辑行家楼盘
     */
    DataResult<Boolean> EditPeerCompanyEstateById(EditPeerCompanyEstateRequest request);


}