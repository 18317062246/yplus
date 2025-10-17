package com.centaline.hdc.service.dubbo.baseInfo;

import com.centaline.hdc.dubbo.impl.baseinfo.IEnumDubboService;
import com.centaline.hdc.entity.dto.DataResult;
import com.centaline.hdc.entity.dto.request.enumItem.SearchEnumRequest;
import com.centaline.hdc.entity.po.enumItem.EnumPo;
import com.centaline.hdc.service.service.baseInfo.EnumService;
import org.apache.dubbo.config.annotation.DubboService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Component;

import java.util.List;

@Component
@DubboService(interfaceClass = IEnumDubboService.class)
public class EnumDubboService implements IEnumDubboService {
    @Autowired
    private EnumService enumService;

    /**
     * 枚举搜索
     */
    @Override
    public DataResult<List<EnumPo>> searchEnum(SearchEnumRequest request) {
        return DataResult.Success(enumService.searchEnum(request));
    }
}
