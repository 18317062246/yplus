package com.centaline.hdc.entity.dto.response.clean;

import lombok.Data;

import java.io.Serializable;
import java.util.List;

/**
*导入楼盘数据返回值Dto定义
**/
@Data
public class ImportEstateResult implements Serializable {
    /**
     * 操作结果
     **/
    public OperateResult operateResult;

    /**
     * 导入错误数据
     **/
    public List<ImportEstateErrorData> errorData;
}