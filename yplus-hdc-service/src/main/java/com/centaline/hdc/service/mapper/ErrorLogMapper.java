package com.centaline.hdc.service.mapper;

import com.centaline.hdc.entity.po.baseInfo.ErrorLogPo;
import com.centaline.hdc.entity.po.baseInfo.InterfaceVisitPo;
import org.springframework.stereotype.Repository;

/**
 * 错误日志
 * */
@Repository
public interface ErrorLogMapper {
    /**
     * 添加错误日志
     * */
    Integer addErrorLog(ErrorLogPo po);
    /**
     * 添加请求日志
     * */
    Integer addInterfaceVisit(InterfaceVisitPo po);
}
