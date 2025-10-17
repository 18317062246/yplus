package com.centaline.hdc.dubbo.impl.baseinfo;

import com.centaline.hdc.entity.dto.request.line.*;
import com.github.pagehelper.PageInfo;
import com.centaline.hdc.entity.dto.DataResult;
import com.centaline.hdc.entity.po.baseInfo.LinePo;

import java.util.List;

/**
 *地铁线
 **/
public interface ILineDubboService {

    /**
     * 根据地铁线ID查找地铁线
     **/
    DataResult<LinePo> getLineById(GetLineByIdRequest request);

    /**
     * 添加地铁线
     **/
    DataResult<Integer> addLine(AddLineRequest request);

    /**
     * 根据ID更新地铁线信息
     **/
    DataResult<Integer> updateLine(UpdateLineRequest request);

    /**
     * 地铁线搜索
     **/
    DataResult<List<LinePo>> searchLine(SearchLineRequest request);
    /**
     * 地铁线搜索
     **/
    DataResult<PageInfo<LinePo>> searchLinePage(SearchLineRequest request);

    /**
     * 根据地铁线ID列表批量删除地铁线
     **/
    DataResult<Integer> batchDeleteLine(BatchDeleteLineRequest request);

    /**
     * 检查地铁线名字是否存在
     **/
    DataResult<Boolean> checkLineName(CheckLineNameRequest request);
}