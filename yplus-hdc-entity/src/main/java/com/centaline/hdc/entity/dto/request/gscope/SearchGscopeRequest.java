package com.centaline.hdc.entity.dto.request.gscope;

import com.centaline.hdc.entity.dto.BaseSearch;
import lombok.Data;

import java.io.Serializable;

/**
*搜索板块
**/
@Data
public class SearchGscopeRequest extends BaseSearch implements Serializable {
    /**
     * 板块名字匹配
     **/
    public String gscopeNameMatch;

    /**
     * 行政区名字匹配
     **/
    public String districtNameMatch;

    /**
     * 行政区Id
     **/
    public Integer districtID;
}