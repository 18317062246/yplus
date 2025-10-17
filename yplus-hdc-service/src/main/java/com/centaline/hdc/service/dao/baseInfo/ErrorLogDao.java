package com.centaline.hdc.service.dao.baseInfo;

import com.baomidou.dynamic.datasource.annotation.DS;
import com.centaline.hdc.entity.po.baseInfo.ErrorLogPo;
import com.centaline.hdc.entity.po.baseInfo.InterfaceVisitPo;
import com.centaline.hdc.service.mapper.ErrorLogMapper;
import lombok.extern.slf4j.Slf4j;
import org.springframework.stereotype.Component;

import javax.annotation.Resource;

@Slf4j
@Component
@DS("hdc")
public  class ErrorLogDao {
    @Resource
    private ErrorLogMapper errorLogMapper;

    /**
     * 添加错误日志
     */
    public Integer addErrorLog(ErrorLogPo po) {
        return errorLogMapper.addErrorLog(po);
    }

    /**
     * 添加请求日志
     **/
    public Integer addInterfaceVisit(InterfaceVisitPo po) {
        return errorLogMapper.addInterfaceVisit(po);
    }
}
