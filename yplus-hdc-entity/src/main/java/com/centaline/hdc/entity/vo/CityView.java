package com.centaline.hdc.entity.vo;

import lombok.Data;
import lombok.NoArgsConstructor;

import java.io.Serializable;

@Data
@NoArgsConstructor
public class CityView implements Serializable {
    public CityView(Integer _cityID,String _cityName){
        cityID=_cityID;
        cityName=_cityName;
    }


    private Integer cityID;


    private String cityName ;
}
