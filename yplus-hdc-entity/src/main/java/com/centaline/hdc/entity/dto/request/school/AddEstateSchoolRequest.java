package com.centaline.hdc.entity.dto.request.school;

import lombok.Data;

import java.io.Serializable;

/**
 *学校管理导入数据对应小区
 **/
@Data
public class AddEstateSchoolRequest implements Serializable {
    /**
     *学校id
     **/
    public Integer schoolID;
    /**
     *对应小区ids
     **/
    public int[] estateIds;
}
