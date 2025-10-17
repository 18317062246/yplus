package com.centaline.hdc.web.controller;

import com.centaline.hdc.entity.dto.DataResult;
import com.centaline.hdc.entity.dto.PagingResult;
import com.centaline.hdc.entity.vo.CommunityInfoView;
import com.centaline.hdc.entity.vo.EstateFrameDetailView;
import com.centaline.hdc.entity.dto.request.estate.DeleteEstateRequest;
import com.centaline.hdc.entity.dto.request.estate.GetEstateByIdRequest;
import com.centaline.hdc.entity.dto.request.estate.SearchEstateRequest;
import com.centaline.hdc.entity.dto.request.estate.TransferEstateRequest;
import com.centaline.hdc.entity.dto.request.file.ImportEstateReguest;
import com.centaline.hdc.web.config.AppConfig;
import com.centaline.hdc.web.service.EstateFrameService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.ResponseBody;

import javax.annotation.Resource;
import javax.servlet.ServletContext;
import javax.servlet.http.HttpServletRequest;

@Controller
@RequestMapping("/estateframe")
public class EstateFrameController {

    @Resource
    private AppConfig appConfig;

    @Autowired
    private EstateFrameService estateFrameService;

    @Autowired
    private ServletContext context;

    /**
     * 楼盘框架列表
     * @param output
     * @return
     */
    @RequestMapping("/manage/list")
    public String managelist(HttpServletRequest request, Model output) {
        String inCentaSpace = request.getParameter("inCentaSpace");
        output.addAttribute("inCentaSpace", inCentaSpace);
        output.addAttribute("Title","楼盘框架列表");
        output.addAttribute("cityValue", appConfig.getCityInfoId());
        return "estateframe/managelist";
    }

    /**
     * 新增编辑楼盘框架
     * @param output
     * @param estateID
     * @return
     */
    @RequestMapping("/manage/edit")
    public String manageEdit(Model output,Integer estateID) {
        output.addAttribute("Title", estateID == null ? "楼盘框架新增" : "楼盘框架编辑");
        output.addAttribute("cityValue", appConfig.getCityInfoId());
        return "estateframe/manageedit";
    }

    /**
     * 查询磐石小区
     * @param output
     * @return
     */
    @RequestMapping("/village/search")
    public String searchVillage(Model output) {
        output.addAttribute("Title","查询磐石小区");
        return "estateframe/village/search";
    }

    /**
     * 楼盘框架列表
     * @param request
     * @return
     */
    @PostMapping("/info/list")
    @ResponseBody
    public PagingResult<CommunityInfoView> queryCommunityInfoList(@RequestBody SearchEstateRequest request) {
        PagingResult<CommunityInfoView> pagingResult = estateFrameService.queryCommunityInfos(request);
        return pagingResult;
    }


    /**
     * 新增编辑楼盘框架
     * @param communityDetailView
     * @return
     */
    @PostMapping("/detail/edit")
    @ResponseBody
    public DataResult<Boolean> editCommunityDetail(@RequestBody EstateFrameDetailView communityDetailView) {
        DataResult<Boolean> dataResult = estateFrameService.editCommunityDetail(communityDetailView);
        return dataResult;
    }

    /**
     * 删除楼盘框架
     * @param request
     * @return
     */
    @PostMapping("/delete")
    @ResponseBody
    public DataResult<Boolean> deleteCommunity(@RequestBody DeleteEstateRequest request){
        return estateFrameService.deleteCommunity(request);
    }

    /**
     * 楼盘框架详情
     * @param request
     * @return
     */
    @PostMapping("/detail")
    @ResponseBody
    public DataResult<EstateFrameDetailView> queryEstateFrameDetail(@RequestBody GetEstateByIdRequest request) {
        DataResult<EstateFrameDetailView> dataResult = estateFrameService.queryEstateFrameDetail(request);
        return dataResult;
    }

    /**
     * 转移楼盘框架
     * @param request
     * @return
     */
    @PostMapping("/transfer")
    @ResponseBody
    public DataResult<Boolean> transferEstate(@RequestBody TransferEstateRequest request) {
        DataResult<Boolean> dataResult =estateFrameService.transferEstate(request);
        return dataResult;
    }

    /**
     * 导入楼盘框架
     * @param request
     * @return
     */
    @PostMapping("/estate/import")
    @ResponseBody
    public DataResult<Boolean>  importEstate(@RequestBody ImportEstateReguest request){
        DataResult<Boolean> dataResult = estateFrameService.importEstate(request);
        return dataResult;
    }

}
