package com.centaline.hdc.entity.dto.request.officeDistrict;

import com.centaline.hdc.entity.po.baseInfo.OfficeDistrictPo;
import lombok.Data;

import java.io.Serializable;

/**
 *
 * @author wbluokang
 */
@Data
public class AddOrUpdateOfficeDistrictRequest implements Serializable {

    public OfficeDistrictPo model;

}
