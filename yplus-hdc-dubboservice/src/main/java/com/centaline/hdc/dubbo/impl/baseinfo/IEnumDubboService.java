package com.centaline.hdc.dubbo.impl.baseinfo;

import com.centaline.hdc.entity.dto.DataResult;
import com.centaline.hdc.entity.dto.request.enumItem.SearchEnumRequest;
import com.centaline.hdc.entity.po.enumItem.EnumPo;

import java.util.List;

/**
 * 枚举
 * */
public interface IEnumDubboService {
    /**
     * 枚举搜索
     */
    DataResult<List<EnumPo>> searchEnum(SearchEnumRequest request);
}
