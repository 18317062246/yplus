package com.centaline.hdc.entity.vo;

import lombok.Data;
import lombok.NoArgsConstructor;

import java.io.Serializable;

@Data
@NoArgsConstructor
public class DistrictView implements Serializable {
    public DistrictView(Integer _districtID,String _districtName){
        districtID=_districtID;
        districtName=_districtName;

    }
    /**
     * 行政区id
     */
    private Integer districtID;

    /**
     * 行政区名字
     */
    private String districtName;
    /**
     * 经度
     */
    private Double longitudes;

    /**
     * 纬度
     */
    private Double latitudes;
    /**
     * 顺序
     */
    private Integer sequence;

    /**
     * 是否官网显示
     */
    private Boolean showInWeb;

    /**
     * 创建时间
     */
    private String createTime;

    /**
     * 更新时间
     */
    private String updateTime;
}
