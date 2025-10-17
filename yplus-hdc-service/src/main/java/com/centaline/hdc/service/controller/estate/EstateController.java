package com.centaline.hdc.service.controller.estate;

import com.centaline.hdc.entity.dto.request.estate.*;
import com.centaline.hdc.entity.po.estate.*;
import com.github.pagehelper.PageInfo;
import com.centaline.hdc.entity.dto.DataResult;
import com.centaline.hdc.entity.dto.ResultCode;
import com.centaline.hdc.entity.dto.request.file.ImportEstateReguest;
import com.centaline.hdc.entity.dto.response.clean.ImportEstateResult;
import com.centaline.hdc.entity.po.house.HouseTypeImgPo;
import com.centaline.hdc.service.service.dubbo.APermissionService;
import com.centaline.hdc.service.service.estate.EstateService;
import io.swagger.annotations.Api;
import io.swagger.annotations.ApiOperation;
import lombok.extern.slf4j.Slf4j;
import org.apache.commons.lang3.StringUtils;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Controller;
import org.springframework.util.CollectionUtils;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.ResponseBody;

import java.util.List;

/**
 * 楼盘服务
 * */
@Slf4j
@Controller
@RequestMapping("estate")
@Api(tags="楼盘")
public class EstateController {

    @Autowired
    private EstateService estateService;
    @Autowired
    private APermissionService aPermissionService;



    /**
     * 楼盘列表分页查询
     */
    @ApiOperation(value = "楼盘列表分页查询")
    @PostMapping("searchEstate")
    @ResponseBody
    public DataResult<PageInfo<EstatePo>> searchEstate(@RequestBody SearchEstateRequest request) {
        if (request.getIsBigEstate() != null && request.getIsBigEstate()) {
            if (aPermissionService.verifyPermissions("nav.hdc.estate-big.manager") == false) {
                throw new RuntimeException(ResultCode.APlusUnauthorized.getCode().toString());
            }
        } else if (aPermissionService.verifyPermissions("nav.hdc.estate.manager") == false) {
            throw new RuntimeException(ResultCode.APlusUnauthorized.getCode().toString());
        }
        return DataResult.Success(estateService.searchEstate(request));
    }

