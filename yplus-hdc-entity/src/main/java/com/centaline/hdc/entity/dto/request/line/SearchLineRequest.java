package com.centaline.hdc.entity.dto.request.line;

import com.centaline.hdc.entity.dto.BaseSearch;
import lombok.Data;

import java.io.Serializable;

/**
*地铁线搜索
**/
@Data
public class SearchLineRequest extends BaseSearch implements Serializable {
    /**
     * 城市id
     **/
    public Integer cityId;

    /**
     * 排序
     **/
    public String orderBySQL = " Sequence ASC ,UpdateTime DESC ";
}