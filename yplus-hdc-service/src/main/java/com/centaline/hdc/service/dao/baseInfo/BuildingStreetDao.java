package com.centaline.hdc.service.dao.baseInfo;

import com.baomidou.dynamic.datasource.annotation.DS;
import com.centaline.hdc.entity.po.building.BuildingStreetPo;
import com.centaline.hdc.service.impl.IBaseDao;
import com.centaline.hdc.service.mapper.BuildingStreetMapper;
import org.springframework.stereotype.Component;

import javax.annotation.Resource;
import java.util.Date;
import java.util.List;

@Component
@DS("hdc")
public class BuildingStreetDao implements IBaseDao<BuildingStreetPo, Integer> {
    @Resource
    private BuildingStreetMapper buildingStreetMapper;

    public List<BuildingStreetPo> getByBuildingId(Long buildingId) {
        return buildingStreetMapper.getByBuildingId(buildingId);
    }

    @Override
    public BuildingStreetPo insert(BuildingStreetPo t) {
        int id = buildingStreetMapper.insert(t);
        return t;
    }

    @Override
    public Integer markForDelete(Integer id) {
        return buildingStreetMapper.markForDelete(id);
    }

    @Override
    public Integer updateById(BuildingStreetPo t) {
        t.setUpdateTime(new Date());
        return buildingStreetMapper.updateById(t);
    }

    @Override
    public BuildingStreetPo getById(Integer buildingId) {
        return null;
    }
}