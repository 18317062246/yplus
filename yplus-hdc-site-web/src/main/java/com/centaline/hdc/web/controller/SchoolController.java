package com.centaline.hdc.web.controller;

import com.alibaba.fastjson.JSON;
import com.alibaba.fastjson.JSONObject;
import com.centaline.hdc.entity.dto.request.school.*;
import com.centaline.hdc.web.config.AppConfig;
import com.centaline.hdc.web.service.SchoolService;
import com.github.pagehelper.PageInfo;
import com.centaline.hdc.dubbo.impl.baseinfo.IAuthorizedUserDubboService;
import com.centaline.hdc.dubbo.impl.baseinfo.ISchoolDubboService;
import com.centaline.hdc.entity.dto.DataResult;
import com.centaline.hdc.entity.dto.request.authorizedUser.VerifyPermissionsRequest;
import com.centaline.hdc.entity.po.estate.EstateSchoolPo;
import com.centaline.hdc.entity.po.school.SchoolAdmissionsPo;
import com.centaline.hdc.entity.po.school.SchoolImagePo;
import com.centaline.hdc.entity.po.school.SchoolPo;
import com.centaline.hdc.utils.ConstantUtils;
import io.swagger.annotations.ApiOperation;
import org.apache.dubbo.config.annotation.DubboReference;
import org.apache.poi.ss.usermodel.Row;
import org.apache.poi.ss.usermodel.Sheet;
import org.apache.poi.ss.usermodel.Workbook;
import org.apache.poi.xssf.usermodel.XSSFWorkbook;
import org.springframework.core.io.ClassPathResource;
import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.util.CollectionUtils;
import org.springframework.web.bind.annotation.*;
import org.springframework.web.multipart.MultipartFile;

import javax.annotation.Resource;
import javax.servlet.http.HttpServletRequest;
import javax.servlet.http.HttpServletResponse;
import java.io.*;
import java.net.URLEncoder;
import java.text.SimpleDateFormat;
import java.util.Arrays;
import java.util.Date;
import java.util.HashMap;
import java.util.List;

/**
 * @author wbfancy
 * @version 1.0
 * @date 2022/6/9 14:02
 */
@Controller
@RequestMapping("school")
public class SchoolController {

    @DubboReference(interfaceClass = IAuthorizedUserDubboService.class, registry = ConstantUtils.DUBBO_HDC)
    private IAuthorizedUserDubboService authorizedUserDubboService;

    @DubboReference(interfaceClass = ISchoolDubboService.class, registry = ConstantUtils.DUBBO_HDC)
    private ISchoolDubboService schoolDubboService;

    @Resource
    private AppConfig appConfig;

    @Resource
    private SchoolService schoolService;

    @GetMapping("index")
    public String recycleBin(HttpServletRequest request, Model model){
        VerifyPermissionsRequest verifyPermissionsRequest = new VerifyPermissionsRequest();
        String codes = "hdc.school.manager.edit";
        verifyPermissionsRequest.setCodes(Arrays.asList(codes.split(",")));
        DataResult<HashMap<String, Boolean>> dataResult = authorizedUserDubboService.verifyPermissions(verifyPermissionsRequest);
        if (dataResult.getResultNo() == 0) {
            model.addAttribute("verifyPermissions", JSON.toJSON(dataResult.getResult()));
        }
        String inCentaSpace = request.getParameter("inCentaSpace");
        model.addAttribute("inCentaSpace", inCentaSpace);
        return "schoolManagements/index";
    }

    @GetMapping("schooladmissionsEdit")
    public String schooladmissionsEdit(Model output, GetSchoolAdmissionsByIdRequest request, String type, String schoolID){
        output.addAttribute("type",type);
        GetSchoolByIdRequest getSchoolByIdRequest = new GetSchoolByIdRequest();
        getSchoolByIdRequest.setSchoolId(Integer.valueOf(schoolID));
        DataResult<SchoolPo> schoolById = schoolDubboService.getSchoolById(getSchoolByIdRequest);
        output.addAttribute("school",schoolById);
        if("add".equals(type)){
            return "schoolManagements/schooladmissionsEdit";
        }else{
            DataResult<SchoolAdmissionsPo> schoolAdmissionsById = schoolDubboService.getSchoolAdmissionsById(request);
            output.addAttribute("data", schoolAdmissionsById.getResult());
            return "schoolManagements/schooladmissionsEdit";
        }
    }

