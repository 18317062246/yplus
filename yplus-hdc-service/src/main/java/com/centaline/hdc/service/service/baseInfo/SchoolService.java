package com.centaline.hdc.service.service.baseInfo;

import com.alibaba.fastjson.JSON;
import com.centaline.hdc.entity.dto.request.school.*;
import com.github.pagehelper.PageInfo;
import com.centaline.hdc.entity.dto.ResultCode;
import com.centaline.hdc.entity.enums.FunctionModuleEnum;
import com.centaline.hdc.entity.enums.OperationItemEnum;
import com.centaline.hdc.entity.enums.OpertionTypeEnum;
import com.centaline.hdc.entity.po.criteria.SchoolCriteria;
import com.centaline.hdc.entity.po.estate.EstateSchoolPo;
import com.centaline.hdc.entity.po.school.SchoolPo;
import com.centaline.hdc.entity.po.school.SchoolAdmissionsPo;
import com.centaline.hdc.entity.po.school.SchoolImagePo;
import com.centaline.hdc.service.dao.baseInfo.SchoolDao;
import com.centaline.hdc.service.dao.estate.EstateDao;
import org.apache.commons.lang3.StringUtils;
import org.springframework.beans.BeanUtils;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;
import org.springframework.util.CollectionUtils;

import java.util.ArrayList;
import java.util.List;
import java.util.Objects;
import java.util.stream.Collectors;

/**
 * 学校服务接
 * */
@Service
public class SchoolService {
    @Autowired
    private EstateDao estateDao;
    @Autowired
    private SchoolDao schoolDao;
    @Autowired
    private OperationLogService operationLogService;


    /**
     * 根据学校id查找学校信息
     */
    public SchoolPo getSchoolById(GetSchoolByIdRequest request) {
        if (request.getSchoolId() == null || request.getSchoolId() <= 0) {
            throw new RuntimeException(ResultCode.ParameterVerificationFailed.getCode().toString());
        }
        return schoolDao.getById(request.getSchoolId());
    }

    /**
     * 添加学校信息
     */
    public Boolean addSchool(AddSchoolRequest request) {
        if (request.getModel() == null || request.getModel().getSchoolName() == null) {
            throw new RuntimeException(ResultCode.ParameterVerificationFailed.getCode().toString());
        }
        SchoolPo school = request.getModel();
        Integer checkName = schoolDao.getBySchoolAndDistrict(school.getDistrictID(), school.getSchoolID(), school.getSchoolName());
        if (checkName > 0) {
            throw new RuntimeException(ResultCode.SchoolExists.getCode().toString());
        }
        SchoolPo result = schoolDao.insert(school);

        if (!CollectionUtils.isEmpty(school.getSchoolImgs())) {
            List<SchoolImagePo> schoolImagePos = new ArrayList<>();
            school.getSchoolImgs().forEach(x -> {
                SchoolImagePo po = new SchoolImagePo();
                BeanUtils.copyProperties(x, po);
                po.setSchoolID(result.getSchoolID());
                schoolImagePos.add(po);
            });
            schoolDao.addOrUpdateSchoolImage(schoolImagePos);
        }
        if(result.getSchoolID() > 0) {
            operationLogService.insert(FunctionModuleEnum.SchoolManager, OperationItemEnum.School, OpertionTypeEnum.Add, String.format("新增学校：%s", school.getSchoolName()));
        }
        return result.getSchoolID() > 0;
    }

