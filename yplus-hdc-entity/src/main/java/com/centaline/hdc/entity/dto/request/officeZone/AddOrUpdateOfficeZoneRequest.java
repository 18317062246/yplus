package com.centaline.hdc.entity.dto.request.officeZone;

import com.centaline.hdc.entity.po.baseInfo.OfficeZonePo;
import lombok.Data;

import java.io.Serializable;

/**
 *
 * @author wbluokang
 */
@Data
public class AddOrUpdateOfficeZoneRequest implements Serializable {

    public OfficeZonePo model;

}
