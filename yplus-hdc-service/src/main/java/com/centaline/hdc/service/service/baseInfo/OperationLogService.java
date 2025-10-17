package com.centaline.hdc.service.service.baseInfo;

import com.centaline.hdc.service.dao.baseInfo.EnumItemDao;
import com.centaline.hdc.service.dao.baseInfo.OperationLogDao;
import com.github.pagehelper.PageHelper;
import com.github.pagehelper.PageInfo;
import com.centaline.hdc.entity.dto.request.operationLog.SearchOperationLogRequest;
import com.centaline.hdc.entity.po.criteria.OperationLogCriteria;
import com.centaline.hdc.entity.constants.HDCEnumConstants;
import com.centaline.hdc.entity.enums.OpertionTypeEnum;
import com.centaline.hdc.entity.enums.FunctionModuleEnum;
import com.centaline.hdc.entity.enums.OperationItemEnum;
import com.centaline.hdc.entity.po.operationLog.OperationLogPo;
import com.centaline.hdc.utils.ConstantUtils;
import org.springframework.beans.BeanUtils;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;
import org.springframework.util.CollectionUtils;

import java.util.*;

/**
 * 操作日志服务
 * */
@Service
public class OperationLogService {
    @Autowired
    private OperationLogDao operationLogDao;

    @Autowired
    private EnumItemDao enumItemDao;

    /**
     * 查询
     */
    public PageInfo<OperationLogPo> searchByCriteria(SearchOperationLogRequest request) {
        OperationLogCriteria search = new OperationLogCriteria();
        BeanUtils.copyProperties(request, search);
        if (search.getEndTime() != null && search.getStartTime() != null) {
            Long diff = search.getEndTime().getTime() - search.getStartTime().getTime();
            Long day = diff / ConstantUtils.N_D;
            if (day > 30) {
                Calendar c = Calendar.getInstance();
                c.setTime(search.getEndTime());
                c.add(Calendar.DATE, -30);
                search.setEndTime(c.getTime());
            }
        }
        PageHelper.startPage(search.getPageIndex(), search.getPageSize());
        PageInfo<OperationLogPo> pageResult = operationLogDao.searchByCriteria(search);
        return pageResult;
    }

    /**
     * 添加操作日志
     */
    public void insert(FunctionModuleEnum moduleType, OperationItemEnum operationItem, OpertionTypeEnum operationType, String operationContent) {
        HashMap<String, Integer> operationLogItem = enumItemDao.getAllOptionEnumItemCache();
        OperationLogPo log = new OperationLogPo();
        log.setModuleType(operationLogItem.get(HDCEnumConstants.FUNCTION_MODULE + moduleType.getValue()));
        log.setOperationItem(operationLogItem.get(HDCEnumConstants.OPERTION_ITEM + operationItem.getValue()));
        log.setOperationType(operationLogItem.get(HDCEnumConstants.OPERTION_TYPE + operationType.getValue()));
        log.setOperationContent(operationContent);
        operationLogDao.insert(log);
    }

    public void insert(FunctionModuleEnum moduleType, OperationItemEnum operationItem, OpertionTypeEnum operationType, String username, String operationContent) {
        HashMap<String, Integer> operationLogItem = enumItemDao.getAllOptionEnumItemCache();
        OperationLogPo log = new OperationLogPo();
        log.setModuleType(operationLogItem.get(HDCEnumConstants.FUNCTION_MODULE + moduleType.getValue()));
        log.setOperationItem(operationLogItem.get(HDCEnumConstants.OPERTION_ITEM + operationItem.getValue()));
        log.setOperationType(operationLogItem.get(HDCEnumConstants.OPERTION_TYPE + operationType.getValue()));
        log.setOperationContent(operationContent);
        log.setCreateUser(username);
        operationLogDao.insert(log);
    }

    /**
     * 填充字典数据
     */

    /**
     * 批量添加操作日志t
     **/
    public void batchInsert(FunctionModuleEnum moduleType, OperationItemEnum operationItem, OpertionTypeEnum operationType, List<String> operationContentList) {
        if (CollectionUtils.isEmpty(operationContentList)) {
            return;
        }
        HashMap<String, Integer> operationLogItem = enumItemDao.getAllOptionEnumItemCache();
        operationLogDao.batchInsert(operationLogItem.get(HDCEnumConstants.FUNCTION_MODULE + moduleType.getValue()),
                operationLogItem.get(HDCEnumConstants.OPERTION_ITEM + operationItem.getValue()),
                operationLogItem.get(HDCEnumConstants.OPERTION_TYPE + operationType.getValue()), operationContentList);

    }

    public void batchInsert(FunctionModuleEnum moduleType, OperationItemEnum operationItem, OpertionTypeEnum operationType, String userName, List<String> operationContentList) {
        if (CollectionUtils.isEmpty(operationContentList)) {
            return;
        }
        HashMap<String, Integer> operationLogItem = enumItemDao.getAllOptionEnumItemCache();
        operationLogDao.batchInsert(operationLogItem.get(HDCEnumConstants.FUNCTION_MODULE + moduleType.getValue()),
                operationLogItem.get(HDCEnumConstants.OPERTION_ITEM + operationItem.getValue()),
                operationLogItem.get(HDCEnumConstants.OPERTION_TYPE + operationType.getValue()), userName, operationContentList);

    }
}