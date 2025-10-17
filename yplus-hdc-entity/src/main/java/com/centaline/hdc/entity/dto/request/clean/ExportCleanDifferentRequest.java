package com.centaline.hdc.entity.dto.request.clean;

import com.centaline.hdc.entity.po.criteria.BaseCriteria;
import lombok.Data;

import java.io.Serializable;

/**
*导出清洗结果
**/
@Data
public class ExportCleanDifferentRequest extends BaseCriteria implements Serializable {
    /**
     * 楼盘id
     **/
    public Integer estateId;

    @Override
    public String orderBySQL() {
        return null;
    }
}