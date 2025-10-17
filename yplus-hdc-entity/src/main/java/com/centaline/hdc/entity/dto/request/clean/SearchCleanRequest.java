package com.centaline.hdc.entity.dto.request.clean;

import com.centaline.hdc.entity.po.criteria.BaseCriteria;
import lombok.Data;

import java.io.Serializable;

/**
*搜索清洗工具列表
**/
@Data
public class SearchCleanRequest extends BaseCriteria implements Serializable {
    /**
     * 楼盘名匹配
     **/
    public String estateNameMatch;

    @Override
    public String orderBySQL() {
        return null;
    }
}