    /**
     * 添加楼盘
     */
    @ApiOperation(value = "添加楼盘")
    @PostMapping("addEstate")
    @ResponseBody
    public DataResult<Boolean> addEstate(@RequestBody AddEstateRequest request) {
        if (request.getModel().getIsBigEstate() != null && request.getModel().getIsBigEstate()) {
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
    @ApiOperation(value = "修改楼盘信息")
    @PostMapping("editEstate")
    @ResponseBody
    public DataResult<Boolean> editEstate(@RequestBody EditEstateRequest request) {
        if (request.getModel().getIsBigEstate() != null && request.getModel().getIsBigEstate()) {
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
    @ApiOperation(value = "根据楼盘id 获取楼盘信息")
    @PostMapping("getEstateById")
    @ResponseBody
    public DataResult<EstatePo> getEstateById(@RequestBody GetEstateByIdRequest request) {
        return DataResult.Success(estateService.getEstateById(request));
    }

    /**
     * 批量转移楼盘区域
     */
    @ApiOperation(value = "批量转移楼盘区域")
    @PostMapping("transferEstate")
    @ResponseBody
    public DataResult<Boolean> transferEstate(@RequestBody TransferEstateRequest request) {
        return DataResult.Success(estateService.transferEstate(request));
    }

    /**
     * 判断楼盘是否存在 存在true  不存在false
     */
    @ApiOperation(value = "判断楼盘是否存在 存在true  不存在false")
    @PostMapping("existsEstate")
    @ResponseBody
    public DataResult<Boolean> existsEstate(@RequestBody ExistsEstateRequest request) {
        return DataResult.Success(estateService.existsEstate(request));
    }

    /**
     * 根据线路id和站点id获取楼盘id
     */
    @ApiOperation(value = "根据线路id和站点id获取楼盘id")
    @PostMapping("estateLine")
    @ResponseBody
    public DataResult<List<Integer>> estateLine(@RequestBody EstateLineRequest request) {
        return DataResult.Success(estateService.estateLine(request));
    }

    /**
     * 删除楼盘
     */
    @ApiOperation(value = "删除楼盘")
    @PostMapping("deleteEstate")
    @ResponseBody
    public DataResult<Boolean> deleteEstate(@RequestBody DeleteEstateRequest request) {
        if(!CollectionUtils.isEmpty(request.getIds())) {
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
    @ApiOperation(value = "批量添加小区 栋座图片")
    @PostMapping("addEstateImg")
    @ResponseBody
    public DataResult<Boolean> addEstateImg(@RequestBody AddEstateImgRequest request) {
        if (aPermissionService.verifyPermissions("hdc.estate.manager.images.edit") == false) {
            throw new RuntimeException(ResultCode.APlusUnauthorized.getCode().toString());
        }
        return DataResult.Success(estateService.addEstateImg(request));
    }

    /**
     * 添加小区 图片
     */
    @ApiOperation(value = "添加小区图 图片")
    @PostMapping("addSingleEstateImg")
    @ResponseBody
    public DataResult<Boolean> addSingleEstateImg(@RequestBody AddSingleEstateImgRequest request) {
        if (aPermissionService.verifyPermissions("hdc.estate.manager.images.edit") == false) {
            throw new RuntimeException(ResultCode.APlusUnauthorized.getCode().toString());
        }
        return DataResult.Success(estateService.addSingleEstateImg(request));
    }

    /**
     * 替换现有户型图 图片
     */
    @ApiOperation(value = "替换现有户型图 图片")
    @PostMapping("addHouseTypeImg")
    @ResponseBody
    public DataResult<Boolean> addHouseTypeImg(@RequestBody AddHouseTypeImgRequest request) {
        if (aPermissionService.verifyPermissions("hdc.estate.manager.images.edit") == false) {
            throw new RuntimeException(ResultCode.APlusUnauthorized.getCode().toString());
        }
        return DataResult.Success(estateService.addHouseTypeImg(request));
    }

    /**
     * 添加户型图 图片
     */
    @ApiOperation(value = "添加户型图 图片")
    @PostMapping("addSingleHouseTypeImg")
    @ResponseBody
    public DataResult<Boolean> addSingleHouseTypeImg(@RequestBody AddSingleHouseTypeImgRequest request) {
        if (aPermissionService.verifyPermissions("hdc.estate.manager.images.edit") == false) {
            throw new RuntimeException(ResultCode.APlusUnauthorized.getCode().toString());
        }
        return DataResult.Success(estateService.addSingleHouseTypeImg(request));
    }

    /**
     * 根据楼盘id获取小区图 栋座图
     */
    @ApiOperation(value = "根据楼盘id获取小区图 栋座图")
    @PostMapping("getEstateImg")
    @ResponseBody
    public DataResult<List<EstateImgPo>> getEstateImg(@RequestBody GetEstateImgReguest request) {
        return DataResult.Success(estateService.getEstateImg(request));
    }

    /**
     * 根据楼盘id获取户型图
     */
    @ApiOperation(value = "根据楼盘id获取户型图")
    @PostMapping("getHouseTypeImg")
    @ResponseBody
    public DataResult<List<HouseTypeImgPo>> getHouseTypeImg(@RequestBody GetHouseTypeImgReguest request) {
        return DataResult.Success(estateService.getHouseTypeImg(request));
    }

    /**
     * 根据EstaeKeyId 获取estateid
     */
    @ApiOperation(value = "根据EstaeKeyId 获取estateid")
    @PostMapping("estateKeyId")
    @ResponseBody
    public DataResult<EstateMappingPlusIDPo> estateKeyId(@RequestBody EstateKeyIdRequest request) {
        return DataResult.Success(estateService.estateKeyId(request));
    }

    @ApiOperation(value = "设置楼盘Public")
    @PostMapping("setEstatePublicState")
    @ResponseBody
    public DataResult<Boolean> setEstatePublicState(@RequestBody SetEstatePublicStateRequest request) {
        return DataResult.Success(estateService.setEstatePublicState(request));
    }

    @ApiOperation(value = "楼盘二级市场转三级市场")
    @PostMapping("setMarketLevelToThreeByEstateId")
    @ResponseBody
    public DataResult<Boolean> setMarketLevelToThreeByEstateId(@RequestBody SetMarketLevelToThreeByEstateIdRequest request) {
        return DataResult.Success(estateService.setMarketLevelToThreeByEstateId(request));
    }


    @ApiOperation(value = "检查导入楼盘")
    @PostMapping("checkImportEstate")
    @ResponseBody
    public DataResult<Boolean> checkImportEstate(@RequestBody CheckImportEstateReguest request) {
        String message = estateService.checkImportEstate(request);
        if (StringUtils.isEmpty(message)) {
            return DataResult.Success(true);
        }
        return DataResult.Fail(ResultCode.Fail.getCode(), message, false);
    }

    /**
     * 导入楼盘 ImportEstate
     */
    @ApiOperation(value = "导入楼盘")
    @PostMapping("importEstate")
    @ResponseBody
    public DataResult<ImportEstateResult> importEstate(@RequestBody ImportEstateReguest request) {
        return DataResult.Success(estateService.importEstate(request));
    }

    /**
     * 根据小区ID获取学校列表
     */
    @ApiOperation(value = "根据小区ID获取学校列表")
    @PostMapping("getEstateSchoolByEstateId")
    @ResponseBody
    public DataResult<List<EstateSchoolPo>> getEstateSchoolByEstateId(@RequestBody GetEstateSchoolByEstateIdRequest request) {
        return DataResult.Success(estateService.getEstateSchoolByEstateId(request));
    }

    /**
     * 编辑楼盘学校列表
     */
    @ApiOperation(value = "编辑楼盘学校列表")
    @PostMapping("editEstateSchools")
    @ResponseBody
    public DataResult<Boolean> editEstateSchools(@RequestBody EditEstateSchoolRequest request) {
        if (aPermissionService.verifyPermissions("hdc.estate.manager.info-school.edit") == false) {
            throw new RuntimeException(ResultCode.APlusUnauthorized.getCode().toString());
        }
        return DataResult.Success(estateService.editEstateSchools(request));
    }

    /**
     * 新增楼盘学校列表
     */
    @ApiOperation(value = "新增楼盘学校列表")
    @PostMapping("addEstateSchool")
    @ResponseBody
    public DataResult<Boolean> addEstateSchools(@RequestBody AddEstateSchoolRequest request) {
        if (aPermissionService.verifyPermissions("hdc.estate.manager.info-school.edit") == false) {
            throw new RuntimeException(ResultCode.APlusUnauthorized.getCode().toString());
        }
        return DataResult.Success(estateService.addEstateSchools(request));
    }

    /**
     * 删除楼盘学校列表
     */
    @ApiOperation(value = "删除楼盘学校列表")
    @PostMapping("deleteEstateSchool")
    @ResponseBody
    public DataResult<Boolean> deleteEstateSchools(@RequestBody DeleteEstateSchoolRequest request) {
        if (aPermissionService.verifyPermissions("hdc.estate.manager.info-school.edit") == false) {
            throw new RuntimeException(ResultCode.APlusUnauthorized.getCode().toString());
        }
        return DataResult.Success(estateService.deleteEstateSchools(request));
    }

    /**
     * 添加楼盘文书
     */
    @ApiOperation(value = "添加楼盘文书")
    @PostMapping("addEstateFile")
    @ResponseBody
    public DataResult<Boolean> addEstateFile(@RequestBody AddEstateFileRequest request) {
        if (aPermissionService.verifyPermissions("hdc.estate.manager.brochure.edit") == false) {
            throw new RuntimeException(ResultCode.APlusUnauthorized.getCode().toString());
        }
        return DataResult.Success(estateService.addEstateFile(request));
    }

    /**
     * 删除楼盘文书
     */
    @ApiOperation(value = "删除楼盘文书")
    @PostMapping("deleteEstateFile")
    @ResponseBody
    public DataResult<Boolean> deleteEstateFile(@RequestBody DeleteEstateFileRequest request) {
        if (aPermissionService.verifyPermissions("hdc.estate.manager.brochure.edit") == false) {
            throw new RuntimeException(ResultCode.APlusUnauthorized.getCode().toString());
        }
        return DataResult.Success(estateService.deleteEstateFile(request));
    }

    /**
     * 获取楼盘文书
     */
    @ApiOperation(value = "获取楼盘文书")
    @PostMapping("getEstateFileByEstateId")
    @ResponseBody
    public DataResult<List<EstateFilePo>> getEstateFileByEstateId(@RequestBody GetAllEstateFileRequest request) {
        return DataResult.Success(estateService.getAllEstateFileByEstateId(request));
    }


    /**
     * 添加/修改楼盘优势
     */
    @ApiOperation(value = "添加/修改楼盘优势")
    @PostMapping("addOrUpdateEstateAdvantage")
    @ResponseBody
    public DataResult<Boolean> addOrUpdateEstateAdvantage(@RequestBody AddOrUpdateEstateAdvantageRequest request) {
        if (aPermissionService.verifyPermissions("hdc.estate.manager.into-advantage.edit") == false) {
            throw new RuntimeException(ResultCode.APlusUnauthorized.getCode().toString());
        }
        return DataResult.Success(estateService.addOrUpdateEstateAdvantage(request));
    }

    /**
     * 获取楼盘优势
     */
    @ApiOperation(value = "获取楼盘优势")
    @PostMapping("getEstateAdvantage")
    @ResponseBody
    public DataResult<String> getEstateAdvantage(@RequestBody GetEstateAdvantageRequest request) {
        return DataResult.Success(estateService.getEstateAdvantage(request));
    }
}