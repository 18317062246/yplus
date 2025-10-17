package com.centaline.hdc.entity.po.clean;

import lombok.Data;

import java.io.Serializable;

/**
 * @author wbfancy
 * @version 1.0
 * @description: TODO
 * @date 2022/4/21 18:25
 */
@Data
public class ImportCleanDataPo implements Serializable {
    public String estateCode;
    public String estateName;
    public String buildingName;
    public String roomNo;
    public String floor;
    public String floorAll;
}
