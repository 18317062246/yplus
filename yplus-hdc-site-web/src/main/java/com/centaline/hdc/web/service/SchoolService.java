package com.centaline.hdc.web.service;

import com.alibaba.fastjson.JSON;
import com.alibaba.fastjson.JSONObject;
import com.centaline.hdc.entity.dto.request.school.*;
import com.centaline.hdc.web.config.AppConfig;
import com.github.pagehelper.PageInfo;
import com.centaline.hdc.dubbo.impl.baseinfo.IDistrictDubboService;
import com.centaline.hdc.dubbo.impl.baseinfo.IEnumItemDubboService;
import com.centaline.hdc.dubbo.impl.baseinfo.IGscopeDubboService;
import com.centaline.hdc.dubbo.impl.baseinfo.ISchoolDubboService;
import com.centaline.hdc.entity.dto.DataResult;
import com.centaline.hdc.entity.dto.ResultCode;
import com.centaline.hdc.entity.dto.request.district.GetAllDistrictRequest;
import com.centaline.hdc.entity.dto.request.enumItem.SearchEnumItemRequest;
import com.centaline.hdc.entity.dto.request.gscope.GetGscopeByIdRequest;
import com.centaline.hdc.entity.dto.request.gscope.SearchGscopeRequest;
import com.centaline.hdc.entity.po.baseInfo.DistrictPo;
import com.centaline.hdc.entity.po.baseInfo.GscopePo;
import com.centaline.hdc.entity.po.enumItem.EnumItemPo;
import com.centaline.hdc.entity.po.school.SchoolAdmissionsPo;
import com.centaline.hdc.entity.po.school.SchoolPo;
import com.centaline.hdc.utils.ConstantUtils;
import org.apache.commons.lang3.StringUtils;
import org.apache.dubbo.config.annotation.DubboReference;
import org.apache.poi.ss.usermodel.Cell;
import org.apache.poi.ss.usermodel.Row;
import org.apache.poi.ss.usermodel.Sheet;
import org.apache.poi.ss.usermodel.Workbook;
import org.apache.poi.xssf.usermodel.XSSFWorkbook;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;
import org.springframework.web.multipart.MultipartFile;

import java.io.IOException;
import java.io.InputStream;
import java.math.BigDecimal;
import java.util.*;
import java.util.stream.Collectors;

/**
 * 学校服务接
 * */
@Service
public class SchoolService {

    @DubboReference(interfaceClass = ISchoolDubboService.class, registry = ConstantUtils.DUBBO_HDC)
    private ISchoolDubboService schoolDubboService;

    @DubboReference(interfaceClass = IDistrictDubboService.class, registry = ConstantUtils.DUBBO_HDC)
    private IDistrictDubboService districtDubboService;

    @DubboReference(interfaceClass = IEnumItemDubboService.class, registry = ConstantUtils.DUBBO_HDC)
    private IEnumItemDubboService enumItemDubboService;

    @DubboReference(interfaceClass = IGscopeDubboService.class, registry = ConstantUtils.DUBBO_HDC)
    private IGscopeDubboService gscopeDubboService;

    @Autowired
    private AppConfig appConfig;
    // 必输项
    private int[] rows = {0,2,3,4,5,6,7,8,9,12,23};
    private List<DistrictPo> districtList = null;
    private List<EnumItemPo> schoolTypeList = null;
    private List<EnumItemPo> schoolGradeList = null;
    private List<EnumItemPo> schooPropertysList = null;
    private List<GscopePo> gscopeList = null;


    public DataResult<List<SchoolAdmissionsPo>> searchSchoolAdmissions(SearchSchoolAdmissionsRequest request) {
        return schoolDubboService.searchSchoolAdmissions(request);
    }

    public DataResult<Boolean> updateSchoolAdmissions(UpdateSchoolAdmissionsRequest request) {
        return schoolDubboService.updateSchoolAdmissions(request);
    }

    public DataResult<Boolean> checkSchoolName(CheckSchoolNameRequest request) {
        return schoolDubboService.checkSchoolName(request);
    }

