package com.centaline.hdc.entity.dto;


import java.io.Serializable;

/**
 * 搜索基础类
 * */
public  abstract class BaseSearch implements Serializable {

    /**
     * Gets or sets the page index.
     **/
    public Integer pageIndex;

    /**
     * Gets or sets the page size.
     **/
    public Integer pageSize;

    public Integer getPageIndex() {
        return pageIndex;
    }

    public void setPageIndex(Integer pageIndex) {
        this.pageIndex = pageIndex;
    }

    public Integer getPageSize() {

        if (pageSize != null && pageSize > 500) {
            pageSize = 500;
        }
        return pageSize;
    }

    public void setPageSize(Integer pageSize) {
        this.pageSize = pageSize;
    }
}
