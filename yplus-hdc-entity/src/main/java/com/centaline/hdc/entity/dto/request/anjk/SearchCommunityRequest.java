package com.centaline.hdc.entity.dto.request.anjk;

import com.centaline.hdc.entity.dto.BaseSearch;
import lombok.Data;

import java.io.Serializable;

@Data
public class SearchCommunityRequest extends BaseSearch  implements Serializable {
    private String name;
}
