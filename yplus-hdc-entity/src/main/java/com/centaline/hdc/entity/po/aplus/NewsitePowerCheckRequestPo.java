package com.centaline.hdc.entity.po.aplus;

import com.alibaba.fastjson.annotation.JSONField;
import com.fasterxml.jackson.annotation.JsonProperty;
import lombok.Data;

import java.io.Serializable;

@Data
public class NewsitePowerCheckRequestPo implements Serializable {
    @JSONField(name = "EmployeeNo")
    public String employeeNo;
    @JSONField(name = "PowerKey")
    public String powerKey;
    @JSONField(name = "CorporationKeyId")
    public String corporationKeyId;
    @JSONField(name = "CityName")
    public String cityName;
}