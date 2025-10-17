package com.centaline.hdc.entity.dto.request.line;

import lombok.Data;

import java.io.Serializable;

/**
*根据地铁线Id查找地铁线信息
**/
@Data
public class GetLineByIdRequest implements Serializable {
    /**
     * 地铁线Id
     **/
    public Integer lineId;
}