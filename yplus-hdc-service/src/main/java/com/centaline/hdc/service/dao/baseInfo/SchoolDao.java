package com.centaline.hdc.service.dao.baseInfo;

import com.baomidou.dynamic.datasource.annotation.DS;
import com.github.pagehelper.PageHelper;
import com.github.pagehelper.PageInfo;
import com.centaline.hdc.entity.po.building.BuildingSchoolPo;
import com.centaline.hdc.entity.po.criteria.SchoolCriteria;
import com.centaline.hdc.entity.po.estate.EstateSchoolPo;
import com.centaline.hdc.entity.po.school.SchoolAdmissionsPo;
import com.centaline.hdc.entity.po.school.SchoolImagePo;
import com.centaline.hdc.entity.po.school.SchoolPo;
import com.centaline.hdc.service.impl.IBaseDao;
import com.centaline.hdc.service.mapper.SchoolMapper;
import org.springframework.stereotype.Component;
import org.springframework.util.CollectionUtils;

import javax.annotation.Resource;
import java.util.ArrayList;
import java.util.Date;
import java.util.List;
import java.util.stream.Collectors;

@Component
@DS("hdc")
public class SchoolDao implements IBaseDao<SchoolPo, Integer> {
    @Resource
    private SchoolMapper schoolMapper;

    @Override
    public SchoolPo insert(SchoolPo t) {
        t.setCreateTime(new Date());
        t.setUpdateTime(new Date());
        Integer id = schoolMapper.insert(t);
        t.setSchoolID(id);
        return t;
    }

    @Override
    public Integer markForDelete(Integer integer) {
        return schoolMapper.markForDelete(integer);
    }

    @Override
    public Integer updateById(SchoolPo t) {
        t.setUpdateTime(new Date());
        return schoolMapper.updateById(t);
    }

    @Override
    public SchoolPo getById(Integer integer) {
        return schoolMapper.getById(integer);
    }


    /**
     * 根据行政区id、学校名字 查找学校总数
     **/
    public Integer getBySchoolAndDistrict(Integer districtId, Integer schoolId, String schoolName) {
        return schoolMapper.getBySchoolAndDistrict(schoolName, schoolId, districtId);
    }

    /**
     * 学校搜索
     **/
    public PageInfo<SchoolPo> searchByCriteria(SchoolCriteria criteria) {
        PageHelper.startPage(criteria.getPageIndex(), criteria.getPageSize());
        List<SchoolPo> resultList = schoolMapper.searchByCriteria(criteria);
        PageInfo<SchoolPo> pageResult = new PageInfo<SchoolPo>(resultList);
        return pageResult;
    }

    /**
     * 根据学校id列表批量删除
     **/
    public Integer batchDelete(List<Integer> list) {
        return schoolMapper.batchDelete(list);
    }

    /**
     * 过滤非城市id的学校id
     **/
    public List<Integer> filterIdsByCity(List<Integer> ids) {
        return schoolMapper.filterIdsByCity(ids);
    }

    /**
     * 根据id列表搜索学校
     **/
    public List<SchoolPo> searchByIds(List<Integer> ids) {
        return schoolMapper.searchByIds(ids);
    }

    /**
     * 根据id列表搜索学校(包含已删除得数据)
     **/
    public List<SchoolPo> searchAllByIds(List<Integer> ids) {
        return schoolMapper.searchAllByIds(ids);
    }