    /**
     * 更新学校信息u
     */
    public Boolean updateSchool(UpdateSchoolRequest request) {
        if (request.getModel() == null || request.getModel().getSchoolName() == null || request.getModel().getSchoolID() == null) {
            throw new RuntimeException(ResultCode.ParameterVerificationFailed.getCode().toString());
        }
        SchoolPo school = request.getModel();


        SchoolPo schoolInDB = schoolDao.getById(school.getSchoolID());
        if (schoolInDB == null) {
            throw new RuntimeException(ResultCode.SchoolNotFound.getCode().toString());
        }
        if (schoolInDB.getUpdateTime() != null && schoolInDB.getUpdateTime().getTime() > school.getUpdateTime().getTime()) {
            throw new RuntimeException(ResultCode.SchoolOutofDate.getCode().toString());
        }

        Integer checkName = schoolDao.getBySchoolAndDistrict(school.getDistrictID(), school.getSchoolID(), school.getSchoolName());
        if (checkName > 0) {
            throw new RuntimeException(ResultCode.SchoolExists.getCode().toString());
        }

        Integer result = schoolDao.updateById(school);
        if (!CollectionUtils.isEmpty(school.getSchoolImgs())) {
            List<SchoolImagePo> schoolImagePos = new ArrayList<>();
            school.getSchoolImgs().forEach(x -> {
                SchoolImagePo po = new SchoolImagePo();
                BeanUtils.copyProperties(x, po);
                po.setSchoolID(school.getSchoolID());
                schoolImagePos.add(po);
            });
            schoolDao.addOrUpdateSchoolImage(schoolImagePos);
        }
        if (!Objects.equals(school.schoolName, schoolInDB.schoolName) && result > 0) {
            operationLogService.insert(FunctionModuleEnum.SchoolManager, OperationItemEnum.School, OpertionTypeEnum.Change, String.format("学校名称：%s→%s", schoolInDB.getSchoolName(), school.getSchoolName()));
        }
        return result > 0;
    }

    /**
     * 搜索学校
     */
    public PageInfo<SchoolPo> searchSchool(SearchSchoolRequest request) {
        SchoolCriteria criteria = new SchoolCriteria();
        BeanUtils.copyProperties(request, criteria);
        return schoolDao.searchByCriteria(criteria);
    }

    /**
     * 根据学校id列表批量删除学校
     */
    public Boolean batchDeleteSchool(BatchDeleteSchoolRequest request) {

        if (CollectionUtils.isEmpty(request.getSchoolIdList())) {
            throw new RuntimeException(ResultCode.SchoolIdListEmpty.getCode().toString());
        }

        List<Integer> schoolIdList = request.getSchoolIdList().stream().distinct().collect(Collectors.toList());
        schoolIdList = schoolDao.filterIdsByCity(schoolIdList);
        if(CollectionUtils.isEmpty(schoolIdList))
        {
            return true;
        }
        Integer result = schoolDao.batchDelete(schoolIdList);
        if (result > -1) {
            List<SchoolPo> deleteSchoolList = schoolDao.searchAllByIds(schoolIdList);
            List<String> operationContentList = new ArrayList<>();
            deleteSchoolList.forEach(x -> {
                operationContentList.add(String.format("删除学校：%s<br/>", x.getSchoolName()));
            });
            operationLogService.batchInsert(FunctionModuleEnum.SchoolManager, OperationItemEnum.School, OpertionTypeEnum.Delete, operationContentList);

        }
        return result > -1;
    }

    /**
     * 检查学校名字是否存在
     */
    public Boolean checkSchoolName(CheckSchoolNameRequest request) {
        if (request.getSchoolName() == null || request.getDistrictId() == null) {
            throw new RuntimeException(ResultCode.ParameterVerificationFailed.getCode().toString());
        }
        return schoolDao.getBySchoolAndDistrict(request.getDistrictId(), request.getSchoolId(), request.getSchoolName()) > 0;
    }

