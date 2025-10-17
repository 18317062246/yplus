package com.centaline.hdc.web.controller;

import com.centaline.hdc.entity.dto.DataResult;
import com.centaline.hdc.entity.dto.PagingResult;
import com.centaline.hdc.entity.dto.request.building.*;
import com.centaline.hdc.entity.vo.EstateFrameBuildingDetailView;
import com.centaline.hdc.entity.vo.EstateFrameBuildingInfoView;
import com.centaline.hdc.web.config.AppConfig;
import com.centaline.hdc.web.service.BuildingService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.ResponseBody;

import javax.annotation.Resource;
import java.util.List;

@Controller
@RequestMapping("/building")
public class BuildingController {

    @Autowired
    private BuildingService buildingService;

    @Resource
    private AppConfig appConfig;

    /**
     * 楼盘框架栋座列表
     * @param output
     * @return
     */
    @RequestMapping("/manage/list")
    public String buildingmanagelist(Model output) {
        output.addAttribute("Title","楼盘框架栋座列表");
        output.addAttribute("cityShortEname",appConfig.getCityInfoName());
        return "building/managelist";
    }

    /**
     * 批量锁定栋座
     * @param request
     * @return
     */
    @PostMapping("/batchlock")
    @ResponseBody
    public DataResult<Boolean> batchSetLockBuilding(@RequestBody BatchSetLockBuildingRequest request) {
        return buildingService.batchSetLockBuilding(request);
    }

    /**
     * 批量生成栋座
     * @param request
     * @return
     */
    @PostMapping("/batchGenerate")
    @ResponseBody
    public DataResult<Boolean> batchGenerateBuilding(@RequestBody BatchGenerateBuildingRequest request) {
        return buildingService.batchGenerateBuilding(request);
    }

    /**
     * 批量转移栋座
     * @param request
     * @return
     */
    @PostMapping("/transfer")
    @ResponseBody
    public DataResult<Boolean> batchTransferBuilding(@RequestBody BatchTransferBuildingRequest request) {
        return buildingService.batchTransferBuilding(request);
    }

    /**
     * 栋座列表
     * @param request
     * @return
     */
    @PostMapping("/info/list")
    @ResponseBody
    public PagingResult<EstateFrameBuildingInfoView> queryEstateFrameBuildingInfoList(@RequestBody SearchBuildingRequest request) {
        PagingResult<EstateFrameBuildingInfoView> pagingResult = buildingService.queryEstateFrameBuildingInfoList(request);
        return pagingResult;
    }

    /**
     * 新增编辑栋座
     * @param views
     * @return
     */
    @PostMapping("/detail/edit")
    @ResponseBody
    public DataResult<Boolean> editEstateFrameBuildingDetail(@RequestBody List<EstateFrameBuildingDetailView> views) {
        DataResult<Boolean> dataResult = buildingService.editEstateFrameBuildingDetail(views);
        return dataResult;
    }

    /**
     * 栋座详情
     * @param request
     * @return
     */
    @PostMapping("/detail")
    @ResponseBody
    public DataResult<EstateFrameBuildingDetailView> queryEstateFrameBuildingDetail(@RequestBody GetBuildingByIdRequest request) {
        DataResult<EstateFrameBuildingDetailView> dataResult = buildingService.queryEstateFrameBuildingDetail(request);
        return dataResult;
    }

    /**
     * 删除栋座
     * @param request
     * @return
     */
    @PostMapping("/delete")
    @ResponseBody
    public DataResult<Boolean> deleteEstateFrameBuilding(@RequestBody DeleteBuildingRequest request) {
        DataResult<Boolean> dataResult = buildingService.deleteEstateFrameBuilding(request);
        return dataResult;
    }

    /**
     * 合并栋座
     * @param request
     * @return
     */
    @PostMapping("/merge")
    @ResponseBody
    public DataResult<Boolean> batchMergeBuilding(@RequestBody BatchMergeBuildingRequest request) {
        return buildingService.batchMergeBuilding(request);
    }

    /**
     * 批量修改栋座
     * @param request
     * @return
     */
    @PostMapping("/completeyear/update")
    @ResponseBody
    public DataResult<Boolean> updateBuildingCompleteYear(@RequestBody UpdateBuildingCompleteYearRequest request) {
        DataResult<Boolean> dataResult = buildingService.updateBuildingCompleteYear(request);
        return dataResult;
    }





}
