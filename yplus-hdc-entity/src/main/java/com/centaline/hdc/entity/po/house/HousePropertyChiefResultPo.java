package com.centaline.hdc.entity.po.house;

import lombok.Data;

import java.io.Serializable;
import java.util.List;

/***
 * 房源联系人 返回结果
 * */
@Data
public class HousePropertyChiefResultPo implements Serializable {

    public List<HousePropertyChiefPo> result;

    public Boolean flag;

    public String errorMsg;

    public String runTime;
}
