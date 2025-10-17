package com.centaline.hdc.entity.po.aplus;

import com.alibaba.fastjson.annotation.JSONField;
import lombok.Data;

import java.io.Serializable;
import java.util.List;

/**
 * A+字典刷新
 * */
@Data
public class BatchRecoverHousePoRequest implements Serializable {
    @JSONField(name = "KeyIds")
    public List<BatchRecoverHouseItemPoRequest> keyIds;
    @JSONField(name = "EmployeeNo")
    public String employeeNo;
    @JSONField(name = "CorporationKeyId")
    public String corporationKeyId;
}

