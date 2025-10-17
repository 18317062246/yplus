package com.centaline.hdc.service.dubbo.estate;

import com.centaline.hdc.entity.dto.request.estate.*;
import com.centaline.hdc.entity.dto.response.estate.SearchEstateAddressResponse;
import com.centaline.hdc.entity.po.estate.*;
import com.centaline.hdc.service.handler.VerifyAPlusPermissions;
import com.github.pagehelper.PageInfo;
import com.centaline.hdc.dubbo.impl.estate.IEstateDubboService;
import com.centaline.hdc.entity.dto.DataResult;
import com.centaline.hdc.entity.dto.ResultCode;
import com.centaline.hdc.entity.dto.request.file.ImportEstateReguest;
import com.centaline.hdc.entity.dto.response.clean.ImportEstateResult;
import com.centaline.hdc.entity.po.baseInfo.AuthorizedUserPo;
import com.centaline.hdc.entity.po.house.HouseTypeImgPo;
import com.centaline.hdc.service.service.dubbo.APermissionService;
import com.centaline.hdc.service.service.estate.EstateService;
import com.centaline.hdc.service.utils.AuthUserUtils;
import org.apache.commons.lang3.StringUtils;
import org.apache.dubbo.config.annotation.DubboService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Component;
import org.springframework.util.CollectionUtils;
import org.springframework.util.ObjectUtils;

import java.util.List;

@Component
@DubboService(interfaceClass = IEstateDubboService.class)
public class EstateDubboService implements IEstateDubboService {

    @Autowired
    private EstateService estateService;

    @Autowired
    private APermissionService aPermissionService;

    @Autowired
    private AuthUserUtils authUserUtils;

    /**
     * 楼盘列表分页查询
     */
    @Override
    public DataResult<PageInfo<EstatePo>> searchEstate(SearchEstateRequest request) {
        if (request.getIsBigEstate() != null && request.getIsBigEstate()) {
            // 大盘管理
            if (!aPermissionService.verifyPermissions("nav.hdc.estate-big.manager")) {
                throw new RuntimeException(ResultCode.APlusUnauthorized.getCode().toString());
            }
            return DataResult.Success(estateService.searchEstate(request));
        }

        if (request.getIsEstateManage()) {
            // 楼盘管理
            if (aPermissionService.verifyPermissions("hdc.estate.manager-all.view")) {
                // 楼盘管理-查看-全部
                return DataResult.Success(estateService.searchEstate(request));
            }

            if (!aPermissionService.verifyPermissions("nav.hdc.estate.manager")) {
                throw new RuntimeException(ResultCode.APlusUnauthorized.getCode().toString());
            }
            AuthorizedUserPo userPo = authUserUtils.getCurrentUserInfo();
            if (!ObjectUtils.isEmpty(userPo)) {
                if (!ObjectUtils.isEmpty(userPo.getBusinessType()) && userPo.getBusinessType() == 1) {
                    request.setDepartmentKeyId(userPo.getDepartmentKeyId());
                    return DataResult.Success(estateService.searchByCriteriaByZoneId(request));
                } else if (!ObjectUtils.isEmpty(userPo.getBusinessType()) && userPo.getBusinessType() == 2) {
                    request.setDepartmentKeyId(userPo.getDepartmentKeyId());
                    return DataResult.Success(estateService.searchByCriteriaByShopZoneId(request));
                } else if (!ObjectUtils.isEmpty(userPo.getBusinessType()) && userPo.getBusinessType() == 3) {
                    request.setDepartmentKeyId(userPo.getDepartmentKeyId());
                    return DataResult.Success(estateService.searchByCriteriaByOfficeZoneId(request));
                }
            }
        } else {
            // 楼盘框架
            if (!aPermissionService.verifyPermissions("nav.hdc.estate.frame")) {
                throw new RuntimeException(ResultCode.APlusUnauthorized.getCode().toString());
            }
        }
        return DataResult.Success(estateService.searchEstate(request));
    }

    /**
     * 添加楼盘
     */
    @Override
    public DataResult<Boolean> addEstate(AddEstateRequest request) {
        if (request.getModel().getIsBigEstate()) {
            if (aPermissionService.verifyPermissions("hdc.estate-big.manager.add") == false) {
                throw new RuntimeException(ResultCode.APlusUnauthorized.getCode().toString());
            }
        } else if (aPermissionService.verifyPermissions("hdc.estate.manager.information.edit") == false) {
            throw new RuntimeException(ResultCode.APlusUnauthorized.getCode().toString());
        }
        return DataResult.Success(estateService.addEstate(request));
    }

    /**
     * 修改楼盘信息
     */
    @Override
    public DataResult<Boolean> editEstate(EditEstateRequest request) {
        if (request.getModel().getIsBigEstate()) {
            if (aPermissionService.verifyPermissions("hdc.estate-big.manager.edit") == false) {
                throw new RuntimeException(ResultCode.APlusUnauthorized.getCode().toString());
            }
        } else if (aPermissionService.verifyPermissions("hdc.estate.manager.information.edit") == false) {
            throw new RuntimeException(ResultCode.APlusUnauthorized.getCode().toString());
        }
        return DataResult.Success(estateService.editEstate(request));
    }


