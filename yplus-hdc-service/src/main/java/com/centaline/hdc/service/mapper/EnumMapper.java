package com.centaline.hdc.service.mapper;

import com.centaline.hdc.entity.po.criteria.EnumCriteria;
import com.centaline.hdc.entity.po.enumItem.EnumPo;
import org.springframework.stereotype.Repository;

import java.util.List;

/**
 * 枚举
 * */
@Repository
public interface EnumMapper {

    /**
     * 枚举搜索
     */
    List<EnumPo> searchByCriteria(EnumCriteria criteria);
}