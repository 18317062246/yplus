package com.centaline.hdc.web.controller;

import com.alibaba.fastjson.JSON;
import com.alibaba.fastjson.JSONArray;
import com.centaline.hdc.entity.dto.request.estate.*;
import com.centaline.hdc.entity.vo.EstateFrameDetailView;
import com.github.pagehelper.PageInfo;
import com.centaline.hdc.dubbo.impl.baseinfo.IAuthorizedUserDubboService;
import com.centaline.hdc.dubbo.impl.baseinfo.IDistrictDubboService;
import com.centaline.hdc.dubbo.impl.baseinfo.ILineDubboService;
import com.centaline.hdc.dubbo.impl.baseinfo.ISchoolDubboService;
import com.centaline.hdc.dubbo.impl.estate.IBuildingDubboService;
import com.centaline.hdc.dubbo.impl.estate.IBuildingFloorDubboService;
import com.centaline.hdc.dubbo.impl.estate.IEstateDubboService;
import com.centaline.hdc.entity.dto.DataResult;
import com.centaline.hdc.entity.dto.request.authorizedUser.VerifyPermissionsRequest;
import com.centaline.hdc.entity.dto.request.building.EditBuildingRequest;
import com.centaline.hdc.entity.dto.request.building.GetBuildingByIdRequest;
import com.centaline.hdc.entity.dto.request.building.SearchBuildingRequest;
import com.centaline.hdc.entity.dto.request.buildingFloor.GetBuildingFloorByBuildingIdRequest;
import com.centaline.hdc.entity.dto.request.school.SearchSchoolRequest;
import com.centaline.hdc.entity.enums.FunctionModuleEnum;
import com.centaline.hdc.entity.po.building.BuildingFloorPo;
import com.centaline.hdc.entity.po.building.BuildingPo;
import com.centaline.hdc.entity.po.estate.EstateFilePo;
import com.centaline.hdc.entity.po.estate.EstateImgPo;
import com.centaline.hdc.entity.po.estate.EstatePo;
import com.centaline.hdc.entity.po.estate.EstateSchoolPo;
import com.centaline.hdc.entity.po.house.HouseTypeImgPo;
import com.centaline.hdc.entity.po.school.SchoolPo;
import com.centaline.hdc.utils.ConstantUtils;
import com.centaline.hdc.web.config.AppConfig;
import com.centaline.hdc.web.utils.IOUtils;
import com.centaline.hdc.web.utils.PdfUtil;
import com.centaline.hdc.web.utils.ZipUtils;
import org.apache.dubbo.config.annotation.DubboReference;
import org.springframework.http.HttpHeaders;
import org.springframework.http.HttpStatus;
import org.springframework.http.MediaType;
import org.springframework.http.ResponseEntity;
import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.util.CollectionUtils;
import org.springframework.web.bind.annotation.*;

import javax.annotation.Resource;
import javax.servlet.http.HttpServletRequest;
import javax.servlet.http.HttpServletResponse;
import java.io.*;
import java.net.URLEncoder;
import java.text.SimpleDateFormat;
import java.util.*;
import java.util.stream.Collectors;

/**
 * @author wbluokang
 */
@Controller
@RequestMapping("estatemanage")
public class EstateController {

    @Resource
    private AppConfig appConfig;

    @DubboReference(interfaceClass = IAuthorizedUserDubboService.class, registry = ConstantUtils.DUBBO_HDC)
    private IAuthorizedUserDubboService authorizedUserDubboService;

    @DubboReference(interfaceClass = IDistrictDubboService.class, registry = ConstantUtils.DUBBO_HDC)
    private IDistrictDubboService districtDubboService;

    @DubboReference(interfaceClass = ILineDubboService.class, registry = ConstantUtils.DUBBO_HDC)
    private ILineDubboService lineDubboService;

    @DubboReference(interfaceClass = IEstateDubboService.class, registry = ConstantUtils.DUBBO_HDC)
    private IEstateDubboService estateDubboService;

    @DubboReference(interfaceClass = ISchoolDubboService.class, registry = ConstantUtils.DUBBO_HDC)
    private ISchoolDubboService schoolDubboService;

    @DubboReference(interfaceClass = IBuildingDubboService.class, registry = ConstantUtils.DUBBO_HDC)
    private IBuildingDubboService buildingDubboService;

