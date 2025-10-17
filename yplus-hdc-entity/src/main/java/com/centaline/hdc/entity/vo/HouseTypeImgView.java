package com.centaline.hdc.entity.vo;

import lombok.Data;
import lombok.NoArgsConstructor;

import java.io.Serializable;

@Data
@NoArgsConstructor
public class HouseTypeImgView implements Serializable {
    public HouseTypeImgView(String _roomNumber, String _imageUrl){
        roomNumber=_roomNumber;
        imageUrl=_imageUrl;
    }

    private String imageUrl;

    private String roomNumber;

    /**
     * 户型图id
     **/
    public Long houseTypeImgID;
    /**
     * 户型图名称
     **/
    public String houseTypeName;
}
