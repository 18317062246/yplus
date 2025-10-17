package com.centaline.hdc.entity.dto.request.street;

import lombok.Data;

import java.io.Serializable;

/**
*根据街道Id删除街道
**/
@Data
public class DeleteStreetByIdRequest implements Serializable {
    /**
     * 街道Id
     **/
    public Integer streetId;
}
