package com.centaline.hdc.entity.dto.request.estate;

import lombok.Data;

import java.io.Serializable;
import java.util.List;

/**
* 搜索楼盘地址
**/
@Data
public class SearchEstateAddressRequest implements Serializable {
    /**
     * 数量
     **/
    public Integer count;

    /**
     * 父盘ID
     **/
    public Integer parentEstateID;

    /**
     * 子盘ID集合
     **/
    public List<Integer> estateIds;
    /**
     * 地址
     **/
    public String address;
}