package com.centaline.hdc.service.dao.baseInfo;

import com.baomidou.dynamic.datasource.annotation.DS;
import com.centaline.hdc.entity.po.baseInfo.CityPo;
import com.centaline.hdc.service.mapper.CityMapper;
import lombok.extern.slf4j.Slf4j;
import org.springframework.stereotype.Component;

import javax.annotation.Resource;
import java.util.List;

@Slf4j
@Component
@DS("hdc")
public class CityDao {
    @Resource
    private CityMapper cityMapper;

    /**
     * 获取所有
     */
    public List<CityPo> getAll() {
        return cityMapper.getAll();
    }


    public CityPo getByCityID(Integer cityID) {
        return cityMapper.getByCityID(cityID);
    }
}