package com.centaline.hdc.entity.po.aplus;

import com.alibaba.fastjson.annotation.JSONField;
import com.fasterxml.jackson.annotation.JsonProperty;
import lombok.Data;

import java.io.Serializable;

/**
 * A+头部导航栏 请求类
 * */
@Data
public class NavigationBarsRequestPo implements Serializable {
    @JSONField(name = "UId")
    public String uid;
    @JSONField(name = "UName")
    public String uName;
    @JSONField(name = "DepartId")
    public String departId;
    @JSONField(name = "DepartName")
    public String departName;
    @JSONField(name = "UserNo")
    public String userNo;
    @JSONField(name = "CorporationKeyId")
    public String corporationKeyId;
}
