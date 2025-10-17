package com.centaline.hdc.entity.dto.request.school;

import com.centaline.hdc.entity.po.school.SchoolImagePo;
import io.swagger.annotations.ApiModelProperty;
import lombok.Data;

import java.io.Serializable;
import java.util.List;

/**
*添加或者更新学校图片信息
**/
@Data
public class AddOrUpdateSchoolImageRequest implements Serializable {
    /**
     * 学校图片信息
     **/
    @ApiModelProperty(value = "学校图片信息", required = true)
    public List<SchoolImagePo> schoolImages;
}