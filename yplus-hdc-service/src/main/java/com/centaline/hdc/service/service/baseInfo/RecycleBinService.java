package com.centaline.hdc.service.service.baseInfo;

import com.github.pagehelper.PageInfo;
import com.centaline.hdc.entity.dto.ResultCode;
import com.centaline.hdc.entity.dto.request.recycleBin.BatchDeleteHouseRequest;
import com.centaline.hdc.entity.dto.request.recycleBin.BatchRestoreHouseRequest;
import com.centaline.hdc.entity.dto.request.recycleBin.SearchRecycleBinRequest;
import com.centaline.hdc.entity.enums.FunctionModuleEnum;
import com.centaline.hdc.entity.enums.OperationItemEnum;
import com.centaline.hdc.entity.enums.OpertionTypeEnum;
import com.centaline.hdc.entity.po.baseInfo.RecycleBinPo;
import com.centaline.hdc.entity.po.criteria.RecycleBinCriteria;
import com.centaline.hdc.service.dao.baseInfo.RecycleBinDao;
import org.apache.commons.lang3.StringUtils;
import org.springframework.beans.BeanUtils;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import java.util.ArrayList;
import java.util.List;
import java.util.UUID;
import java.util.stream.Collectors;

/**
 * 回收站服务接口
 * */
@Service
public class RecycleBinService {
    @Autowired
    private RecycleBinDao recycleBinDao;
    @Autowired
    private OperationLogService operationLogService;
    /**
     * 回收站搜索
     */
    public PageInfo<RecycleBinPo> searchRecycleBin(SearchRecycleBinRequest request) {
        if(StringUtils.isNotEmpty(request.getAplusId())) {
            try {
                UUID uid = UUID.fromString(request.getAplusId());
            } catch (Exception ex) {
                List<RecycleBinPo> result = new ArrayList<>();
                PageInfo<RecycleBinPo> resultPage = new PageInfo<>(result);
                resultPage.setTotal(0);
                return resultPage;
            }
        }
        RecycleBinCriteria criteria = new RecycleBinCriteria();
        BeanUtils.copyProperties(request, criteria);
        List<RecycleBinPo> result = recycleBinDao.searchByCriterias(criteria);
        int allCount = result.size() > 0 ? result.get(0).getTotalCount() : 0;
        PageInfo<RecycleBinPo> resultPage = new PageInfo<>(result);
        resultPage.setTotal(allCount);
        return resultPage;
    }

    /**
     * 批量删除房源
     */
    public Integer batchDeleteHouse(BatchDeleteHouseRequest request) {
        if (request.getHouseIdList().size() == 0) {
            throw new RuntimeException(ResultCode.RecycleBinIdListEmpty.getCode().toString());
        }
        Integer integer = recycleBinDao.batchDeleteHouse(request.getHouseIdList().stream().distinct().collect(Collectors.toList()));
        operationLogService.insert(FunctionModuleEnum.RecycleBin, OperationItemEnum.DeleteEstate, OpertionTypeEnum.Delete, "删除ID:"+request.getHouseIdList());
        return integer;
    }

    /**
     * 批量恢复房源
     */
    public Integer batchRestoreHouse(BatchRestoreHouseRequest request) {
        if (request.getHouseIdList().size() == 0) {
            throw new RuntimeException(ResultCode.RecycleBinIdListEmpty.getCode().toString());
        }
        Integer integer = recycleBinDao.batchRestoreHouse(request.getHouseIdList().stream().distinct().collect(Collectors.toList()));
        operationLogService.insert(FunctionModuleEnum.RecycleBin, OperationItemEnum.RecoveryEstate, OpertionTypeEnum.Change, "恢复ID:"+request.getHouseIdList());
        return integer;
    }
}