    @GetMapping("addSchool")
    public String addSchool(Model output){
        output.addAttribute("cityID",appConfig.getCityInfoId());
        return "schoolManagements/schoolInfo";
    }
    @PostMapping("searchSchool")
    @ResponseBody
    public DataResult<PageInfo<SchoolPo>> searchSchool(@RequestBody SearchSchoolRequest request) {
        return schoolDubboService.searchSchool(request);
    }


    /**
     * 根据学校id列表批量删除学校
     */
    @ApiOperation(value = "根据学校id列表批量删除学校")
    @PostMapping("batchDeleteSchool")
    @ResponseBody
    public DataResult<Boolean> batchDeleteSchool(@RequestBody BatchDeleteSchoolRequest request) {
        return schoolDubboService.batchDeleteSchool(request);
    }


    /**
     * 根据SchoolID获取招生简章列表
     */
    @ApiOperation(value = "根据SchoolID获取招生简章列表")
    @PostMapping("searchSchoolAdmissions")
    @ResponseBody
    public DataResult<List<SchoolAdmissionsPo>> searchSchoolAdmissions(@RequestBody SearchSchoolAdmissionsRequest request) {
        return schoolDubboService.searchSchoolAdmissions(request);
    }


    /**
     * 根据ID删除招生简章
     */
    @ApiOperation(value = "根据ID删除招生简章")
    @PostMapping("deleteSchoolAdmissions")
    @ResponseBody
    public DataResult<Boolean> deleteSchoolAdmissions(@RequestBody DeleteSchoolAdmissionsRequest request) {
        return schoolDubboService.deleteSchoolAdmissions(request);
    }

    /**
     * 新增招生简章
     */
    @ApiOperation(value = "新增招生简章")
    @PostMapping("addSchoolAdmissions")
    @ResponseBody
    public DataResult<Boolean> addSchoolAdmissions(@RequestBody AddSchoolAdmissionsRequest request) {
        return schoolDubboService.addSchoolAdmissions(request);
    }

    /**
     * 根据ID获取招生简章
     */
    @ApiOperation(value = "根据ID获取招生简章")
    @PostMapping("getSchoolAdmissionsById")
    @ResponseBody
    public DataResult<SchoolAdmissionsPo> getSchoolAdmissionsById(@RequestBody GetSchoolAdmissionsByIdRequest request) {
        return schoolDubboService.getSchoolAdmissionsById(request);
    }

    /**
     * 更新招生简章
     */
    @ApiOperation(value = "更新招生简章")
    @PostMapping("updateSchoolAdmissions")
    @ResponseBody
    public DataResult<Boolean> updateSchoolAdmissions(@RequestBody UpdateSchoolAdmissionsRequest request)
    {
        return schoolDubboService.updateSchoolAdmissions(request);
    }


    /**
     * 根据学校id查找学校信息
     */
    @ApiOperation(value = "根据学校id查找学校信息")
    @PostMapping("getSchoolById")
    @ResponseBody
    public DataResult<SchoolPo> getSchoolById(@RequestBody GetSchoolByIdRequest request) {
        GetSchoolImageBySchoolIdRequest imageBySchoolIdRequest = new GetSchoolImageBySchoolIdRequest();
        imageBySchoolIdRequest.setSchoolID(request.getSchoolId());
        List<SchoolImagePo> schoolImagePos = schoolDubboService.getSchoolImageBySchoolId(imageBySchoolIdRequest).getResult();
        SchoolPo schoolPo = schoolDubboService.getSchoolById(request).getResult();
        GetEstateBySchoolIdRequest getEstateBySchoolIdRequest = new GetEstateBySchoolIdRequest();
        getEstateBySchoolIdRequest.setSchoolId(request.getSchoolId());
        List<EstateSchoolPo> estateSchoolPos = schoolDubboService.getEstateBySchoolId(getEstateBySchoolIdRequest).getResult();
        String[] estateNames = estateSchoolPos.stream().map(EstateSchoolPo::getEstateName).toArray(String[]::new);
        schoolPo.setSchoolImgs(schoolImagePos);
        schoolPo.setEstateNames(estateNames);
        return DataResult.Success(schoolPo);
    }

