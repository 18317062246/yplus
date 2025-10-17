package com.centaline.hdc.service.dao.baseInfo;

import com.baomidou.dynamic.datasource.annotation.DS;
import com.centaline.hdc.service.mapper.ThirdBusinessMapper;
import org.springframework.stereotype.Component;

import javax.annotation.Resource;

/**
 * @author xupp17
 * @version 1.0
 * @description: 第三方业务相关
 * @date 2022/3/8 11:14
 */
@Component
@DS("hdc")
public class ThirdBusinessDao {
    @Resource
    private ThirdBusinessMapper thirdBusinessMapper;

    public String getAnjukeToken() {
        return thirdBusinessMapper.getAnjukeToken();
    }
}
