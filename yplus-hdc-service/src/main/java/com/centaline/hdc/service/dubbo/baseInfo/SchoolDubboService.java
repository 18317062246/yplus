package com.centaline.hdc.service.dubbo.baseInfo;

import com.centaline.hdc.entity.dto.request.school.*;
import com.centaline.hdc.service.handler.VerifyAPlusPermissions;
import com.centaline.hdc.service.service.baseInfo.SchoolService;
import com.github.pagehelper.PageInfo;
import com.centaline.hdc.dubbo.impl.baseinfo.ISchoolDubboService;
import com.centaline.hdc.entity.dto.DataResult;
import com.centaline.hdc.entity.po.estate.EstateSchoolPo;
import com.centaline.hdc.entity.po.school.SchoolAdmissionsPo;
import com.centaline.hdc.entity.po.school.SchoolImagePo;
import com.centaline.hdc.entity.po.school.SchoolPo;
import com.centaline.hdc.service.service.dubbo.APermissionService;
import org.apache.dubbo.config.annotation.DubboService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Component;

import java.util.List;

@Component
@DubboService(interfaceClass = ISchoolDubboService.class)
public class SchoolDubboService implements ISchoolDubboService {
    @Autowired
    private SchoolService schoolService;
    @Autowired
    private APermissionService aPermissionService;

    /**
     * 根据学校id查找学校信息
     */
    @Override
    @VerifyAPlusPermissions(code = "nav.hdc.school.manager")
    public DataResult<SchoolPo> getSchoolById(GetSchoolByIdRequest request) {
        return DataResult.Success(schoolService.getSchoolById(request));
    }

    /**
     * 添加学校信息
     */
    @Override
    @VerifyAPlusPermissions(code = "hdc.school.manager.edit")
    public DataResult<Boolean> addSchool(AddSchoolRequest request) {
        return DataResult.Success(schoolService.addSchool(request));
    }

    /**
     * 更新学校信息u
     */
    @Override
    @VerifyAPlusPermissions(code = "hdc.school.manager.edit")
    public DataResult<Boolean> updateSchool(UpdateSchoolRequest request) {
        return DataResult.Success(schoolService.updateSchool(request));
    }

    /**
     * 搜索学校
     */
    @Override
    @VerifyAPlusPermissions(code = "nav.hdc.school.manager")
    public DataResult<PageInfo<SchoolPo>> searchSchool(SearchSchoolRequest request) {
        return DataResult.Success(schoolService.searchSchool(request));
    }

    /**
     * 根据学校id列表批量删除学校
     */
    @Override
    @VerifyAPlusPermissions(code = "hdc.school.manager.edit")
    public DataResult<Boolean> batchDeleteSchool(BatchDeleteSchoolRequest request) {
        return DataResult.Success(schoolService.batchDeleteSchool(request));
    }

    /**
     * 检查学校名字是否存在
     */
    @Override
    public DataResult<Boolean> checkSchoolName(CheckSchoolNameRequest request) {
        return DataResult.Success(schoolService.checkSchoolName(request));
    }

    /**
     * 根据学校id查找对应楼盘
     */
    @Override
    public DataResult<List<EstateSchoolPo>> getEstateBySchoolId(GetEstateBySchoolIdRequest request) {
        return DataResult.Success(schoolService.getEstateBySchoolId(request));
    }


    /**
     * 新增或更新学校图片
     */
    @Override
    @VerifyAPlusPermissions(code = "hdc.school.manager.edit")
    public DataResult<Boolean> addOrUpdateSchoolImage(AddOrUpdateSchoolImageRequest request) {
        return DataResult.Success(schoolService.addOrUpdateSchoolImage(request));
    }

    /**
     * 获取学校图片信息
     */
    @Override
    public DataResult<List<SchoolImagePo>> getSchoolImageBySchoolId(GetSchoolImageBySchoolIdRequest request) {
        return DataResult.Success(schoolService.getSchoolImageBySchoolId(request));
    }

    /**
     * 根据ID获取招生简章
     */
    @Override
    public DataResult<SchoolAdmissionsPo> getSchoolAdmissionsById(GetSchoolAdmissionsByIdRequest request) {
        return DataResult.Success(schoolService.getSchoolAdmissionsById(request));
    }


    /**
     * 根据SchoolID获取招生简章列表
     */
    @Override
    public DataResult<List<SchoolAdmissionsPo>> searchSchoolAdmissions(SearchSchoolAdmissionsRequest request) {
        return DataResult.Success(schoolService.searchSchoolAdmissions(request));
    }


    /**
     * 新增招生简章
     */
    @Override
    @VerifyAPlusPermissions(code = "hdc.school.manager.edit")
    public DataResult<Boolean> addSchoolAdmissions(AddSchoolAdmissionsRequest request) {
        return DataResult.Success(schoolService.addSchoolAdmissions(request));
    }

    /**
     * 更新招生简章
     */
    @Override
    @VerifyAPlusPermissions(code = "hdc.school.manager.edit")
    public DataResult<Boolean> updateSchoolAdmissions(UpdateSchoolAdmissionsRequest request) {
        return DataResult.Success(schoolService.updateSchoolAdmissions(request));
    }

    /**
     * 根据ID删除招生简章
     */
    @Override
    @VerifyAPlusPermissions(code = "hdc.school.manager.edit")
    public DataResult<Boolean> deleteSchoolAdmissions(DeleteSchoolAdmissionsRequest request) {
        return DataResult.Success(schoolService.deleteSchoolAdmissions(request));
    }

    /**
     * 根据SchoolID   GuideYear 查看招生简章是否存在
     */
    @Override
    public DataResult<Boolean> getSchoolAdmissionsExists(GetSchoolAdmissionsExistsRequest request) {
        return DataResult.Success(schoolService.getSchoolAdmissionsExists(request));
    }


    /**
     * 导入添加招生简章对应小区管理关系
     */
    @Override
    public DataResult<Boolean> addEstateSchool(AddEstateSchoolRequest request) {
        return DataResult.Success(schoolService.addEstateSchool(request));
    }

    /**
     * 导入学校 重置添加招生简章对应小区管理关系  按照学校清空>添加
     */
    @Override
    public DataResult<Boolean> restAddEstateSchool(AddEstateSchoolRequest request) {
        return DataResult.Success(schoolService.restAddEstateSchool(request));
    }
}
