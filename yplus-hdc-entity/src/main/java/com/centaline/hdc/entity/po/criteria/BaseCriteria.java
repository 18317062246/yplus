package com.centaline.hdc.entity.po.criteria;

import lombok.Data;

import java.io.Serializable;

/**
 * 搜索基础类
 * */
@Data
public  abstract class BaseCriteria implements Serializable {

    /**
    *Gets or sets the page index.
    **/
    public Integer pageIndex;

    /**
    *Gets or sets the page size.
    **/
    public Integer pageSize;

    public abstract String orderBySQL();
}
