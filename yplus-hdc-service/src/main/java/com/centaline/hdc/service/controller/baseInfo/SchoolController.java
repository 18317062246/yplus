package com.centaline.hdc.service.controller.baseInfo;

import com.centaline.hdc.entity.dto.request.school.*;
import com.centaline.hdc.service.handler.VerifyAPlusPermissions;
import com.centaline.hdc.service.service.baseInfo.SchoolService;
import com.github.pagehelper.PageInfo;
import com.centaline.hdc.entity.dto.DataResult;
import com.centaline.hdc.entity.po.estate.EstateSchoolPo;
import com.centaline.hdc.entity.po.school.SchoolPo;
import com.centaline.hdc.entity.po.school.SchoolAdmissionsPo;
import com.centaline.hdc.entity.po.school.SchoolImagePo;
import com.centaline.hdc.service.service.dubbo.APermissionService;
import io.swagger.annotations.Api;
import io.swagger.annotations.ApiOperation;
import lombok.extern.slf4j.Slf4j;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Controller;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.ResponseBody;

import java.util.List;

/**
 * 学校服务接
 * */
@Slf4j
@Controller
@RequestMapping("school")
@Api(tags="学校")
public class SchoolController {
    @Autowired
    private SchoolService schoolService;
    @Autowired
    private APermissionService aPermissionService;

    /**
     * 根据学校id查找学校信息
     */
    @ApiOperation(value = "根据学校id查找学校信息")
    @PostMapping("getSchoolById")
    @ResponseBody
    @VerifyAPlusPermissions(code = "nav.hdc.school.manager")
    public DataResult<SchoolPo> getSchoolById(@RequestBody GetSchoolByIdRequest request) {
        return DataResult.Success(schoolService.getSchoolById(request));
    }

    /**
     * 添加学校信息
     */
    @ApiOperation(value = "添加学校信息")
    @PostMapping("addSchool")
    @ResponseBody
    @VerifyAPlusPermissions(code = "hdc.school.manager.edit")
    public DataResult<Boolean> addSchool(@RequestBody AddSchoolRequest request) {
        return DataResult.Success(schoolService.addSchool(request));
    }

    /**
     * 更新学校信息u
     */
    @ApiOperation(value = "更新学校信息u")
    @PostMapping("updateSchool")
    @ResponseBody
    @VerifyAPlusPermissions(code = "hdc.school.manager.edit")
    public DataResult<Boolean> updateSchool(@RequestBody UpdateSchoolRequest request) {
        return DataResult.Success(schoolService.updateSchool(request));
    }

    /**
     * 搜索学校
     */
    @ApiOperation(value = "搜索学校")
    @PostMapping("searchSchool")
    @ResponseBody
    @VerifyAPlusPermissions(code = "hdc.school.manager")
    public DataResult<PageInfo<SchoolPo>> searchSchool(@RequestBody SearchSchoolRequest request) {
        return DataResult.Success(schoolService.searchSchool(request));
    }

    /**
     * 根据学校id列表批量删除学校
     */
    @ApiOperation(value = "根据学校id列表批量删除学校")
    @PostMapping("batchDeleteSchool")
    @ResponseBody
    @VerifyAPlusPermissions(code = "hdc.school.manager.edit")
    public DataResult<Boolean> batchDeleteSchool(@RequestBody BatchDeleteSchoolRequest request) {
        return DataResult.Success(schoolService.batchDeleteSchool(request));
    }

    /**
     * 检查学校名字是否存在
     */
    @ApiOperation(value = "检查学校名字是否存在")
    @PostMapping("checkSchoolName")
    @ResponseBody
    public DataResult<Boolean> checkSchoolName(@RequestBody CheckSchoolNameRequest request){
        return DataResult.Success(schoolService.checkSchoolName(request));
    }

    /**
     * 根据学校id查找对应楼盘
     */
    @ApiOperation(value = "根据学校id查找对应楼盘")
    @PostMapping("getEstateBySchoolId")
    @ResponseBody
    public DataResult<List<EstateSchoolPo>> getEstateBySchoolId(@RequestBody GetEstateBySchoolIdRequest request) {
        return DataResult.Success(schoolService.getEstateBySchoolId(request));
    }