    /**
     * 根据学校id查找对应楼盘
     */
    public List<EstateSchoolPo> getEstateBySchoolId(GetEstateBySchoolIdRequest request) {
        if (request.getSchoolId() == null) {
            throw new RuntimeException(ResultCode.ParameterVerificationFailed.getCode().toString());
        }
        List<EstateSchoolPo> resultTemp = new ArrayList<>();
        List<EstateSchoolPo> estateSchool = schoolDao.getEstateSchoolBySchoolId(request.getSchoolId());
        List<EstateSchoolPo> buildingSchool = estateDao.getBuildingEstateBySchoolId(request.getSchoolId());
        if (estateSchool != null) {
            estateSchool.forEach(x -> {
                if (resultTemp.stream().filter(y -> y.getEstateID().equals(x.getEstateID())).count() <= 0) {
                    resultTemp.add(x);
                }
            });
        }
        if (buildingSchool != null) {
            buildingSchool.forEach(x -> {
                if (resultTemp.stream().filter(y -> y.getEstateID().equals(x.getEstateID())).count() <= 0) {
                    resultTemp.add(x);
                }
            });
        }
        return resultTemp;
    }


    /**
     * 新增或更新学校图片
     */
    public Boolean addOrUpdateSchoolImage(AddOrUpdateSchoolImageRequest request) {
        if (CollectionUtils.isEmpty(request.getSchoolImages())) {
            throw new RuntimeException(ResultCode.ParameterVerificationFailed.getCode().toString());
        }
        boolean result = schoolDao.addOrUpdateSchoolImage(request.getSchoolImages());
        operationLogService.insert(FunctionModuleEnum.SchoolManager, OperationItemEnum.SchoolInfo,
                OpertionTypeEnum.Change, String.format("更新学校图片: %s", request.getSchoolImages().get(0).getSchoolID()));
        return result;
    }

    /**
     * 获取学校图片信息
     */
    public List<SchoolImagePo> getSchoolImageBySchoolId(GetSchoolImageBySchoolIdRequest request) {
        if (request.getSchoolID() == null || request.getSchoolID() == 0) {
            throw new RuntimeException(ResultCode.ParameterVerificationFailed.getCode().toString());
        }
        return schoolDao.getSchoolImageBySchoolId(request.getSchoolID());
    }

    /**
     * 根据ID获取招生简章
     */
    public SchoolAdmissionsPo getSchoolAdmissionsById(GetSchoolAdmissionsByIdRequest request) {
        if (request.getAdmissionsID() == null || request.getAdmissionsID() == 0) {
            throw new RuntimeException(ResultCode.ParameterVerificationFailed.getCode().toString());
        }
        SchoolAdmissionsPo schoolAdmissionsPo = schoolDao.getSchoolAdmissionsById(request.getAdmissionsID());
        if (schoolAdmissionsPo != null && StringUtils.isNotEmpty(schoolAdmissionsPo.getDescription())) {
            schoolAdmissionsPo.setDescription(JSON.toJSONString(schoolAdmissionsPo.getDescription()));
        }
        return schoolAdmissionsPo;
    }


    /**
     * 根据SchoolID获取招生简章列表
     */
    public List<SchoolAdmissionsPo> searchSchoolAdmissions(SearchSchoolAdmissionsRequest request) {
        if (request.getSchoolID() == null || request.getSchoolID() == 0) {
            throw new RuntimeException(ResultCode.ParameterVerificationFailed.getCode().toString());
        }
        return schoolDao.getSchoolAdmissionsBySchoolId(request.getSchoolID());
    }

    /**
     * 新增招生简章
     */
    public Boolean addSchoolAdmissions(AddSchoolAdmissionsRequest request) {
        Integer result = 0;
        if (request.getModel() == null || request.getModel().getSchoolID() == null || request.getModel().getSchoolID() == 0
                || request.getModel().getGuideYear() == null || request.getModel().getGuideYear() == 0) {
            throw new RuntimeException(ResultCode.ParameterVerificationFailed.getCode().toString());
        }
        SchoolAdmissionsPo schoolAdmissionsPo = request.getModel();
        Integer checkName = schoolDao.getSchoolAdmissionsExists(schoolAdmissionsPo.getSchoolID(), schoolAdmissionsPo.getGuideYear());
        if (checkName > 0) {
            // 学校招生简介存在对应年份直接覆盖更新
            schoolDao.updateSchoolAdmissionsByGuideYear(schoolAdmissionsPo.getSchoolID(), schoolAdmissionsPo.getGuideYear(), schoolAdmissionsPo.getDescription());
        } else {
            // 新增
            result = schoolDao.insertSchoolAdmissions(schoolAdmissionsPo);
            if (result > 0) {
                SchoolPo schoolPo = schoolDao.getById(schoolAdmissionsPo.getSchoolID());
                operationLogService.insert(FunctionModuleEnum.SchoolManager, OperationItemEnum.SchoolInfo, OpertionTypeEnum.Add, String.format("学校 %s,新增学校招生简章", schoolPo.getSchoolName()));
            }
        }
        return result > 0;
    }

