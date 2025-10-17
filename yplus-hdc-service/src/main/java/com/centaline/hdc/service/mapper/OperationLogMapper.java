package com.centaline.hdc.service.mapper;

import com.centaline.hdc.entity.po.criteria.OperationLogCriteria;
import com.centaline.hdc.entity.po.operationLog.OperationLogPo;
import org.springframework.stereotype.Repository;

import java.util.List;

/**
 * 操作日志
 * */
@Repository
public interface OperationLogMapper {
    /**
     * 批量插入
     * */
    Integer  batchInsert(List<OperationLogPo> list);
    /**
     * 插入
     * */
    Integer  insert(OperationLogPo info);
    /**
     * 查询
     * */

    List<OperationLogPo> searchByCriteria(OperationLogCriteria criteria);
}
