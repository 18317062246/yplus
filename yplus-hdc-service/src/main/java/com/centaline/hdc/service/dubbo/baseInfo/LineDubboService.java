package com.centaline.hdc.service.dubbo.baseInfo;

import com.centaline.hdc.entity.dto.request.line.*;
import com.centaline.hdc.service.handler.VerifyAPlusPermissions;
import com.github.pagehelper.PageInfo;
import com.centaline.hdc.dubbo.impl.baseinfo.ILineDubboService;
import com.centaline.hdc.entity.dto.DataResult;
import com.centaline.hdc.entity.po.baseInfo.LinePo;
import com.centaline.hdc.service.service.baseInfo.LineService;
import org.apache.dubbo.config.annotation.DubboService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Component;

import java.util.List;

@Component
@DubboService(interfaceClass = ILineDubboService.class)
public class LineDubboService implements ILineDubboService {

    @Autowired
    private LineService lineService;

    /**
     * 根据地铁线ID查找地铁线
     **/
    @Override
    public DataResult<LinePo> getLineById(GetLineByIdRequest request) {
        return DataResult.Success(lineService.getLineById(request));
    }

    /**
     * 添加地铁线
     **/
    @Override
    @VerifyAPlusPermissions(code = "hdc.sys-dictionary.geographical-route.edit")
    public DataResult<Integer> addLine(AddLineRequest request) {
        return DataResult.Success(lineService.addLine(request));
    }

    /**
     * 根据ID更新地铁线信息
     **/
    @Override
    @VerifyAPlusPermissions(code = "hdc.sys-dictionary.geographical-route.edit")
    public DataResult<Integer> updateLine(UpdateLineRequest request) {
        return DataResult.Success(lineService.updateLine(request));
    }

    /**
     * 地铁线搜索
     **/
    @Override
    public DataResult<List<LinePo>> searchLine(SearchLineRequest request) {
        return DataResult.Success(lineService.searchLine(request));
    }

    @Override
    public DataResult<PageInfo<LinePo>> searchLinePage(SearchLineRequest request) {
        return DataResult.Success(lineService.searchLinePage(request));
    }

    /**
     * 根据地铁线ID列表批量删除地铁线
     **/
    @Override
    @VerifyAPlusPermissions(code = "hdc.sys-dictionary.geographical-route.edit")
    public DataResult<Integer> batchDeleteLine(BatchDeleteLineRequest request) {
        return DataResult.Success(lineService.batchDeleteLine(request));
    }

    /**
     * 检查地铁线名字是否存在
     **/
    @Override
    public DataResult<Boolean> checkLineName(CheckLineNameRequest request) {
        return DataResult.Success(lineService.checkLineName(request));
    }
}