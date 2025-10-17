package com.centaline.hdc.entity.po.aplus;

import com.alibaba.fastjson.annotation.JSONField;
import com.fasterxml.jackson.annotation.JsonProperty;
import lombok.Data;

import java.io.Serializable;

/**
 * A+字典刷新
 * */
@Data
public class SystemParameterRefreshRequestPo implements Serializable {
    @JSONField(name = "CorporationKeyId")
    public String corporationKeyId;
}
