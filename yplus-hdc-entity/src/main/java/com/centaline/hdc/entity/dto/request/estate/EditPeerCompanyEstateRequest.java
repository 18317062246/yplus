package com.centaline.hdc.entity.dto.request.estate;

import com.centaline.hdc.entity.po.estate.EstatePeerCompanyEstatePo;
import lombok.Data;

import java.io.Serializable;
import java.util.List;


/**
 *修改楼盘信息
 **/
@Data
public class EditPeerCompanyEstateRequest implements Serializable {

    /**
     * 楼盘id
     **/
    public Integer estateID;
    /**
     * 行家楼盘 端口集合1:行家 2:端口
     **/
    public List<EstatePeerCompanyEstatePo> estatePeerCompanyEstates;
}
