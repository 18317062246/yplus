package com.centaline.hdc.entity.po.clean;

import lombok.Data;

import java.io.Serializable;
import java.util.List;

/**
 * @author wbfancy
 * @version 1.0
 * @description: TODO
 * @date 2022/4/21 18:03
 */
@Data
public class CleanDataDifferentResultPo implements Serializable {
    public List<CleanDataDifferentPo> roomNoDifferentList;
    public List<CleanDataDifferentPo> builidingDifferentList;
}