    public DataResult<Boolean> importSchoolExcel(MultipartFile file) throws IOException {
        //初始化字典数据,避免每次都查询
        initData();
        List<Integer> rowsList = Arrays.stream(rows).boxed().collect(Collectors.toList());
        InputStream inputStream = file.getInputStream();
        //创建工作薄
        Workbook workbook = null;
        //获得工作表
        Sheet sheet = null;
        //获得行
        //先检查数据是否合法,必填数据是否填写
        try {
            workbook = new XSSFWorkbook(inputStream);
            sheet = workbook.getSheetAt(1);
            Row title = sheet.getRow(0);
            if (!("学校名称".equals(title.getCell(0).getStringCellValue()) &&
                    "学校别名".equals(title.getCell(1).getStringCellValue()) &&
                    "学校地址".equals(title.getCell(2).getStringCellValue()) &&
                    "学校等级".equals(title.getCell(3).getStringCellValue()) &&
                    "官网行政区".equals(title.getCell(4).getStringCellValue()) &&
                    "板块".equals(title.getCell(5).getStringCellValue()) &&
                    "类型".equals(title.getCell(6).getStringCellValue()) &&
                    "经度".equals(title.getCell(7).getStringCellValue()) &&
                    "纬度".equals(title.getCell(8).getStringCellValue()) &&
                    "公/私".equals(title.getCell(9).getStringCellValue()) &&
                    "排序分".equals(title.getCell(10).getStringCellValue()) &&
                    "推荐标签".equals(title.getCell(11).getStringCellValue()) &&
                    "年份".equals(title.getCell(12).getStringCellValue()) &&
                    "入学积分".equals(title.getCell(13).getStringCellValue()) &&
                    "特色标签".equals(title.getCell(14).getStringCellValue()) &&
                    "学校简介".equals(title.getCell(15).getStringCellValue()) &&
                    "校长介绍".equals(title.getCell(16).getStringCellValue()) &&
                    "师资力量".equals(title.getCell(17).getStringCellValue()) &&
                    "硬件设施".equals(title.getCell(18).getStringCellValue()) &&
                    "所获奖项".equals(title.getCell(19).getStringCellValue()) &&
                    "学校特色".equals(title.getCell(20).getStringCellValue()) &&
                    "交通情况".equals(title.getCell(21).getStringCellValue()) &&
                    "招生电话".equals(title.getCell(22).getStringCellValue()) &&
                    "招生简章".equals(title.getCell(23).getStringCellValue()) &&
                    "对应小区".equals(title.getCell(24).getStringCellValue()))
            ) {
                return DataResult.Fail(-1, "请使用正确的模板！", false);
            }
        } catch (Exception ex) {
            return DataResult.Fail(-1, "请使用正确的模板！", false);
        }
        for (int i = 1; i <= sheet.getLastRowNum(); i++) {
            Row row = sheet.getRow(i);
            //获得单元格
            for (int j = 0; j < row.getLastCellNum(); j++) {
                Cell cell = row.getCell(j);
                if (cell == null) {
                    if (rowsList.contains(j)) {
                        i++;
                        j++;
                        return DataResult.Fail(-1, "第" + i + "行" + j + "列为必填项不得为空！", false);
                    }
                } else {
                    if (j == 7) {
                        // 经度
                        double longitudes = cell.getNumericCellValue();
                        if (longitudes > 180 || longitudes < 0) {
                            return DataResult.Fail(-1, "第" + i + "行,请输入正确的经度（0-180）！", false);
                        }
                    }
                    if (j == 8) {
                        // 纬度
                        double latitudes = cell.getNumericCellValue();
                        if (latitudes > 90 || latitudes < 0) {
                            return DataResult.Fail(-1, "第" + i + "行,输入正确的纬度（0-90）！", false);
                        }
                    }
                    if (j == 10) {
                        // 排序分
                        if (StringUtils.isNotEmpty(cell.toString())) {
                            try {
                                Double.parseDouble(cell.toString());
                            } catch (Exception ex1) {
                                return DataResult.Fail(-1, "第" + i + "行,输入正确的排序分！", false);
                            }
                        }
                    }
                    if (j == 12) {
                        // 年份
                        try {
                            Double.parseDouble(cell.toString());
                        } catch (Exception ex1) {
                            return DataResult.Fail(-1, "第" + i + "行,输入正确的年份！", false);
                        }
                    }
                    if (j == 24) {
                        // 年份
                        try {
                            if (StringUtils.isNotEmpty(cell.toString())) {
                                String[] estateIds = cell.getStringCellValue().split(",");
                                int[] estates = Arrays.asList(estateIds).stream().mapToInt(Integer::parseInt).toArray();
                            }
                        } catch (Exception ex1) {
                            return DataResult.Fail(-1, "第" + i + "行,输入正确的对应小区（123,1234）/需设置为文本类型！", false);
                        }
                    }
                    cell.setCellType(1);
                }
            }
        }
        //循环行插入
        for (int i = 1; i <= sheet.getLastRowNum(); i++) {
            excelRowToSchool(sheet.getRow(i));
        }
        inputStream.close();
        return DataResult.Success(true, "导入成功");
    }