    @DubboReference(interfaceClass = IBuildingFloorDubboService.class, registry = ConstantUtils.DUBBO_HDC)
    private IBuildingFloorDubboService buildingFloorDubboService ;

    @GetMapping("index")
    public String index(HttpServletRequest request, Model model) {
        String inCentaSpace = request.getParameter("inCentaSpace");
        model.addAttribute("inCentaSpace", inCentaSpace);
        model.addAttribute("cityValue", appConfig.getCityInfoId());
        return "houseManage/index";
    }

    @PostMapping("searchEstate")
    @ResponseBody
    public DataResult<PageInfo<EstatePo>> searchEstate(@RequestBody SearchEstateRequest request) {
        request.setIsEstateManage(true);
        return estateDubboService.searchEstate(request);
    }

    @GetMapping("estatedetail")
    public String getEstateById(@RequestParam("estateId") Integer estateId,
                                @RequestParam("isImage") Integer isImage,
                                HttpServletRequest request, Model model) {
        VerifyPermissionsRequest verifyPermissionsRequest = new VerifyPermissionsRequest();
        String codes = "hdc.estate.manager.information.edit," +
                "hdc.estate.manager.infrastructure.edit," +
                "hdc.estate.manager.info-building.edit," +
                "hdc.estate.manager.info-school.edit," +
                "hdc.estate.manager.images.edit," +
                "hdc.estate.manager.brochure.edit," +
                "hdc.estate.manager.into-advantage.edit," +
                "hdc.estate.manager.info-subway.edit,"+
                "hdc.estate.manager.overview.edit,"+
                "hdc.estate.manager.assorted.edit,"+
                "hdc.estate.manager.port-property.edit";
        verifyPermissionsRequest.setCodes(Arrays.asList(codes.split(",")));
        DataResult<HashMap<String, Boolean>> dataResult = authorizedUserDubboService.verifyPermissions(verifyPermissionsRequest);
        model.addAttribute("estateId", estateId);
        model.addAttribute("isImage", isImage);
        if (dataResult.getResultNo() == 0) {
            model.addAttribute("verifyPermissions", JSON.toJSON(dataResult.getResult()));
        }
        String inCentaSpace = request.getParameter("inCentaSpace");
        model.addAttribute("inCentaSpace", inCentaSpace);
        model.addAttribute("sensitive", appConfig.getSensitive());
        return "houseManage/estateDetail";
    }

    @PostMapping("getEstateById")
    @ResponseBody
    public DataResult<EstatePo> getEstateById(@RequestBody GetEstateByIdRequest request) {
        return estateDubboService.getEstateById(request);
    }

    @PostMapping("searchBuilding")
    @ResponseBody
    public DataResult<PageInfo<BuildingPo>> searchBuilding(@RequestBody SearchBuildingRequest request) {
        return buildingDubboService.searchBuilding(request);
    }

    @PostMapping("getBuildingById")
    @ResponseBody
    public DataResult<BuildingPo> getBuildingById(@RequestBody GetBuildingByIdRequest request) {
        return buildingDubboService.getBuildingById(request);
    }

    @PostMapping("getBuildingFloorByBuildingId")
    @ResponseBody
    public DataResult<List<BuildingFloorPo>> getBuildingFloorByBuildingId(@RequestBody GetBuildingFloorByBuildingIdRequest request) {
        return buildingFloorDubboService.getBuildingFloorByBuildingId(request);
    }

    @PostMapping("editBuilding")
    @ResponseBody
    public DataResult<Boolean> editBuilding(@RequestBody EditBuildingRequest request) {
        return buildingDubboService.editBuilding(request);
    }

    @PostMapping("editPeerCompanyEstateById")
    @ResponseBody
    public DataResult<Boolean> editPeerCompanyEstateById(@RequestBody EditPeerCompanyEstateRequest editPeerCompanyEstateRequest) {
        DataResult<Boolean> dataResult = estateDubboService.EditPeerCompanyEstateById(editPeerCompanyEstateRequest);
        return dataResult;
    }

    @PostMapping("getEstateSchoolByEstateId")
    @ResponseBody
    public DataResult<List<EstateSchoolPo>> getEstateSchoolByEstateId(@RequestBody GetEstateSchoolByEstateIdRequest request) {
        return estateDubboService.getEstateSchoolByEstateId(request);
    }

