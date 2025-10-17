package com.centaline.hdc.dubbo.impl.baseinfo;

import com.centaline.hdc.entity.dto.request.school.*;
import com.github.pagehelper.PageInfo;
import com.centaline.hdc.entity.dto.DataResult;
import com.centaline.hdc.entity.po.estate.EstateSchoolPo;
import com.centaline.hdc.entity.po.school.SchoolAdmissionsPo;
import com.centaline.hdc.entity.po.school.SchoolImagePo;
import com.centaline.hdc.entity.po.school.SchoolPo;

import java.util.List;

/**
 * 学校服务接
 * */
public interface ISchoolDubboService {

    /**
     * 根据学校id查找学校信息
     */
    DataResult<SchoolPo> getSchoolById(GetSchoolByIdRequest request);

    /**
     * 添加学校信息
     */
    DataResult<Boolean> addSchool(AddSchoolRequest request);

    /**
     * 更新学校信息u
     */
    DataResult<Boolean> updateSchool(UpdateSchoolRequest request);

    /**
     * 搜索学校
     */
    DataResult<PageInfo<SchoolPo>> searchSchool(SearchSchoolRequest request);

    /**
     * 根据学校id列表批量删除学校
     */
    DataResult<Boolean> batchDeleteSchool(BatchDeleteSchoolRequest request);

    /**
     * 检查学校名字是否存在
     */
    DataResult<Boolean> checkSchoolName(CheckSchoolNameRequest request);

    /**
     * 根据学校id查找对应楼盘
     */
    DataResult<List<EstateSchoolPo>> getEstateBySchoolId(GetEstateBySchoolIdRequest request);


    /**
     * 新增或更新学校图片
     */
    DataResult<Boolean> addOrUpdateSchoolImage(AddOrUpdateSchoolImageRequest request);

    /**
     * 获取学校图片信息
     */
    DataResult<List<SchoolImagePo>> getSchoolImageBySchoolId(GetSchoolImageBySchoolIdRequest request);

    /**
     * 根据ID获取招生简章
     */
    DataResult<SchoolAdmissionsPo> getSchoolAdmissionsById(GetSchoolAdmissionsByIdRequest request);


    /**
     * 根据SchoolID获取招生简章列表
     */
    DataResult<List<SchoolAdmissionsPo>> searchSchoolAdmissions(SearchSchoolAdmissionsRequest request);

    /**
     * 新增招生简章
     */
    DataResult<Boolean> addSchoolAdmissions(AddSchoolAdmissionsRequest request);

    /**
     * 更新招生简章
     */
    DataResult<Boolean> updateSchoolAdmissions(UpdateSchoolAdmissionsRequest request);

    /**
     * 根据ID删除招生简章
     */
    DataResult<Boolean> deleteSchoolAdmissions(DeleteSchoolAdmissionsRequest request);

    /**
     * 根据SchoolID   GuideYear 查看招生简章是否存在
     */
    DataResult<Boolean> getSchoolAdmissionsExists(GetSchoolAdmissionsExistsRequest request);

    /**
     * 导入添加招生简章对应小区管理关系
     */
    DataResult<Boolean> addEstateSchool(AddEstateSchoolRequest request);

    /**
     * 导入学校 重置添加招生简章对应小区管理关系  按照学校清空>添加
     */
    DataResult<Boolean> restAddEstateSchool(AddEstateSchoolRequest request);
}