    public void excelRowToSchool(Row row){
        SchoolPo schoolPo = new SchoolPo();
        //将单元格属性更新为文本型
        for (int i = 0; i < row.getLastCellNum(); i++) {
            if(row.getCell(i) != null){
                row.getCell(i).setCellType(1);
            }
        }
        //赋值学校对象
        schoolPo.setSchoolName(row.getCell(0).getStringCellValue());
        schoolPo.setSchoolShortName(row.getCell(1)==null ? null : row.getCell(1).getStringCellValue());
        schoolPo.setSchoolAddress(row.getCell(2).getStringCellValue());
        schoolPo.setSchoolGrade(this.schoolGradeList.stream().filter(obj -> obj.getItemName().equals(row.getCell(3).getStringCellValue())).findAny().orElse(new EnumItemPo()).getItemID());
        schoolPo.setDistrictID(this.districtList.stream().filter(obj -> obj.getDistrictName().equals(row.getCell(4).getStringCellValue())).findAny().orElse(new DistrictPo()).getDistrictID());
        schoolPo.setGscopeID(this.gscopeList.stream().filter(obj -> obj.getGscopeName().equals(row.getCell(5).getStringCellValue())).findAny().orElse(new GscopePo()).getGscopeID());
        schoolPo.setSchoolType(this.schoolTypeList.stream().filter(obj -> obj.getItemName().equals(row.getCell(6).getStringCellValue())).findAny().orElse(new EnumItemPo()).getItemID());
        schoolPo.setLongitudes(new BigDecimal(row.getCell(7).getStringCellValue()));
        schoolPo.setLatitudes(new BigDecimal(row.getCell(8).getStringCellValue()));
        schoolPo.setSchoolProperty(this.schooPropertysList.stream().filter(obj -> obj.getItemName().equals(row.getCell(9).getStringCellValue())).findAny().orElse(new EnumItemPo()).getItemID());
        schoolPo.setSequence(row.getCell(10) == null || "".equals(row.getCell(10).getStringCellValue())? null :Integer.parseInt(row.getCell(10).getStringCellValue()));
        schoolPo.setRecommendLabel(row.getCell(11) == null ? null : row.getCell(11).getStringCellValue());
        Double v = Double.parseDouble(row.getCell(12).toString());
        schoolPo.setEnrollmentYear(v.intValue());
        schoolPo.setEnrollmentScore(row.getCell(13) == null || StringUtils.isEmpty(row.getCell(13).getStringCellValue()) ? null: row.getCell(13).getStringCellValue());
        schoolPo.setFeatureLabel(row.getCell(14) == null ? null :row.getCell(14) == null ? null :row.getCell(20).getStringCellValue());
        schoolPo.setSchoolInfo(row.getCell(15) == null ? null :row.getCell(15).getStringCellValue());
        schoolPo.setHeadMasterInfo(row.getCell(16) == null ? null :row.getCell(16).getStringCellValue());
        schoolPo.setTeachersInfo(row.getCell(17) == null ? null :row.getCell(17).getStringCellValue());
        schoolPo.setFacilitiesInfo(row.getCell(18) == null ? null :row.getCell(18).getStringCellValue());
        schoolPo.setAwardsInfo(row.getCell(19) == null ? null :row.getCell(19).getStringCellValue());
        schoolPo.setSchoolFeature(row.getCell(20) == null ? null :row.getCell(20).getStringCellValue());
        schoolPo.setTrafficInfo(row.getCell(21) == null ? null :row.getCell(21).getStringCellValue());
        schoolPo.setEnrollmentTel(row.getCell(22) == null ? null :row.getCell(22).getStringCellValue());
        schoolPo.setCityID(appConfig.getCityInfoId());
        GetGscopeByIdRequest getGscopeByIdRequest = new GetGscopeByIdRequest();
        getGscopeByIdRequest.setGscopeId(schoolPo.getGscopeID());
        DataResult<GscopePo> gScope = gscopeDubboService.getGscopeById(getGscopeByIdRequest);
        GscopePo gscopePo = gScope.getResult();
        if (!Objects.equals(gscopePo.getDistrictID(),schoolPo.getDistrictID())) {
            throw new RuntimeException(ResultCode.ImpGScopeNotFound.getCode().toString());
        }
        CheckSchoolNameRequest checkSchoolNameRequest = new CheckSchoolNameRequest();
        checkSchoolNameRequest.setSchoolName(schoolPo.getSchoolName());
        checkSchoolNameRequest.setDistrictId(schoolPo.getDistrictID());
        DataResult<Boolean> result1 = checkSchoolName(checkSchoolNameRequest);
        if (!result1.getResult()) {
            //########添加########
            //封装学校请求参数添加
            AddSchoolRequest addSchoolRequest = new AddSchoolRequest();
            addSchoolRequest.setModel(schoolPo);
            DataResult<Boolean> result = schoolDubboService.addSchool(addSchoolRequest);
            //获取主键schoolID
            SearchSchoolRequest searchSchoolRequest = new SearchSchoolRequest();
            searchSchoolRequest.setSchoolNameMatch(schoolPo.getSchoolName());
            searchSchoolRequest.setPageIndex(1);
            searchSchoolRequest.setPageSize(10);
            DataResult<PageInfo<SchoolPo>> resultSchoolPo = schoolDubboService.searchSchool(searchSchoolRequest);
            List<SchoolPo> schoolPos = JSON.parseObject(JSON.toJSONString(resultSchoolPo)).getJSONObject("result").getJSONArray("list").toJavaList(SchoolPo.class);
            //赋值招生简章
            if (row.getCell(23) != null && StringUtils.isNotEmpty(row.getCell(23).getStringCellValue())) {
                SchoolAdmissionsPo schoolAdmissionsPo = new SchoolAdmissionsPo();
                Calendar calendar = Calendar.getInstance();
                schoolAdmissionsPo.setGuideYear(calendar.get(Calendar.YEAR));
                schoolAdmissionsPo.setDescription(row.getCell(23).getStringCellValue());
                schoolAdmissionsPo.setSchoolID(schoolPos.get(0).getSchoolID());
                //封装招生简章请求参数
                AddSchoolAdmissionsRequest admissionsRequest = new AddSchoolAdmissionsRequest();
                admissionsRequest.setModel(schoolAdmissionsPo);
                //添加招生简章
                schoolDubboService.addSchoolAdmissions(admissionsRequest);
            }
            //添加对应小区
            if(row.getCell(24) != null &&StringUtils.isNotEmpty(row.getCell(24).getStringCellValue())){
                String[] estateIds = row.getCell(24).getStringCellValue().split(",");
                AddEstateSchoolRequest addEstateSchoolRequest = new AddEstateSchoolRequest();
                addEstateSchoolRequest.setSchoolID(schoolPos.get(0).getSchoolID());
                int[] estates = Arrays.asList(estateIds).stream().mapToInt(Integer::parseInt).toArray();
                addEstateSchoolRequest.setEstateIds(estates);
                schoolDubboService.addEstateSchool(addEstateSchoolRequest);
            }
        }else {
            //########修改########
            //获取主键schoolID
            SearchSchoolRequest searchSchoolRequest = new SearchSchoolRequest();
            searchSchoolRequest.setSchoolNameMatch(schoolPo.getSchoolName());
            searchSchoolRequest.setPageIndex(1);
            searchSchoolRequest.setPageSize(10);
            DataResult<PageInfo<SchoolPo>> resultSchoolPo = schoolDubboService.searchSchool(searchSchoolRequest);
            List<SchoolPo> schoolPos = JSON.parseObject(JSON.toJSONString(resultSchoolPo)).getJSONObject("result").getJSONArray("list").toJavaList(SchoolPo.class);
            schoolPo.setSchoolID(schoolPos.get(0).getSchoolID());
            schoolPo.setUpdateTime(new Date());
            //封装学校请求参数修改
            UpdateSchoolRequest updateSchoolRequest = new UpdateSchoolRequest();
            updateSchoolRequest.setModel(schoolPo);
            DataResult<Boolean> result = schoolDubboService.updateSchool(updateSchoolRequest);
            //招生简章年份+招生简章描述
            SearchSchoolAdmissionsRequest searchSchoolAdmissionsRequest = new SearchSchoolAdmissionsRequest();
            searchSchoolAdmissionsRequest.setSchoolID(schoolPo.getSchoolID());
            DataResult<List<SchoolAdmissionsPo>> listDataResult = this.searchSchoolAdmissions(searchSchoolAdmissionsRequest);
            List<SchoolAdmissionsPo> result2 = JSON.parseObject(JSON.toJSONString(listDataResult)).getJSONArray("result").toJavaList(SchoolAdmissionsPo.class);
            if(result2 != null && result2.size() > 0){
                if(row.getCell(23) != null && !StringUtils.isEmpty(row.getCell(23).toString())){
                    UpdateSchoolAdmissionsRequest updateSchoolAdmissionsRequest = new UpdateSchoolAdmissionsRequest();
                    SchoolAdmissionsPo schoolAdmissionsPo = new SchoolAdmissionsPo();
                    schoolAdmissionsPo.setAdmissionsID(result2.get(0).getAdmissionsID());
                    schoolAdmissionsPo.setSchoolID(schoolPo.getSchoolID());
                    schoolAdmissionsPo.setGuideYear(result2.get(0).getGuideYear());
                    schoolAdmissionsPo.setDescription(row.getCell(23).getStringCellValue() );
                    updateSchoolAdmissionsRequest.setModel(schoolAdmissionsPo);
                    this.updateSchoolAdmissions(updateSchoolAdmissionsRequest);
                }
            }else{
                if(row.getCell(23) != null && !StringUtils.isEmpty(row.getCell(23).toString())) {
                    //封装招生简章请求参数
                    AddSchoolAdmissionsRequest admissionsRequest = new AddSchoolAdmissionsRequest();
                    SchoolAdmissionsPo schoolAdmissionsPo = new SchoolAdmissionsPo();
                    schoolAdmissionsPo.setSchoolID(schoolPo.getSchoolID());
                    Calendar instance = Calendar.getInstance();
                    schoolAdmissionsPo.setGuideYear(instance.get(Calendar.YEAR));
                    schoolAdmissionsPo.setDescription(row.getCell(23).getStringCellValue() );
                    admissionsRequest.setModel(schoolAdmissionsPo);
                    //添加招生简章
                    schoolDubboService.addSchoolAdmissions(admissionsRequest);
                }
            }
            //对应小区
            if(row.getCell(24) != null && !StringUtils.isEmpty(row.getCell(24).toString())){
                String[] estateIds = row.getCell(24).getStringCellValue().split(",");
                AddEstateSchoolRequest addEstateSchoolRequest = new AddEstateSchoolRequest();
                addEstateSchoolRequest.setSchoolID(schoolPos.get(0).getSchoolID());
                int[] estates = Arrays.asList(estateIds).stream().mapToInt(Integer::parseInt).toArray();
                addEstateSchoolRequest.setEstateIds(estates);
                schoolDubboService.restAddEstateSchool(addEstateSchoolRequest);
            }
        }
    }

