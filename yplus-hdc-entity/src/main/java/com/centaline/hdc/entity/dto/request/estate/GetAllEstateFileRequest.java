package com.centaline.hdc.entity.dto.request.estate;

import lombok.Data;

import java.io.Serializable;

/**
 * 删除楼盘文书
 **/
@Data
public class GetAllEstateFileRequest implements Serializable {
    /**
     * 楼盘文书id
     **/
    public Integer estateID;
}