    /**
     * 根据楼盘id 获取楼盘信息
     */
    @Override
    public DataResult<EstatePo> getEstateById(GetEstateByIdRequest request) {
        return DataResult.Success(estateService.getEstateById(request));
    }

    /**
     * 批量转移楼盘区域
     */
    @Override
    public DataResult<Boolean> transferEstate(TransferEstateRequest request) {
        return DataResult.Success(estateService.transferEstate(request));
    }

    /**
     * 判断楼盘是否存在 存在true  不存在false
     */
    @Override
    public DataResult<Boolean> existsEstate(ExistsEstateRequest request) {
        return DataResult.Success(estateService.existsEstate(request));
    }

    /**
     * 根据线路id和站点id获取楼盘id
     */
    @Override
    public DataResult<List<Integer>> estateLine(EstateLineRequest request) {
        return DataResult.Success(estateService.estateLine(request));
    }

    /**
     * 删除楼盘
     */
    @Override
    public DataResult<Boolean> deleteEstate(DeleteEstateRequest request) {
        if (!CollectionUtils.isEmpty(request.getIds())) {
            GetEstateByIdRequest getEstateByIdRequest = new GetEstateByIdRequest();
            getEstateByIdRequest.setEstateId(request.getIds().get(0));
            EstatePo estatePo = estateService.getEstateById(getEstateByIdRequest);
            if (estatePo != null && estatePo.getIsBigEstate() != null && estatePo.getIsBigEstate()) {
                if (aPermissionService.verifyPermissions("hdc.estate-big.manager.delete") == false) {
                    throw new RuntimeException(ResultCode.APlusUnauthorized.getCode().toString());
                }
            } else if (aPermissionService.verifyPermissions("hdc.estate.manager.information.edit") == false) {
                throw new RuntimeException(ResultCode.APlusUnauthorized.getCode().toString());
            }
        }

        return DataResult.Success(estateService.deleteEstate(request));
    }

    /**
     * 批量添加小区 栋座图片
     */
    @Override
    @VerifyAPlusPermissions(code = "hdc.estate.manager.images.edit")
    public DataResult<Boolean> addEstateImg(AddEstateImgRequest request) {
        return DataResult.Success(estateService.addEstateImg(request));
    }

    /**
     * 添加小区 图片
     */
    @Override
    @VerifyAPlusPermissions(code = "hdc.estate.manager.images.edit")
    public DataResult<Boolean> addSingleEstateImg(AddSingleEstateImgRequest request) {
        return DataResult.Success(estateService.addSingleEstateImg(request));
    }

    /**
     * 替换现有户型图 图片
     */
    @Override
    @VerifyAPlusPermissions(code = "hdc.estate.manager.images.edit")
    public DataResult<Boolean> addHouseTypeImg(AddHouseTypeImgRequest request) {
        return DataResult.Success(estateService.addHouseTypeImg(request));
    }

    /**
     * 添加户型图 图片
     */
    @Override
    @VerifyAPlusPermissions(code = "hdc.estate.manager.images.edit")
    public DataResult<Boolean> addSingleHouseTypeImg(AddSingleHouseTypeImgRequest request) {
        return DataResult.Success(estateService.addSingleHouseTypeImg(request));
    }

    /**
     * 根据楼盘id获取小区图 栋座图
     */
    @Override
    public DataResult<List<EstateImgPo>> getEstateImg(GetEstateImgReguest request) {
        return DataResult.Success(estateService.getEstateImg(request));
    }

    /**
     * 根据楼盘id获取户型图
     */
    @Override
    public DataResult<List<HouseTypeImgPo>> getHouseTypeImg(GetHouseTypeImgReguest request) {
        return DataResult.Success(estateService.getHouseTypeImg(request));
    }

    /**
     * 根据EstaeKeyId 获取estateid
     */
    @Override
    public DataResult<EstateMappingPlusIDPo> estateKeyId(EstateKeyIdRequest request) {
        return DataResult.Success(estateService.estateKeyId(request));
    }

    /**
     * 设置楼盘Public
     */
    @Override
    public DataResult<Boolean> setEstatePublicState(SetEstatePublicStateRequest request) {
        return DataResult.Success(estateService.setEstatePublicState(request));
    }

    /**
     * 楼盘二级市场转三级市场
     */
    @Override
    public DataResult<Boolean> setMarketLevelToThreeByEstateId(SetMarketLevelToThreeByEstateIdRequest request) {
        return DataResult.Success(estateService.setMarketLevelToThreeByEstateId(request));
    }