    public void initData(){
        if(this.districtList == null){
            GetAllDistrictRequest request = new GetAllDistrictRequest();
            request.setDistrictNameMatch("");
            DataResult<List<DistrictPo>> result = districtDubboService.getAllDistrict(request);
            JSONObject jsonObject = JSON.parseObject(JSON.toJSONString(result));
            this.districtList = jsonObject.getJSONArray("result").toJavaList(DistrictPo.class);
        }
        if(this.schoolTypeList == null){
            SearchEnumItemRequest request = new SearchEnumItemRequest();
            request.setEnumId(6);
            DataResult<List<EnumItemPo>> result = enumItemDubboService.searchEnumItem(request);
            JSONObject jsonObject = JSON.parseObject(JSON.toJSONString(result));
            this.schoolTypeList = jsonObject.getJSONArray("result").toJavaList(EnumItemPo.class);
        }
        if(this.schoolGradeList == null){
            SearchEnumItemRequest request = new SearchEnumItemRequest();
            request.setEnumId(7);
            DataResult<List<EnumItemPo>> result = enumItemDubboService.searchEnumItem(request);
            JSONObject jsonObject = JSON.parseObject(JSON.toJSONString(result));
            this.schoolGradeList = jsonObject.getJSONArray("result").toJavaList(EnumItemPo.class);
        }
        if(this.schooPropertysList == null){
            SearchEnumItemRequest request = new SearchEnumItemRequest();
            request.setEnumId(8);
            DataResult<List<EnumItemPo>> result = enumItemDubboService.searchEnumItem(request);
            JSONObject jsonObject = JSON.parseObject(JSON.toJSONString(result));
            this.schooPropertysList = jsonObject.getJSONArray("result").toJavaList(EnumItemPo.class);
        }
        if (this.gscopeList == null) {
            SearchGscopeRequest request = new SearchGscopeRequest();
            request.setPageIndex(0);
            request.setPageSize(999);
            DataResult<PageInfo<GscopePo>> result = gscopeDubboService.searchGscope(request);
            JSONObject jsonObject = JSON.parseObject(JSON.toJSONString(result));
            this.gscopeList = jsonObject.getJSONObject("result").getJSONArray("list").toJavaList(GscopePo.class);
        }
    }

}