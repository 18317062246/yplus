
package com.centaline.hdc.entity.dto.request.estateFrame;

import lombok.Data;

import java.io.Serializable;
import java.util.List;

@Data
public class BindHouseTypeImageRequest implements Serializable {
    private List<Long> houseTypeImgIDs;

    private List<Long> roomCodes;

    private Integer state;
}
