package com.centaline.hdc.entity.dto.request.officeDistrict;
import com.centaline.hdc.entity.dto.BaseSearch;
import lombok.Data;

import java.io.Serializable;


@Data
public class SearchOfficeDistrictRequest extends BaseSearch implements Serializable {

    public Integer cityID;
    /**
     * 写字楼片区名字匹配
     */
    public String officeDistrictName;
    /**
     * 写字楼战区id
     */
    public Integer officeDistrictID;
}