    /**
     * 添加学校信息
     */
    @ApiOperation(value = "添加学校信息")
    @PostMapping("addSchool")
    @ResponseBody
    public DataResult<Boolean> addSchool(@RequestBody AddSchoolRequest request) {
        return schoolDubboService.addSchool(request);
    }

    /**
     * 更新学校信息
     */
    @ApiOperation(value = "更新学校信息")
    @PostMapping("updateSchool")
    @ResponseBody
    public DataResult<Boolean> updateSchool(@RequestBody UpdateSchoolRequest request) {
        return schoolDubboService.updateSchool(request);
    }
    /**
     * 更新学校信息页面
     */
    @ApiOperation(value = "更新学校信息页面")
    @GetMapping("editSchool")
    public String editSchool(Model output,GetSchoolByIdRequest request) {
        SchoolPo schoolPo = schoolDubboService.getSchoolById(request).getResult();
        //学校属性
        Integer schoolProperty = schoolPo.getSchoolProperty() == null ? 0 : schoolPo.getSchoolProperty();
        schoolPo.setSchoolProperty(schoolProperty);
        //学校类型
        Integer schoolType = schoolPo.getSchoolType() == null ? 0 : schoolPo.getSchoolType();
        schoolPo.setSchoolType(schoolType);
        //学校等级
        String schoolGrade = schoolPo.getSchoolGrade() == null ? "''" : schoolPo.getSchoolGrade().toString();
        schoolPo.setSchoolGradeStr(schoolGrade);
        if (schoolPo.getSchoolInfo() != null) {
            schoolPo.setSchoolInfo(schoolPo.getSchoolInfo().replace("\r", "\\r"));
            schoolPo.setSchoolInfo(schoolPo.getSchoolInfo().replace("\n", "\\n"));
        } else {
            schoolPo.setSchoolInfo("");
            schoolPo.setSchoolInfo("");
        }
        output.addAttribute("data", schoolPo);
        GetSchoolImageBySchoolIdRequest getSchoolImageBySchoolIdRequest = new GetSchoolImageBySchoolIdRequest();
        getSchoolImageBySchoolIdRequest.setSchoolID(request.getSchoolId());
        output.addAttribute("imgs", schoolDubboService.getSchoolImageBySchoolId(getSchoolImageBySchoolIdRequest).getResult());
        output.addAttribute("cityID", appConfig.getCityInfoId());
        return "schoolManagements/schoolEdit";
    }

    /**
     * 获取学校图片信息
     */
    @ApiOperation(value = "获取学校图片信息")
    @PostMapping("getSchoolImageBySchoolId")
    @ResponseBody
    public DataResult<List<SchoolImagePo>> getSchoolImageBySchoolId(@RequestBody GetSchoolImageBySchoolIdRequest request) {
        return schoolDubboService.getSchoolImageBySchoolId(request);
    }

    /**
     * 根据学校id查找对应楼盘
     */
    @ApiOperation(value = "根据学校id查找对应楼盘")
    @PostMapping("getEstateBySchoolId")
    @ResponseBody
    public DataResult<List<EstateSchoolPo>> getEstateBySchoolId(@RequestBody GetEstateBySchoolIdRequest request) {
        return schoolDubboService.getEstateBySchoolId(request);
    }

    /**
     * 导入学校excel
     */
    @ApiOperation(value = "导入学校excel")
    @PostMapping("importSchoolExcel")
    @ResponseBody
    public DataResult<Boolean> importSchoolExcel(MultipartFile file) throws IOException {
        return schoolService.importSchoolExcel(file);
    }