    /**
     * 检查导入楼盘
     */
    @Override
    public DataResult<Boolean> checkImportEstate(CheckImportEstateReguest request) {
        String message = estateService.checkImportEstate(request);
        if (StringUtils.isEmpty(message)) {
            return DataResult.Success(true);
        }
        return DataResult.Fail(ResultCode.Fail.getCode(), message, false);
    }

    /**
     * 导入楼盘 ImportEstate
     */
    @Override
    public DataResult<ImportEstateResult> importEstate(ImportEstateReguest request) {
        return DataResult.Success(estateService.importEstate(request));
    }

    /**
     * 根据小区ID获取学校列表
     */
    @Override
    public DataResult<List<EstateSchoolPo>> getEstateSchoolByEstateId(GetEstateSchoolByEstateIdRequest request) {
        return DataResult.Success(estateService.getEstateSchoolByEstateId(request));
    }

    /**
     * 编辑楼盘学校列表
     */
    @Override
    @VerifyAPlusPermissions(code = "hdc.estate.manager.info-school.edit")
    public DataResult<Boolean> editEstateSchools(EditEstateSchoolRequest request) {
        return DataResult.Success(estateService.editEstateSchools(request));
    }

    /**
     * 新增楼盘学校列表
     */
    @Override
    @VerifyAPlusPermissions(code = "hdc.estate.manager.info-school.edit")
    public DataResult<Boolean> addEstateSchools(AddEstateSchoolRequest request) {
        return DataResult.Success(estateService.addEstateSchools(request));
    }

    /**
     * 删除楼盘学校列表
     */
    @Override
    @VerifyAPlusPermissions(code = "hdc.estate.manager.info-school.edit")
    public DataResult<Boolean> deleteEstateSchools(DeleteEstateSchoolRequest request) {
        return DataResult.Success(estateService.deleteEstateSchools(request));
    }

    /**
     * 添加楼盘文书
     */
    @Override
    @VerifyAPlusPermissions(code = "hdc.estate.manager.info-school.edit")
    public DataResult<Boolean> addEstateFile(AddEstateFileRequest request) {
        return DataResult.Success(estateService.addEstateFile(request));
    }

    /**
     * 删除楼盘文书
     */
    @Override
    @VerifyAPlusPermissions(code = "hdc.estate.manager.info-school.edit")
    public DataResult<Boolean> deleteEstateFile(DeleteEstateFileRequest request) {
        return DataResult.Success(estateService.deleteEstateFile(request));
    }

    /**
     * 获取楼盘文书
     */
    @Override
    public DataResult<List<EstateFilePo>> getEstateFileByEstateId(GetAllEstateFileRequest request) {
        return DataResult.Success(estateService.getAllEstateFileByEstateId(request));
    }


    /**
     * 添加/修改楼盘优势
     */
    @Override
    @VerifyAPlusPermissions(code = "hdc.estate.manager.info-school.edit")
    public DataResult<Boolean> addOrUpdateEstateAdvantage(AddOrUpdateEstateAdvantageRequest request) {
        return DataResult.Success(estateService.addOrUpdateEstateAdvantage(request));
    }

    /**
     * 获取楼盘优势
     */
    @Override
    public DataResult<String> getEstateAdvantage(GetEstateAdvantageRequest request) {
        return DataResult.Success(estateService.getEstateAdvantage(request));
    }


    /**
     * 查看地址是否存在
     */
    @Override
    public DataResult<Boolean> existEstateAddress(String address) {
        Integer response = estateService.existEstateAddress(address);
        return DataResult.Success(response > 0);
    }

    /**
     * 判断子盘是否使用过该地址
     */
    @Override
    public DataResult<Boolean> checkSubEstateUseAddress(CheckSubEstateUseAddressRequest request) {
        return DataResult.Success(estateService.checkSubEstateUseAddress(request));
    }

    /**
     * 地址筛选下拉
     */
    @Override
    public DataResult<SearchEstateAddressResponse> searchEstateAddress(SearchEstateAddressRequest request) {
        SearchEstateAddressResponse response = new SearchEstateAddressResponse();
        response.setEstateAddressPoList(estateService.searchEstateAddress(request));
        return DataResult.Success(response);
    }

    /**
     * 转移楼盘图片
     */
    @Override
    public DataResult<Boolean> transferEstateImages(TransferEstateImagesRequest request) {
        Boolean response = estateService.transferEstateImages(request);
        return DataResult.Success(response);
    }

    /**
     * 验证户型图是否有房间使用
     */
    @Override
    public DataResult<Boolean> checkHouseTypeImageUseHouse(CheckHouseTypeImageUseHouseRequest request){
        Boolean response = estateService.checkHouseTypeImageUseHouse(request);
        return DataResult.Success(response);
    }
    /**
     * 编辑行家楼盘
     */
    @Override
    @VerifyAPlusPermissions(code = "hdc.estate.manager.port-property.edit")
    public DataResult<Boolean> EditPeerCompanyEstateById(EditPeerCompanyEstateRequest request) {
        return DataResult.Success(estateService.EditPeerCompanyEstateById(request));
    }
}