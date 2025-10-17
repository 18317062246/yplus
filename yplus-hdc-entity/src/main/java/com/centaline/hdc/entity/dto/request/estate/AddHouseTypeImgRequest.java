package com.centaline.hdc.entity.dto.request.estate;

import com.centaline.hdc.entity.po.house.HouseTypeImgPo;
import io.swagger.annotations.ApiModelProperty;
import lombok.Data;

import java.io.Serializable;
import java.util.List;

/**
*户型图集合(替换现有所有户型图)
**/
@Data
public class AddHouseTypeImgRequest implements Serializable {

    /**
     * 楼盘ID
     **/
    public Integer estateId;


    /**
     * 户型图片信息
     **/
    @ApiModelProperty(value = "户型图片信息", required = true)
    public List<HouseTypeImgPo> houseTypeImgs;
}