    @PostMapping("deleteEstateSchool")
    @ResponseBody
    public DataResult<Boolean> deleteEstateSchool(@RequestBody DeleteEstateSchoolRequest request) {
        return estateDubboService.deleteEstateSchools(request);
    }

    @PostMapping("addEstateSchool")
    @ResponseBody
    public DataResult<Boolean> addEstateSchool(@RequestBody AddEstateSchoolRequest request) {
        return estateDubboService.addEstateSchools(request);
    }

    @PostMapping("searchSchool")
    @ResponseBody
    public DataResult<PageInfo<SchoolPo>> searchSchool(@RequestBody SearchSchoolRequest request) {
        return schoolDubboService.searchSchool(request);
    }

    @PostMapping("getEstateFileByEstateId")
    @ResponseBody
    public DataResult<List<EstateFilePo>> getEstateFileByEstateId(@RequestBody GetAllEstateFileRequest request) {
        return estateDubboService.getEstateFileByEstateId(request);
    }

    @PostMapping("addEstateFile")
    @ResponseBody
    public DataResult<Boolean> addEstateFile(@RequestBody AddEstateFileRequest request) {
        return estateDubboService.addEstateFile(request);
    }

    @PostMapping("deleteEstateFile")
    @ResponseBody
    public DataResult<Boolean> deleteEstateFile(@RequestBody DeleteEstateFileRequest request) {
        return estateDubboService.deleteEstateFile(request);
    }

    @PostMapping("getEstateImg")
    @ResponseBody
    public DataResult<List<EstateImgPo>> getEstateImg(@RequestBody GetEstateImgReguest request) {
        return estateDubboService.getEstateImg(request);
    }

    @PostMapping("getHouseTypeImg")
    @ResponseBody
    public DataResult<List<HouseTypeImgPo>> getHouseTypeImg(@RequestBody GetHouseTypeImgReguest request) {
        return estateDubboService.getHouseTypeImg(request);
    }

    @PostMapping("addSingleHouseTypeImg")
    @ResponseBody
    public DataResult<Boolean> addSingleHouseTypeImg(@RequestBody AddSingleHouseTypeImgRequest request) {
        return estateDubboService.addSingleHouseTypeImg(request);
    }

    @PostMapping("addSingleEstateImg")
    @ResponseBody
    public DataResult<Boolean> addSingleEstateImg(@RequestBody AddSingleEstateImgRequest request) {
        return estateDubboService.addSingleEstateImg(request);
    }

    @PostMapping("addHouseTypeImg")
    @ResponseBody
    public DataResult<Boolean> addHouseTypeImg(@RequestBody AddHouseTypeImgRequest request) {
        return estateDubboService.addHouseTypeImg(request);
    }

    @PostMapping("addEstateImg")
    @ResponseBody
    public DataResult<Boolean> addEstateImg(@RequestBody AddEstateImgRequest request) {
        return estateDubboService.addEstateImg(request);
    }

    @PostMapping("editEstate")
    @ResponseBody
    public DataResult<Boolean> editEstate(@RequestBody EditEstateRequest request) {
        request.getModel().setOperationSource(FunctionModuleEnum.EstateManager.getKey());
        return estateDubboService.editEstate(request);
    }

    @PostMapping("addOrUpdateEstateAdvantage")
    @ResponseBody
    public DataResult<Boolean> addOrUpdateEstateAdvantage(@RequestBody AddOrUpdateEstateAdvantageRequest request) {
        return estateDubboService.addOrUpdateEstateAdvantage(request);
    }

    @PostMapping("getEstateAdvantage")
    @ResponseBody
    public DataResult<String> getEstateAdvantage(@RequestBody GetEstateAdvantageRequest request) {
        return estateDubboService.getEstateAdvantage(request);
    }

