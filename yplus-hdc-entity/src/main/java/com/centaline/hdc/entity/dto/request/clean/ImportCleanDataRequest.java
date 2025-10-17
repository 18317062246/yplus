package com.centaline.hdc.entity.dto.request.clean;

import com.centaline.hdc.entity.po.clean.ImportCleanDataPo;
import io.swagger.annotations.ApiModelProperty;
import lombok.Data;

import java.io.Serializable;
import java.util.List;

/**
*导入清洗数据
**/
@Data
public class ImportCleanDataRequest implements Serializable {
    /**
     * excel文件数据集
     **/
    @ApiModelProperty(value = "excel文件数据行", required = true)
    public List<ImportCleanDataPo> importCleanDataPos;
}