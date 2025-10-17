package com.centaline.hdc.service.mapper;



import com.centaline.hdc.entity.po.building.BuildingSchoolPo;
import com.centaline.hdc.entity.po.criteria.SchoolCriteria;
import com.centaline.hdc.entity.po.estate.EstateSchoolPo;
import com.centaline.hdc.entity.po.school.SchoolAdmissionsPo;
import com.centaline.hdc.entity.po.school.SchoolImagePo;
import com.centaline.hdc.entity.po.school.SchoolPo;
import org.apache.ibatis.annotations.Param;
import org.springframework.stereotype.Repository;

import java.util.List;

@Repository
public interface SchoolMapper {

    /***
     * 添加学校信息
     * */
    Integer insert(SchoolPo po);

    /***
     * 更新学校信息
     * */
    Integer updateById(SchoolPo po);

    /***
     * 更新学校信息
     * */
    Integer markForDelete(@Param("schoolID") Integer id);

    /***
     * 查找单个学校信息
     * */
    SchoolPo getById(Integer id);

    /***
     * 查找学校信息数量 (学校名和行政区)
     * */
    Integer getBySchoolAndDistrict(@Param("schoolName") String schoolName, @Param("schoolId") Integer schoolID, @Param("districtId") Integer districtId);

    /***
     * 搜索学校信息
     * */
    List<SchoolPo> searchByCriteria(SchoolCriteria criteria);

    /***
     * 批量删除学校
     * */
    Integer batchDelete(@Param("ids") List<Integer> ids);

    /***
     * 根据城市过滤学校信息
     * */
    List<Integer> filterIdsByCity(@Param("ids") List<Integer> ids);

    /***
     * 搜索学校 学校id
     * */
    List<SchoolPo> searchByIds(@Param("ids") List<Integer> ids);

    /**
     * 搜索学校 学校id包含已删除得数据
     * @param ids
     * @return
     */
    List<SchoolPo> searchAllByIds(@Param("ids") List<Integer> ids);

    List<SchoolImagePo> getSchoolImageBySchoolId(Integer id);


    /**
     * 学校楼盘对应关系
     */
    List<EstateSchoolPo> getEstateSchoolBySchoolId(Integer schoolId);
    Integer batchSchoolImageAdd(SchoolImagePo po);

    Integer updateSchoolImageDefault(SchoolImagePo po);

    Integer updateSchoolImageById(SchoolImagePo po);

    Integer batchSchoolImageDelete(@Param("ids") List<Integer> ids);

    Integer insertSchoolAdmissions(SchoolAdmissionsPo info);

    Integer updateSchoolAdmissionsById(SchoolAdmissionsPo info);

    Integer markSchoolAdmissionsForDelete(Integer id);

    SchoolAdmissionsPo getSchoolAdmissionsById(Integer id);

    List<SchoolAdmissionsPo> getSchoolAdmissionsBySchoolId(Integer id);

    Integer getSchoolAdmissionsExists(@Param("schoolID") Integer schoolID, @Param("guideYear") Integer guideYear);
    /**
     * 根据楼盘id获取楼盘对应学校信息
     */
    List<EstateSchoolPo> getEstateSchoolByEstateId(Integer estateId);

    /**
     * 根据estateid获取栋座对应学校信息
     */
    List<BuildingSchoolPo> getBuildingSchoolByEstateId(Integer estateId);
    /**
     * 根据栋座id获取栋座对应学校信息
     */
    List<BuildingSchoolPo> getEstateSchoolByBuildingId(Long buildingId);
    /**
     * 导入添加招生简章对应小区管理关系
     */
    Integer addEstateSchool(@Param("schoolID")Integer schoolID, @Param("estateIds")int[] estateIds);

    /**
     * 导入学校 重置招生简章对应小区管理关系
     */
    Integer restAddEstateSchool(@Param("schoolID")Integer schoolID, @Param("estateIds")int[] estateIds);

    Integer updateSchoolAdmissionsByGuideYear(@Param("schoolId") Integer schoolId,
                                              @Param("guideYear") Integer guideYear,
                                              @Param("description") String description);
}
