package com.centaline.hdc.service.mapper;

import com.centaline.hdc.entity.po.operationLog.CCAIUpdateLog;
import org.springframework.stereotype.Repository;

import java.util.List;

/**
 * 操作日志
 * */
@Repository
public interface CCAIUpdateMapper {
    /**
     * 批量插入
     * */
    Integer  batchInsert(List<CCAIUpdateLog> list);
}
