package com.centaline.hdc.entity.dto.request.house;

import com.centaline.hdc.entity.po.house.SetHouseTypeImgLinkPo;
import lombok.Data;

import java.io.Serializable;
import java.util.List;

/**
*设置户型图关联
**/
@Data
public class SetHouseTypeImgLinkRequest implements Serializable {
    /**
     * 设置户型图集合
     **/
    public List<SetHouseTypeImgLinkPo> houseTypeImgs;
}