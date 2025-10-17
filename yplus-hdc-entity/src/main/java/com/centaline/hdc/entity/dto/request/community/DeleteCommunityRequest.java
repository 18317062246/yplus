package com.centaline.hdc.entity.dto.request.community;

import lombok.Data;

import java.io.Serializable;
import java.util.List;

@Data
public class DeleteCommunityRequest implements Serializable {
    private List<Integer> estateIds;

}
