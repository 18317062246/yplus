package com.centaline.hdc.service.service.baseInfo;

import com.centaline.hdc.entity.dto.request.line.*;
import com.centaline.hdc.service.config.ServiceAppConfig;
import com.centaline.hdc.service.dao.baseInfo.LineDao;
import com.github.pagehelper.PageInfo;
import com.google.common.base.Joiner;
import com.centaline.hdc.entity.dto.ResultCode;
import com.centaline.hdc.entity.enums.FunctionModuleEnum;
import com.centaline.hdc.entity.enums.OperationItemEnum;
import com.centaline.hdc.entity.enums.OpertionTypeEnum;
import com.centaline.hdc.entity.po.baseInfo.LinePo;
import com.centaline.hdc.entity.po.criteria.LineCriteria;
import org.apache.commons.lang3.StringUtils;
import org.springframework.beans.BeanUtils;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import java.util.List;
import java.util.stream.Collectors;

/**
*地铁线Service
**/
@Service
public class LineService {

    @Autowired
    private LineDao lineDao;
    @Autowired
    private OperationLogService operationLogService;

    @Autowired
    private ServiceAppConfig serviceAppConfig;
    /**
     * 根据地铁线ID查找地铁线
     **/
    public LinePo getLineById(GetLineByIdRequest request) {
        if (request.getLineId() <= 0)
        {
            throw new RuntimeException(ResultCode.LineNotFound.getCode().toString());
        }
        LinePo line = lineDao.getById(request.getLineId());
        return line;
    }

    /**
     * 添加地铁线
     **/
    public Integer addLine(AddLineRequest request) {
        if (request.getModel() == null || !StringUtils.isNotEmpty(request.getModel().getLineName())) {
            throw new RuntimeException(ResultCode.ParameterVerificationFailed.getCode().toString());
        }
        Integer checkName = lineDao.getByCityAndLine(request.getModel());
        if (checkName > 0) {
            throw new RuntimeException(ResultCode.LineExists.getCode().toString());
        }
        LinePo result = lineDao.insert(request.getModel());
        operationLogService.insert(FunctionModuleEnum.DictionaryParam, OperationItemEnum.Line, OpertionTypeEnum.Add, String.format("新增地铁线:%s", result.getLineName()));
        return result.getLineID();
    }

    /**
     * 根据ID更新地铁线信息
     **/
    public Integer updateLine(UpdateLineRequest request) {
        LinePo line = new LinePo();
        BeanUtils.copyProperties(request.getModel(), line);
        Integer count = lineDao.getByCityAndLine(line);
        if (count > 0) {
            throw new RuntimeException(ResultCode.LineExists.getCode().toString());
        }
        LinePo lineInDb = lineDao.getById(line.getLineID());
        if (lineInDb == null) {
            throw new RuntimeException(ResultCode.LineNotFound.getCode().toString());
        }
        if (lineInDb.getUpdateTime() != null && lineInDb.getUpdateTime().getTime() > line.getUpdateTime().getTime()) {
            throw new RuntimeException(ResultCode.LineOutofDate.getCode().toString());
        }
        Integer result = lineDao.updateById(line);
        if (!line.getLineName().equals(lineInDb.getLineName())) {
            operationLogService.insert(FunctionModuleEnum.DictionaryParam, OperationItemEnum.Line, OpertionTypeEnum.Change, String.format("地铁线路名称：%s→%s", lineInDb.getLineName(), line.getLineName()));
        }
        return result;
    }

    /**
     * 地铁线搜索
     **/
    public List<LinePo> searchLine(SearchLineRequest request) {
        LineCriteria lineCriteria = new LineCriteria();
        BeanUtils.copyProperties(request,lineCriteria);
        if(lineCriteria.getCityId()==null || lineCriteria.getCityId()==0) {
            lineCriteria.setCityId(serviceAppConfig.cityId);
        }
        return lineDao.SearchByCriteria(lineCriteria);
    }

    /**
     * 地铁线搜索分页
     **/
    public PageInfo<LinePo> searchLinePage(SearchLineRequest request) {
        LineCriteria lineCriteria = new LineCriteria();
        BeanUtils.copyProperties(request,lineCriteria);
        if(lineCriteria.getCityId()==null || lineCriteria.getCityId()==0) {
            lineCriteria.setCityId(serviceAppConfig.cityId);
        }
        return lineDao.SearchByCriteriaPage(lineCriteria);
    }

    /**
     * 根据地铁线ID列表批量删除地铁线
     **/
    public Integer batchDeleteLine(BatchDeleteLineRequest request) {
        if (request.getLineIdList().size() == 0) {
            throw new RuntimeException(ResultCode.LineIdListEmpty.getCode().toString());
        }
        List<Integer> collect = request.getLineIdList().stream().distinct().collect(Collectors.toList());

        //查询ids
        List<Integer> ids = lineDao.filterIds(collect);
        //删除检查
        if(ids.size() == 0){
            throw new RuntimeException(ResultCode.StationNotFound.getCode().toString());
        }
        List<String> checkDeleteList = lineDao.checkDelete(ids);
        if (checkDeleteList!= null && checkDeleteList.size() > 0){
            throw new RuntimeException(ResultCode.LineNotDelete.getCode().toString());
        }
        // 获取删除线路的名字
        List<LinePo> linePos = lineDao.selectByIds(ids);
        List<String> lineNameList = linePos.stream().map(LinePo::getLineName).collect(Collectors.toList());

        Integer deleteLine = lineDao.batchDeleteLine(ids);
        // 保存删除日志
        operationLogService.insert(FunctionModuleEnum.DictionaryParam, OperationItemEnum.Line, OpertionTypeEnum.Delete, String.format("地铁线路删除：%s", Joiner.on(",").join(lineNameList)));
        return deleteLine;

    }

    /**
     * 检查地铁线名字是否存在
     **/
    public Boolean checkLineName(CheckLineNameRequest request) {
        return lineDao.checkLineName(request);
    }
}