    /**
     * 导出学校excel
     */
    @ApiOperation(value = "导出学校excel")
    @GetMapping("outSchoolExcel")
    @ResponseBody
    public void outSchoolExcel(HttpServletResponse response,SearchSchoolRequest request) throws IOException {
        //获取要下载的模板名称
        String fileName = "template/schoolOutTemplate.xlsx";
        if(appConfig.isShangHai())
        {
            fileName = "template/schoolOutTemplate_sh.xlsx";
        }
        ClassPathResource file = new ClassPathResource(fileName);
        InputStream inputStream = file.getInputStream();
        //创建工作薄
        Workbook workbook = new XSSFWorkbook(inputStream);
        //获得工作表
        Sheet sheet = workbook.getSheetAt(1);
        DataResult<PageInfo<SchoolPo>> pageInfoDataResult = schoolDubboService.searchSchool(request);
        JSONObject jsonObject = JSON.parseObject(JSON.toJSONString(pageInfoDataResult));
        List<SchoolPo> schoolPos = jsonObject.getJSONObject("result").getJSONArray("list").toJavaList(SchoolPo.class);
        for (int i = 0; i < schoolPos.size(); i++) {
            Row row = sheet.createRow(i + 1);
            //基本信息回填
            row.createCell(0).setCellValue(schoolPos.get(i).getSchoolName());
            row.createCell(1).setCellValue(schoolPos.get(i).getSchoolShortName() == null ?"":schoolPos.get(i).getSchoolShortName());
            row.createCell(2).setCellValue(schoolPos.get(i).getSchoolAddress());
            row.createCell(3).setCellValue(schoolPos.get(i).getSchoolGradeName());
            row.createCell(4).setCellValue(schoolPos.get(i).getDistrictName());
            row.createCell(5).setCellValue(schoolPos.get(i).getGscopeName());
            row.createCell(6).setCellValue(schoolPos.get(i).getSchoolTypeName());
            row.createCell(7).setCellValue(schoolPos.get(i).getLongitudes().doubleValue());
            row.createCell(8).setCellValue(schoolPos.get(i).getLatitudes().doubleValue());
            row.createCell(9).setCellValue(schoolPos.get(i).getSchoolPropertyName());
            row.createCell(10).setCellValue(schoolPos.get(i).getSequence() == null ? "" : schoolPos.get(i).getSequence().toString());
            row.createCell(11).setCellValue(schoolPos.get(i).getRecommendLabel() == null ? "" : schoolPos.get(i).getRecommendLabel());
            row.createCell(12).setCellValue(schoolPos.get(i).getEnrollmentYear() == null ? "" : schoolPos.get(i).getEnrollmentYear()+"");
            row.createCell(13).setCellValue(schoolPos.get(i).getEnrollmentScore() == null ? "" : schoolPos.get(i).getEnrollmentScore()+"");
            row.createCell(14).setCellValue(schoolPos.get(i).getFeatureLabel() == null ? "" : schoolPos.get(i).getFeatureLabel());
            row.createCell(15).setCellValue(schoolPos.get(i).getSchoolInfo() == null ? "" : schoolPos.get(i).getSchoolInfo());
            row.createCell(16).setCellValue(schoolPos.get(i).getHeadMasterInfo() == null ? "" : schoolPos.get(i).getHeadMasterInfo());
            row.createCell(17).setCellValue(schoolPos.get(i).getTeachersInfo() == null ? "" : schoolPos.get(i).getTeachersInfo());
            row.createCell(18).setCellValue(schoolPos.get(i).getFacilitiesInfo() == null ? "" : schoolPos.get(i).getFacilitiesInfo());
            row.createCell(19).setCellValue(schoolPos.get(i).getAwardsInfo() == null ? "" : schoolPos.get(i).getAwardsInfo());
            row.createCell(20).setCellValue(schoolPos.get(i).getSchoolFeature() == null ? "" : schoolPos.get(i).getSchoolFeature());
            row.createCell(21).setCellValue(schoolPos.get(i).getTrafficInfo() == null ? "" : schoolPos.get(i).getTrafficInfo());
            row.createCell(22).setCellValue(schoolPos.get(i).getEnrollmentTel() == null ? "" : schoolPos.get(i).getEnrollmentTel());
            //招生简章年份+招生简章描述
            SearchSchoolAdmissionsRequest searchSchoolAdmissionsRequest = new SearchSchoolAdmissionsRequest();
            searchSchoolAdmissionsRequest.setSchoolID(schoolPos.get(i).getSchoolID());
            DataResult<List<SchoolAdmissionsPo>> listDataResult = schoolDubboService.searchSchoolAdmissions(searchSchoolAdmissionsRequest);
            List<SchoolAdmissionsPo> result1 = JSON.parseObject(JSON.toJSONString(listDataResult)).getJSONArray("result").toJavaList(SchoolAdmissionsPo.class);
            if(!CollectionUtils.isEmpty(result1)){
                row.createCell(23).setCellValue(result1.get(0).getDescription());
            }
            //获取对应小区IDS
            GetEstateBySchoolIdRequest getEstateBySchoolIdRequest = new GetEstateBySchoolIdRequest();
            getEstateBySchoolIdRequest.setSchoolId(schoolPos.get(i).getSchoolID());
            DataResult<List<EstateSchoolPo>> estateBySchoolId = schoolDubboService.getEstateBySchoolId(getEstateBySchoolIdRequest);
            List<EstateSchoolPo> result = JSON.parseObject(JSON.toJSONString(estateBySchoolId)).getJSONArray("result").toJavaList(EstateSchoolPo.class);
            String estateIds = "";
            for (int j = 0; j < result.size(); j++) {
                estateIds += result.get(j).getEstateID() + ",";
            }
            row.createCell(24).setCellValue(estateIds.equals("") ? "": estateIds.substring(0,estateIds.length() - 1));
        }
        SimpleDateFormat sdf = new SimpleDateFormat("yyyyMMddhhmmss");
        // 设置response的Header
        response.setCharacterEncoding("UTF-8");
        //Content-Disposition的作用：告知浏览器以何种方式显示响应返回的文件，用浏览器打开还是以附件的形式下载到本地保存
        //attachment表示以附件方式下载 inline表示在线打开 "Content-Disposition: inline; filename=文件名.mp3"
        // filename表示文件的默认名称，因为网络传输只支持URL编码的相关支付，因此需要将文件名URL编码后进行传输,前端收到后需要反编码才能获取到真正的名称
        response.addHeader("Content-Disposition", "attachment;filename=" + URLEncoder.encode(sdf.format(new Date()) + ".xlsx", "UTF-8"));
        // 告知浏览器文件的大小
        response.addHeader("Pargam", "no-cache");
        response.addHeader("Cache-Control", "no-cache");
        response.setContentType("application/octet-stream;charset=UTF-8");
        OutputStream os = response.getOutputStream();
        workbook.write(os);
        os.flush();
        os.close();
    }

