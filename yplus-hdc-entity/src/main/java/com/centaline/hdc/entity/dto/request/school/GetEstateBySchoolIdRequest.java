package com.centaline.hdc.entity.dto.request.school;

import lombok.Data;

import java.io.Serializable;

/**
*根据学校id搜索对应楼盘
**/
@Data
public class GetEstateBySchoolIdRequest implements Serializable {
    /**
     * 学校id
     **/
    public Integer schoolId;
}
