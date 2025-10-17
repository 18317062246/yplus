package com.centaline.hdc.entity.dto.response.anjk;

import lombok.Data;

import java.util.Date;
import java.util.List;
@Data
public class SearchCommunityResponse {
    private String message;
    private Integer code;

    private String status;

    private Detail detail;
    @Data
    public static class Detail{
        private Integer total_count;
        private List<Communities> communities;
    }

    @Data
    public static class Communities{
        private String communityName;
        private Long communityId;
        private String address;
        private String mianShangquanName;
        private String mainShangquanDistrictName;
    }
}


