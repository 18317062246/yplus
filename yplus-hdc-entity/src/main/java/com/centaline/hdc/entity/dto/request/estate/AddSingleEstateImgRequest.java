package com.centaline.hdc.entity.dto.request.estate;

import com.centaline.hdc.entity.po.estate.EstateImgPo;
import io.swagger.annotations.ApiModelProperty;
import lombok.Data;

import java.io.Serializable;

/**
* 小区图
**/
@Data
public class AddSingleEstateImgRequest implements Serializable {
    /**
     * 小区图信息
     **/
    @ApiModelProperty(value = "小区图片", required = true)
    public EstateImgPo estateImg;
}
