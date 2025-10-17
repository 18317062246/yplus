package com.centaline.hdc.entity.po.criteria;

import com.centaline.hdc.entity.dto.BaseSearch;
import lombok.Data;

import java.io.Serializable;

/**
*清晰工具列表搜索
**/
@Data
public class CleanCriteria  extends BaseSearch implements Serializable {
    /**
     * 楼盘名匹配
     **/
    public String estateNameMatch;

    /**
     * 排序
     **/
    public String orderBySQL = "UpdateTime DESC";
}
