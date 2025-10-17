
package com.centaline.hdc.entity.dto.request.estateFrame;

import lombok.Data;

import java.io.Serializable;
import java.util.List;

@Data
public class DelCarportRequest implements Serializable {
    private List<String> carportCodes;
}
