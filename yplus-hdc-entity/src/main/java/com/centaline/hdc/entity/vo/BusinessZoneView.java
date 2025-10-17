package com.centaline.hdc.entity.vo;

import com.fasterxml.jackson.annotation.JsonFormat;
import com.centaline.hdc.entity.constants.JwtConstants;
import lombok.Data;
import lombok.NoArgsConstructor;
import org.springframework.format.annotation.DateTimeFormat;

import java.io.Serializable;
import java.util.Date;

@Data
@NoArgsConstructor
public class BusinessZoneView implements Serializable {
    public BusinessZoneView(Integer _zoneID,String _zoneName){
        zoneID=_zoneID;
        ZoneName=_zoneName;
    }

    /**
     * 营业片区ID
     */
    private Integer zoneID;

    /**
     * 片区名称
     */
    private String ZoneName;

    /**
     * 行政区名字
     */
    private String DistrictName;

    /**
     * 城市id
     */
    private Integer CityID;

    /**
     * 行政区id
     */
    private Integer DistrictID;

    /**
     * 顺序
     */
    private Integer Sequence;

    /**
     * 创建时间(时间戳)
     */
    @DateTimeFormat(pattern = JwtConstants.DATE_TIME_FORMAT)
    @JsonFormat(pattern = JwtConstants.DATE_TIME_FORMAT)
    public Date CreateTime;

    /**
     * 更新时间(时间戳)
     */
    @DateTimeFormat(pattern = JwtConstants.DATE_TIME_FORMAT)
    @JsonFormat(pattern = JwtConstants.DATE_TIME_FORMAT)
    public Date UpdateTime;
}
