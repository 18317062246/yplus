package com.centaline.hdc.entity.dto.request.estate;

import lombok.Data;

import java.io.Serializable;
import java.util.List;

/**
*根据楼盘id获取小区图 栋座图
**/
@Data
public class DeleteEstateSchoolRequest implements Serializable {
    /**
     * 楼盘ID
     **/
    public Integer estateId;
    /**
     * 楼盘对应学校id
     **/
    public List<Integer> schoolIds;
}