    /**
     * 楼盘跳转招生简章
     */
    @ApiOperation(value = "楼盘跳转招生简章")
    @GetMapping("estateJumpSchool")
    public String estateJumpSchool(Model output, Integer schoolID, String schoolName){
        output.addAttribute("schoolID",schoolID);
        output.addAttribute("schoolName",schoolName);
        return "schoolManagements/estateJumpAdmissions";
    }

    /**
     * 下载导入应用模板
     *
     * @return
     */
    @ResponseBody
    @GetMapping(value = "downLoadTemplate")
    public void getApplicationTemplate(HttpServletRequest req, HttpServletResponse res) {
        try {
            //获取要下载的模板名称
            String fileName = "schoolTemplate.xlsx";
            if(appConfig.isShangHai())
            {
                fileName = "schoolTemplate_sh.xlsx";
            }
            //设置要下载的文件的名称
            res.setHeader("Content-disposition", "attachment;fileName=" + fileName);
            //通知客服文件的MIME类型
            res.setContentType("application/vnd.ms-template;charset=UTF-8");
            //获取文件的路径
            ClassPathResource file = new ClassPathResource("/template/" + fileName);
            InputStream inputStream = file.getInputStream();
            //读取excel模板
            XSSFWorkbook workbook = new XSSFWorkbook(inputStream);
            OutputStream os = res.getOutputStream();
            workbook.write(os);
            os.flush();
            os.close();
        } catch (Exception ex) {
            ex.printStackTrace();
        }
    }
}