    /**
     * 更新招生简章
     */
    public Boolean updateSchoolAdmissions(UpdateSchoolAdmissionsRequest request) {
        if (request.getModel() == null || request.getModel().getAdmissionsID() == null || request.getModel().getAdmissionsID() == 0) {
            throw new RuntimeException(ResultCode.ParameterVerificationFailed.getCode().toString());
        }
        SchoolAdmissionsPo schoolInDB = schoolDao.getSchoolAdmissionsById(request.getModel().getAdmissionsID());
        if (schoolInDB == null) {
            throw new RuntimeException(ResultCode.SchoolAdmissionsNotFound.getCode().toString());
        }
        Integer result = schoolDao.updateSchoolAdmissionsById(request.getModel());
        if (result > 0) {
            SchoolAdmissionsPo schoolAdmissionsPo = schoolDao.getSchoolAdmissionsById(request.getModel().getAdmissionsID());
            SchoolPo schoolPo = schoolDao.getById(schoolAdmissionsPo.getSchoolID());
            operationLogService.insert(FunctionModuleEnum.SchoolManager, OperationItemEnum.SchoolInfo, OpertionTypeEnum.Change, String.format("学校 %s,修改招生简章", schoolPo.getSchoolName()));
        }
        return result > 0;
    }

    /**
     * 根据ID删除招生简章
     */
    public Boolean deleteSchoolAdmissions(DeleteSchoolAdmissionsRequest request) {
        if (request.getAdmissionsID() == null || request.getAdmissionsID() == 0) {
            throw new RuntimeException(ResultCode.ParameterVerificationFailed.getCode().toString());
        }
        Integer result = schoolDao.markSchoolAdmissionsForDelete(request.getAdmissionsID());
        if (result > 0) {
            SchoolAdmissionsPo schoolAdmissionsPo = schoolDao.getSchoolAdmissionsById(request.getAdmissionsID());
            SchoolPo schoolPo = schoolDao.getById(schoolAdmissionsPo.getSchoolID());
            operationLogService.insert(FunctionModuleEnum.SchoolManager, OperationItemEnum.SchoolInfo, OpertionTypeEnum.Delete, String.format("学校 %s,删除招生简章", schoolPo.getSchoolName()));
        }
        return result > 0;
    }

    /**
     * 根据SchoolID   GuideYear 查看招生简章是否存在
     */
    public Boolean getSchoolAdmissionsExists(GetSchoolAdmissionsExistsRequest request) {
        if (request.getSchoolID() == null || request.getSchoolID() == 0 || request.getGuideYear() == null || request.getGuideYear() == 0) {
            throw new RuntimeException(ResultCode.ParameterVerificationFailed.getCode().toString());
        }
        return schoolDao.getSchoolAdmissionsExists(request.getSchoolID(), request.getGuideYear()) > 0;
    }

    /**
     * 导入添加招生简章对应小区管理关系
     */
    public Boolean addEstateSchool(AddEstateSchoolRequest request) {
        return schoolDao.addEstateSchool(request.getSchoolID(), request.getEstateIds()) > 0;
    }

    /**
     * 导入学校 重置添加招生简章对应小区管理关系  按照学校清空>添加
     */
    public Boolean restAddEstateSchool(AddEstateSchoolRequest request) {
        return schoolDao.restAddEstateSchool(request.getSchoolID(), request.getEstateIds()) > 0;
    }
}