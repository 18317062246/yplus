package com.centaline.hdc.service.service.baseInfo;

import com.centaline.hdc.entity.dto.request.gscope.*;
import com.centaline.hdc.service.dao.baseInfo.DistrictDao;
import com.centaline.hdc.service.dao.baseInfo.GscopeDao;
import com.github.pagehelper.PageInfo;
import com.centaline.hdc.entity.dto.ResultCode;
import com.centaline.hdc.entity.enums.FunctionModuleEnum;
import com.centaline.hdc.entity.enums.OperationItemEnum;
import com.centaline.hdc.entity.enums.OpertionTypeEnum;
import com.centaline.hdc.entity.po.baseInfo.DistrictPo;
import com.centaline.hdc.entity.po.baseInfo.GscopePo;
import com.centaline.hdc.entity.po.criteria.GscopeCriteria;
import com.centaline.hdc.utils.ObjectUtils;
import org.apache.commons.lang3.StringUtils;
import org.springframework.beans.BeanUtils;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import java.math.BigDecimal;
import java.util.List;

/**
 * 板块Service
 * */
@Service
public class GscopeService {
    @Autowired
    private GscopeDao gscopeDao;
    @Autowired
    private OperationLogService operationLogService;
    @Autowired
    private DistrictDao districtDao;
    @Autowired
    private StreetService streetService;
    @Autowired
    private GeometryService geometryService;


    /**
     * 增加板块
     */
    public Integer addGscope(AddGscopeRequest request) {

        CheckGscopeNameRequest checkGscopeNameRequest = new CheckGscopeNameRequest();
        checkGscopeNameRequest.setDistrictId(request.getModel().getDistrictID());
        checkGscopeNameRequest.setGscopeName(request.getModel().getGscopeName());
        Boolean checkName = gscopeDao.getByDistrictAndGscope(checkGscopeNameRequest);
        if (!checkName) {
            throw new RuntimeException(ResultCode.GscopeExists.getCode().toString());
        }

        GscopePo result = gscopeDao.insert(request.getModel());

        operationLogService.insert(FunctionModuleEnum.DictionaryParam, OperationItemEnum.Gscope, OpertionTypeEnum.Add, String.format("新增板块：%s", request.getModel().getGscopeName()));

        return result.getGscopeID();
    }

    /**
     * 根据ID删除板块信息
     */
    public Integer deleteGscopeById(DeleteGscopeByIdRequest request) {
        GscopePo gscopePo = gscopeDao.getById(request.getGscopeId());
        if (gscopePo == null) {
            throw new RuntimeException(ResultCode.GscopeNotFound.getCode().toString());
        }

        List<String> checkDeleteList = gscopeDao.checkDelete(gscopePo.getGscopeID());

        if (checkDeleteList != null && checkDeleteList.size() > 0) {
            String msg = StringUtils.join(checkDeleteList, "、");
            Throwable throwable = new Throwable(ResultCode.GscopeNotDelete.getMessage().replace("{0}", msg));
            throw new RuntimeException(ResultCode.GscopeNotDelete.getCode().toString(), throwable);
        }
        Integer result = gscopeDao.markForDelete(request.getGscopeId());
        operationLogService.insert(FunctionModuleEnum.DictionaryParam, OperationItemEnum.Gscope, OpertionTypeEnum.Delete, String.format("删除板块：%s", gscopePo.getGscopeName()));

        return result;
    }

    /**
     * 根据板块ID查找板块信息
     */
    public GscopePo getGscopeById(GetGscopeByIdRequest request) {
        GscopePo gscopePo = gscopeDao.getById(request.getGscopeId());
        if (gscopePo == null) {
            throw new RuntimeException(ResultCode.GscopeNotFound.getCode().toString());
        }
        return gscopePo;
    }

    /**
     * 搜索板块
     */
    public PageInfo<GscopePo> searchGscope(SearchGscopeRequest request) {
        GscopeCriteria gscopeCriteria = new GscopeCriteria();
        BeanUtils.copyProperties(request, gscopeCriteria);
        return gscopeDao.searchGscope(gscopeCriteria);
    }

    public List<GscopePo> getGScopeByDistrictId(GetGscopeByDistrictIdRequest request) {
        GscopeCriteria gscopeCriteria = new GscopeCriteria();
        BeanUtils.copyProperties(request, gscopeCriteria);
        return gscopeDao.getGScopeByDistrictId(gscopeCriteria);
    }


    /**
     * 根据城市ID和板块ID更新板块信息
     */
    public Integer updateGscope(UpdateGscopeRequest request) {
        GscopePo gscopeInDb = gscopeDao.getById(request.getModel().getGscopeID());
        if (gscopeInDb == null) {
            throw new RuntimeException(ResultCode.GscopeNotFound.getCode().toString());
        }
        if (request.getModel().getUpdateTime() != null && gscopeInDb.getUpdateTime() != null && gscopeInDb.getUpdateTime().after(request.getModel().getUpdateTime())) {
            throw new RuntimeException(ResultCode.GscopeOutofDate.getCode().toString());
        }

        CheckGscopeNameRequest checkGscopeNameRequest = new CheckGscopeNameRequest();
        checkGscopeNameRequest.setDistrictId(request.getModel().getDistrictID());
        checkGscopeNameRequest.setGscopeName(request.getModel().getDistrictName());
        Boolean checkName = gscopeDao.getByDistrictAndGscope(checkGscopeNameRequest);
        if (!checkName) {
            throw new RuntimeException(ResultCode.GscopeExists.getCode().toString());
        }
        Integer integer = gscopeDao.updateById(request.getModel());
        StringBuilder logDetailBuilder = new StringBuilder();
        if (!gscopeInDb.getGscopeName().equals(request.getModel().getGscopeName())) {
            logDetailBuilder.append(String.format("板块名称：%s→%s<br/>", gscopeInDb.getGscopeName(), request.getModel().getGscopeName()));
        }

        if (!ObjectUtils.comapreInteger(gscopeInDb.getDistrictID(), request.getModel().getDistrictID())) {
            DistrictPo district = districtDao.getById(gscopeInDb.getDistrictID());
            DistrictPo newdistrict = districtDao.getById(request.getModel().getDistrictID());
            if (newdistrict == null) {
                throw new RuntimeException(ResultCode.DistrictNotFound.getCode().toString());
            }
            String districtName = district != null ? district.getDistrictName() : "";
            logDetailBuilder.append(String.format("行政区名称：%s→%s<br/>", districtName, newdistrict.getDistrictName()));
        }
        operationLogService.insert(FunctionModuleEnum.DictionaryParam, OperationItemEnum.Gscope, OpertionTypeEnum.Change, String.format("板块%s信息变更<br/>%s", gscopeInDb.getGscopeName(), logDetailBuilder.toString()));
        return integer;
    }

    /**
     * 检查板块名字是否存在
     */
    public Boolean checkGscopeName(CheckGscopeNameRequest request) {
        return gscopeDao.getByDistrictAndGscope(request);
    }


    /**
     * 通过坐标获取所属板块/行政区
     */
    public GscopePo getGscopeByLatLong(GetGscopeByLatLongRequest request) {
        if (request.latitudes == null ||
                request.longitudes == null
        ) {
            throw new RuntimeException(ResultCode.ParameterVerificationFailed.getCode().toString());
        }
        return geometryService.getGscopeByLatLong(request.getLongitudes(), request.getLatitudes());
    }
}