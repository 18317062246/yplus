package com.centaline.hdc.service.dubbo.clean;

import com.centaline.hdc.entity.dto.request.clean.*;
import com.github.pagehelper.PageInfo;
import com.centaline.hdc.dubbo.impl.clean.ICleanDubboService;
import com.centaline.hdc.entity.dto.DataResult;
import com.centaline.hdc.entity.dto.response.clean.ImportEstateResult;
import com.centaline.hdc.entity.po.clean.CleanDataDifferentPo;
import com.centaline.hdc.entity.po.clean.CleanDataDifferentResultPo;
import com.centaline.hdc.entity.po.clean.CleanPo;
import com.centaline.hdc.service.service.clean.CleanService;
import org.apache.dubbo.config.annotation.DubboService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Component;

import java.util.List;

@Component
@DubboService(interfaceClass = ICleanDubboService.class)
public class CleanDubboService implements ICleanDubboService {
    @Autowired
    private CleanService cleanService;

    /**
     * 搜索清洗工具列表
     */
    @Override
    public DataResult<PageInfo<CleanPo>> searchClean(SearchCleanRequest request) {
        return DataResult.Success(cleanService.searchClean(request));
    }

    /**
     * 导入清洗数据 ImportCleanData
     */
    @Override
    public DataResult<ImportEstateResult> importCleanData(ImportCleanDataRequest request) {
        return DataResult.Success(cleanService.importCleanData(request));
    }

    /**
     * 对比结果
     */
    @Override
    public DataResult<List<CleanDataDifferentPo>> cleanDataDifferent(CleanDataDifferentRequest request) {
        return DataResult.Success(cleanService.cleanDataDifferent(request));
    }

    /**
     * 获取单个清洗楼盘详情
     */
    @Override
    public DataResult<CleanPo> getCleanEstateByEstateID(GetCleanEstateByEstateIDRequest request) {
        return DataResult.Success(cleanService.getCleanEstateByEstateID(request));
    }

    /**
     * 导出清洗结果
     */
    @Override
    public CleanDataDifferentResultPo exportCleanDifferent(ExportCleanDifferentRequest request) {
        return cleanService.exportCleanDifferent(request);
    }
}