    public Boolean addOrUpdateSchoolImage(List<SchoolImagePo> schoolImages) {
        if (CollectionUtils.isEmpty(schoolImages)) {
            return false;
        }
        List<SchoolImagePo> addArr = new ArrayList<>();
        List<SchoolImagePo> deleteArr = getSchoolImageBySchoolId(schoolImages.get(0).getSchoolID());
        SchoolImagePo defaultImage = null;
        for (SchoolImagePo image : schoolImages) {
            if (image.getImageID()!=null && image.getImageID() > 0) {
                SchoolImagePo s = null;
                for (SchoolImagePo temp : deleteArr) {
                    if (temp.getImageID().equals(image.getImageID())) {
                        s = temp;
                    }
                }
                if (s != null) {
                    deleteArr.remove(s);//移除未删除图片
                }
            } else {
                addArr.add(image);//新增图片
            }
            if (image.getIsDefault()) {
                defaultImage = image;//默认图片
            }
        }
        if (!CollectionUtils.isEmpty(deleteArr)) {
            //更新删除的图片状态和时间
            schoolMapper.batchSchoolImageDelete(deleteArr.stream().map(x -> x.getImageID()).collect(Collectors.toList()));
        }


        for (SchoolImagePo image : schoolImages) {
            image.setCreateTime(new Date());
            image.setUpdateTime(new Date());
            if (image.getImageID() != null && image.getImageID() > 0) {
                schoolMapper.updateSchoolImageById(image);
            } else {
                Integer id = schoolMapper.batchSchoolImageAdd(image);
                image.setImageID(id);
                if (image.getIsDefault()!=null && image.getIsDefault()) {
                    defaultImage = image;//默认图片
                }
            }
        }
        if (defaultImage != null && defaultImage.getImageID() > 0) {
            //更新学校表默认图片
            schoolMapper.updateSchoolImageDefault(defaultImage);
        }
        return true;
    }

    public List<SchoolImagePo> getSchoolImageBySchoolId(Integer schoolId) {
        return schoolMapper.getSchoolImageBySchoolId(schoolId);
    }

    /**
     * 根据学校id获取楼盘对应学校信息
     */
    public List<EstateSchoolPo> getEstateSchoolBySchoolId(Integer schoolId) {
        return schoolMapper.getEstateSchoolBySchoolId(schoolId);
    }
    public List<SchoolAdmissionsPo> getSchoolAdmissionsBySchoolId(Integer schoolId) {
        return schoolMapper.getSchoolAdmissionsBySchoolId(schoolId);
    }

    public Integer getSchoolAdmissionsExists(Integer schoolId, Integer year) {
        return schoolMapper.getSchoolAdmissionsExists(schoolId, year);
    }

    public Integer insertSchoolAdmissions(SchoolAdmissionsPo info) {
        return schoolMapper.insertSchoolAdmissions(info);
    }

    public  Integer updateSchoolAdmissionsById(SchoolAdmissionsPo info) {
        return schoolMapper.updateSchoolAdmissionsById(info);
    }

    public  Integer markSchoolAdmissionsForDelete(Integer id) {
        return schoolMapper.markSchoolAdmissionsForDelete(id);
    }

    public   SchoolAdmissionsPo getSchoolAdmissionsById(Integer id) {
        return schoolMapper.getSchoolAdmissionsById(id);
    }


    /**
     * 根据楼盘id获取楼盘对应学校信息
     */
    public List<EstateSchoolPo> getEstateSchoolByEstateId(Integer estateId) {
        return schoolMapper.getEstateSchoolByEstateId(estateId);
    }
    /**
     * 根据estateId拿学校
     */
    public List<BuildingSchoolPo> getBuildingSchoolByEstateId(Integer estateId) {
        return schoolMapper.getBuildingSchoolByEstateId(estateId);
    }
    /**
     * 根据BuildingId拿学校
     */
    public List<BuildingSchoolPo> getEstateSchoolByBuildingId(Long buildingId) {
        return schoolMapper.getEstateSchoolByBuildingId(buildingId);
    }

    /**
     * 导入添加招生简章对应小区管理关系
     */
    public Integer addEstateSchool(Integer schoolID, int[] estateIds) {
        return schoolMapper.addEstateSchool(schoolID,estateIds);
    }

    /**
     * 导入学校 重置添加招生简章对应小区管理关系  按照学校清空>添加
     */
    public Integer restAddEstateSchool(Integer schoolID, int[] estateIds) {
        return schoolMapper.restAddEstateSchool(schoolID,estateIds);
    }

    public Integer updateSchoolAdmissionsByGuideYear(Integer schoolId, Integer guideYear, String description) {
        return schoolMapper.updateSchoolAdmissionsByGuideYear(schoolId, guideYear, description);
    }
}