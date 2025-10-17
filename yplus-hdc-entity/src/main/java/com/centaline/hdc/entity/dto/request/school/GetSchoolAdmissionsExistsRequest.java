package com.centaline.hdc.entity.dto.request.school;

import lombok.Data;

import java.io.Serializable;

/**
 *据SchoolID   GuideYear 查看招生简章是否存在
 **/
@Data
public class GetSchoolAdmissionsExistsRequest implements Serializable {
    /**
     * 学校ID
     **/
    public Integer schoolID;
    /**
     * 年份
     **/
    public Integer guideYear;
}