package com.centaline.hdc.entity.dto.request.estate;

import com.centaline.hdc.entity.po.estate.EstateImgPo;
import io.swagger.annotations.ApiModelProperty;
import lombok.Data;

import java.io.Serializable;
import java.util.List;

/**
*添加楼盘图片
**/
@Data
public class AddEstateImgRequest implements Serializable {
    /**
     * 楼盘ID
     **/
    public Integer estateId;

    /**
     * 图片类型
     **/
    public Integer imageType;

    /**
     * 楼盘图片信息
     **/
    @ApiModelProperty(value = "楼盘图片信息", required = true)
    public List<EstateImgPo> estateImgs;
}
