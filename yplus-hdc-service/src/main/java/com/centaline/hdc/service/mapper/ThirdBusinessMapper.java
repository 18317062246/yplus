package com.centaline.hdc.service.mapper;

import org.springframework.stereotype.Repository;

@Repository
public interface ThirdBusinessMapper {
    /**
     * 获取安居客token
     * */
    String getAnjukeToken();
}