    /**
     * 下载
     */
    @GetMapping(value = "/download")
    public void download(HttpServletResponse response, HttpServletRequest request,
                         @RequestParam("estateId") int estateId,
                         @RequestParam("imageType") int imageType) throws IOException {
        List<String> imgPaths;
        if (imageType == 1) {
            // 户型图
            GetHouseTypeImgReguest reguest = new GetHouseTypeImgReguest();
            reguest.setEstateId(estateId);
            DataResult<List<HouseTypeImgPo>> result = estateDubboService.getHouseTypeImg(reguest);
            String imagesStr = JSON.toJSONString(result.getResult());
            List<HouseTypeImgPo> houseTypeImgPos = JSONArray.parseArray(imagesStr, HouseTypeImgPo.class);
            imgPaths = houseTypeImgPos.stream().map(HouseTypeImgPo::getImgPath).collect(Collectors.toList());
        } else {
            GetEstateImgReguest imgRequest = new GetEstateImgReguest();
            imgRequest.setEstateId(estateId);
            imgRequest.setImgType(imageType);
            DataResult<List<EstateImgPo>> houseTypeImgPos = estateDubboService.getEstateImg(imgRequest);
            String imagesStr = JSON.toJSONString(houseTypeImgPos.getResult());
            List<EstateImgPo> estateImgPos = JSONArray.parseArray(imagesStr, EstateImgPo.class);
            imgPaths = estateImgPos.stream().map(EstateImgPo::getImgPath).collect(Collectors.toList());
        }
        if (CollectionUtils.isEmpty(imgPaths)) {
            return;
        }
        // 配置文件下载
        response.setHeader("content-type", "application/octet-stream");
        response.setContentType("application/octet-stream");
        // 压缩包文件名
        SimpleDateFormat fileZipName = new SimpleDateFormat("yyyyMMddhhmmss");
        // 下载文件时候防止显示中文乱码 指定文件类型 .zip
        String imageString = "";
        if (imageType == 44) {
            imageString = "大厦图";
        } else if (imageType == 1) {
            imageString = "户型图";
        } else if (imageType == 25) {
            imageString = "小区图";
        } else {
            imageString = "平层图";
        }
        response.setHeader("Content-Disposition", "attachment;filename=" + URLEncoder.encode(fileZipName.format(new Date()).concat(imageString) + ".zip", "UTF-8"));
        ZipUtils.getZipFile(IOUtils.getByte(imgPaths), response.getOutputStream());
    }

    /**
     * 楼盘优势导出PDF
     * */
    @GetMapping(value = "/downLoadPdf")
    public ResponseEntity<byte[]> downLoadPdf(@RequestParam("estateId") int estateId, @RequestParam("estateName") String estateName) {
        ResponseEntity<byte[]> responseEntity = null;
        try {
            HttpHeaders headers = new HttpHeaders();
            String filename = new String(estateName.concat("楼盘优势.pdf").getBytes("utf-8"), "iso-8859-1");
            headers.setContentDispositionFormData("attachment", filename);
            headers.setContentType(MediaType.APPLICATION_OCTET_STREAM);
            GetEstateAdvantageRequest getEstateAdvantageRequest = new GetEstateAdvantageRequest();
            getEstateAdvantageRequest.setEstateId(estateId);
            String content = estateDubboService.getEstateAdvantage(getEstateAdvantageRequest).getResult();
            content = content.replace("&", "&amp;");
            content = content.replace("&amp;nbsp;", "&nbsp;");
            String htmlContent = "<!DOCTYPE html PUBLIC \"-//W3C//DTD XHTML 1.0 Strict//EN\" \"http://www.w3.org/TR/xhtml1/DTD/xhtml1-frameset.dtd\">" +
                    "<html><head></head><body style=\"font-family: SimSun;\">" +
                    "<div style=\"word-break: break-all;width: 100%;word-wrap: break-word;\">" + content + "</div></body></html>";
            byte[] bytes = PdfUtil.htmlToPdf(htmlContent);
            responseEntity = new ResponseEntity<>(bytes, headers, HttpStatus.CREATED);
        } catch (Exception e) {
            e.printStackTrace();
        }
        return responseEntity;
    }

    /*
     * @Author huzq
     * @Description   根据楼盘名称和 栋座名称，模糊查询
     * @Date 17:43 2022/9/8
     * @Param [request]
     * @return com.github.pagehelper.PageInfo<com.centaline.hdc.entity.po.building.BuildingPo>
     **/
    @PostMapping("searchBuildingList")
    @ResponseBody
    public DataResult<PageInfo<BuildingPo>> searchBuildingList(@RequestBody SearchBuildingRequest request) {
        return buildingDubboService.searchBuildingList(request);
    }

}
