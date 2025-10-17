package com.centaline.hdc.entity.vo;

import lombok.Data;
import lombok.NoArgsConstructor;

import java.io.Serializable;

@Data
@NoArgsConstructor
public class CarportDetailView implements Serializable {

    public CarportDetailView(String _carportCode, Integer _buildingID){
        carportCode=_carportCode;
        buildingID=_buildingID;
    }


    private String carportCode;

    private Integer buildingID;
}
