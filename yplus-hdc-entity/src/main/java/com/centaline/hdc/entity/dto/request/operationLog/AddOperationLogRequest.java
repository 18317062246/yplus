package com.centaline.hdc.entity.dto.request.operationLog;

import com.centaline.hdc.entity.dto.BaseSearch;
import com.centaline.hdc.entity.enums.FunctionModuleEnum;
import com.centaline.hdc.entity.enums.OperationItemEnum;
import com.centaline.hdc.entity.enums.OpertionTypeEnum;
import lombok.Data;

import java.io.Serializable;

/**
 * 更新地理片区
 * */
@Data
public class AddOperationLogRequest extends BaseSearch implements Serializable {
    public FunctionModuleEnum moduleType;
    public OperationItemEnum operationItem;
    public OpertionTypeEnum operationType;
    public String operationContent;
}
