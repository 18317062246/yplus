package com.centaline.hdc.entity.po.aplus;

import com.alibaba.fastjson.annotation.JSONField;
import lombok.Data;

import java.io.Serializable;

@Data
public class BatchRecoverHouseItemPoRequest implements Serializable {
    @JSONField(name = "houseKeyId")
    public String houseKeyId;
}