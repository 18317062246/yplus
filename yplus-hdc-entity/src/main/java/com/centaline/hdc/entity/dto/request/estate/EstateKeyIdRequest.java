package com.centaline.hdc.entity.dto.request.estate;

import lombok.Data;

import java.io.Serializable;
import java.util.UUID;

/**
*楼盘keyid请求
**/
@Data
public class EstateKeyIdRequest implements Serializable {
    /**
     * 楼盘keyID UUID >>> There is no getter for property named 'value'
     **/
    public String estateKeyId;
}
