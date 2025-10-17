package com.centaline.hdc.entity.dto.request.estate;

import com.centaline.hdc.entity.po.house.HouseTypeImgPo;
import io.swagger.annotations.ApiModelProperty;
import lombok.Data;

import java.io.Serializable;

/**
*添加户型图
**/
@Data
public class AddSingleHouseTypeImgRequest implements Serializable {
    /**
     * 户型图片信息
     **/
    @ApiModelProperty(value = "户型图片", required = true)
    public HouseTypeImgPo houseTypeImg;
}
