package com.centaline.hdc.service.service.baseInfo;

import com.centaline.hdc.entity.dto.request.estateStreet.AddOrUpdateEstateStreetRequest;
import com.centaline.hdc.entity.dto.request.estateStreet.GetEstateStreetByEstateIdRequest;
import com.centaline.hdc.entity.po.estate.EstateStreetPo;
import org.springframework.stereotype.Service;

import java.util.ArrayList;
import java.util.List;

/**
 * 小区街道Service
 * */
@Service
public class EstateStreetService {

    /**
     * 根据estateid查找街道关联信息
     */
    public List<EstateStreetPo> getEstateStreetByEstateId(GetEstateStreetByEstateIdRequest request) {
        return new ArrayList<>();
    }

    /**
     * 添加/修改/删除小区街道关联信息
     */
    public Integer addOrUpdateEstateStreet(AddOrUpdateEstateStreetRequest request) {
        return 0;
    }
}