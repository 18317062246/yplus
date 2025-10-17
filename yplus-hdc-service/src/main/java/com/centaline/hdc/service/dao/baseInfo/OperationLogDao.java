package com.centaline.hdc.service.dao.baseInfo;

import com.baomidou.dynamic.datasource.annotation.DS;
import com.centaline.hdc.service.impl.IBaseDao;
import com.github.pagehelper.PageHelper;
import com.github.pagehelper.PageInfo;
import com.centaline.hdc.entity.po.baseInfo.AuthorizedUserPo;
import com.centaline.hdc.service.utils.AuthUserUtils;
import com.centaline.hdc.entity.po.criteria.OperationLogCriteria;
import com.centaline.hdc.entity.po.operationLog.OperationLogPo;
import com.centaline.hdc.service.mapper.OperationLogMapper;
import org.apache.commons.lang3.StringUtils;
import org.springframework.stereotype.Component;
import org.springframework.util.CollectionUtils;

import javax.annotation.Resource;
import java.util.ArrayList;
import java.util.Date;
import java.util.List;

@Component
@DS("hdc")
public class OperationLogDao implements IBaseDao<OperationLogPo, Integer> {
    @Resource
    private OperationLogMapper operationLogMapper;
    @Resource
    private AuthUserUtils authUserUtils;

    /**
     * 批量插入
     */
    public Integer batchInsert(Integer moduleType, Integer operationItem, Integer operationType, List<String> operationContentList) {
        if (CollectionUtils.isEmpty(operationContentList)) {
            return 0;
        }
        AuthorizedUserPo authorizedUserPo = authUserUtils.getCurrentUserInfo();
        List<OperationLogPo> operationLogs = new ArrayList<OperationLogPo>();
        for (String str : operationContentList) {
            OperationLogPo temp = new OperationLogPo();
            temp.setCreateTime(new Date());
            temp.setCreateUser(authorizedUserPo.getUserName());
            temp.setOperationContent(str);
            temp.setOperationItem(operationItem);
            temp.setOperationType(operationType);
            temp.setModuleType(moduleType);
            operationLogs.add(temp);
        }
        Integer restut = 0;
        int pageCount = 50;
        int pageSize = (operationLogs.size() / pageCount) + ((operationLogs.size() % pageCount) > 0 ? 1 : 0);
        for (int i = 0; i < pageSize; i++) {
            List<OperationLogPo> temp = operationLogs.subList(i * pageCount, ((i + 1) * pageCount) > operationLogs.size() ? operationLogs.size() : ((i + 1) * pageCount));
            restut = operationLogMapper.batchInsert(temp);
        }
        return restut;
    }

    public Integer batchInsert(Integer moduleType, Integer operationItem, Integer operationType,String userName, List<String> operationContentList) {
        if (CollectionUtils.isEmpty(operationContentList)) {
            return 0;
        }
        List<OperationLogPo> operationLogs = new ArrayList<OperationLogPo>();
        for (String str : operationContentList) {
            OperationLogPo temp = new OperationLogPo();
            temp.setCreateTime(new Date());
            temp.setCreateUser(userName);
            temp.setOperationContent(str);
            temp.setOperationItem(operationItem);
            temp.setOperationType(operationType);
            temp.setModuleType(moduleType);
            operationLogs.add(temp);
        }
        Integer restut = 0;
        int pageCount = 50;
        int pageSize = (operationLogs.size() / pageCount) + ((operationLogs.size() % pageCount) > 0 ? 1 : 0);
        for (int i = 0; i < pageSize; i++) {
            List<OperationLogPo> temp = operationLogs.subList(i * pageCount, ((i + 1) * pageCount) > operationLogs.size() ? operationLogs.size() : ((i + 1) * pageCount));
            restut = operationLogMapper.batchInsert(temp);
        }
        return restut;
    }

    /**
     * 查询
     */
    public PageInfo<OperationLogPo> searchByCriteria(OperationLogCriteria search) {
        PageHelper.startPage(search.getPageIndex(), search.getPageSize());
        List<OperationLogPo> resultList = operationLogMapper.searchByCriteria(search);
        PageInfo<OperationLogPo> pageResult = new PageInfo<OperationLogPo>(resultList);
        return pageResult;
    }

    /**
     * 插入
     */
    public OperationLogPo insert(OperationLogPo info) {
        info.setCreateTime(new Date());
        if(StringUtils.isEmpty(info.getCreateUser())) {
            AuthorizedUserPo authorizedUserPo= authUserUtils.getCurrentUserInfo();
            info.setCreateUser(authorizedUserPo.getUserName());
        }
        Integer result = operationLogMapper.insert(info);
        return result > 0 ? info : null;
    }

    @Override
    public Integer markForDelete(Integer id) {
        return 0;
    }

    @Override
    public Integer updateById(OperationLogPo t) {
        return 0;
    }

    @Override
    public OperationLogPo getById(Integer id) {
        return null;
    }
}