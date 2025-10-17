package com.centaline.hdc.entity.dto.request.file;

import com.centaline.hdc.entity.po.estate.ImportEstatePo;
import lombok.Data;

import java.io.Serializable;
import java.util.List;

/**
*导入excel 请求
**/
@Data
public class ImportEstateReguest implements Serializable {
    public List<ImportEstatePo> estatePos;
}