    /**
     * 新增或更新学校图片
     */
    @ApiOperation(value = "新增或更新学校图片")
    @PostMapping("addOrUpdateSchoolImage")
    @ResponseBody
    @VerifyAPlusPermissions(code = "hdc.school.manager.edit")
    public DataResult<Boolean> addOrUpdateSchoolImage(@RequestBody AddOrUpdateSchoolImageRequest request) {
        return DataResult.Success(schoolService.addOrUpdateSchoolImage(request));
    }

    /**
     * 获取学校图片信息
     */
    @ApiOperation(value = "获取学校图片信息")
    @PostMapping("getSchoolImageBySchoolId")
    @ResponseBody
    public DataResult<List<SchoolImagePo>> getSchoolImageBySchoolId(@RequestBody GetSchoolImageBySchoolIdRequest request) {
        return DataResult.Success(schoolService.getSchoolImageBySchoolId(request));
    }

    /**
     * 根据ID获取招生简章
     */
    @ApiOperation(value = "根据ID获取招生简章")
    @PostMapping("getSchoolAdmissionsById")
    @ResponseBody
    public DataResult<SchoolAdmissionsPo> getSchoolAdmissionsById(@RequestBody GetSchoolAdmissionsByIdRequest request) {
        return DataResult.Success(schoolService.getSchoolAdmissionsById(request));
    }


    /**
     * 根据SchoolID获取招生简章列表
     */
    @ApiOperation(value = "根据SchoolID获取招生简章列表")
    @PostMapping("searchSchoolAdmissions")
    @ResponseBody
    public DataResult<List<SchoolAdmissionsPo>> searchSchoolAdmissions(@RequestBody SearchSchoolAdmissionsRequest request) {
        return DataResult.Success(schoolService.searchSchoolAdmissions(request));
    }

    /**
     * 新增招生简章
     */
    @ApiOperation(value = "新增招生简章")
    @PostMapping("addSchoolAdmissions")
    @ResponseBody
    @VerifyAPlusPermissions(code = "hdc.school.manager.edit")
    public DataResult<Boolean> addSchoolAdmissions(@RequestBody AddSchoolAdmissionsRequest request) {
        return DataResult.Success(schoolService.addSchoolAdmissions(request));
    }

    /**
     * 更新招生简章
     */
    @ApiOperation(value = "更新招生简章")
    @PostMapping("updateSchoolAdmissions")
    @ResponseBody
    @VerifyAPlusPermissions(code = "hdc.school.manager.edit")
    public DataResult<Boolean> updateSchoolAdmissions(@RequestBody UpdateSchoolAdmissionsRequest request) {
        return DataResult.Success(schoolService.updateSchoolAdmissions(request));
    }

    /**
     * 根据ID删除招生简章
     */
    @ApiOperation(value = "根据ID删除招生简章")
    @PostMapping("deleteSchoolAdmissions")
    @ResponseBody
    @VerifyAPlusPermissions(code = "hdc.school.manager.edit")
    public DataResult<Boolean> deleteSchoolAdmissions(@RequestBody DeleteSchoolAdmissionsRequest request) {
        return DataResult.Success(schoolService.deleteSchoolAdmissions(request));
    }

    /**
     * 根据SchoolID   GuideYear 查看招生简章是否存在
     */
    @ApiOperation(value = "根据SchoolID   GuideYear 查看招生简章是否存在")
    @PostMapping("getSchoolAdmissionsExists")
    @ResponseBody
    public DataResult<Boolean> getSchoolAdmissionsExists(@RequestBody GetSchoolAdmissionsExistsRequest request) {
        return DataResult.Success(schoolService.getSchoolAdmissionsExists(request));
    }

    /**
     * 导入添加招生简章对应小区管理关系
     */
    @ApiOperation(value = "导入添加招生简章对应小区管理关系")
    @PostMapping("addEstateSchool")
    @ResponseBody
    public DataResult<Boolean> addEstateSchool(@RequestBody AddEstateSchoolRequest request) {
        return DataResult.Success(schoolService.addEstateSchool(request));
    }
    /**
     * 导入学校 重置添加招生简章对应小区管理关系  按照学校清空>添加
     */
    @ApiOperation(value = "导入添加招生简章对应小区管理关系")
    @PostMapping("restAddEstateSchool")
    @ResponseBody
    public DataResult<Boolean> restAddEstateSchool(@RequestBody AddEstateSchoolRequest request) {
        return DataResult.Success(schoolService.restAddEstateSchool(request));
    }
}