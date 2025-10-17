package com.centaline.hdc.apidubbo.dto;


import com.esotericsoftware.kryo.DefaultSerializer;
import com.esotericsoftware.kryo.serializers.CompatibleFieldSerializer;

import java.io.Serializable;

/**
 * 搜索基础类
 * */
@DefaultSerializer(CompatibleFieldSerializer.class)
public  abstract class HdcBaseApiSearch implements Serializable {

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
        if (pageSize > 100) {
            pageSize = 100;
        }
        return pageSize;
    }

    public void setPageSize(Integer pageSize) {
        this.pageSize = pageSize;
    }
}
