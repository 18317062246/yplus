<%@ page language="java" contentType="text/html; charset=UTF-8" pageEncoding="UTF-8" %>
<%@ taglib prefix="c" uri="http://java.sun.com/jsp/jstl/core" %>
<!DOCTYPE html>
<html lang="en">
<head>
    <title>学校管理</title>
    <jsp:include page="../include/headNew.jsp"/>
    <style>
        .el-select .el-input {
            width: 130px;
        }
        /** 该样式被app.css覆盖导致排版出现问题，所以在此重写 */
        .el-input-group__prepend{
            padding: 0 20px;
        }
        #adclass .el-form-item{
            margin-top: 10px;
            margin-bottom:0;!important;
        }
        .el-upload-list .el-upload-list--text{
            display: none; !important;
        }
    </style>
</head>
<body>
<div id="app">
    <el-container>
        <c:if test="${ inCentaSpace != '1' }">
            <jsp:include page="../include/header.jsp"/>
        </c:if>
        <el-container class="el-container">
            <c:if test="${ inCentaSpace != '1' }">
                <jsp:include page="../include/aside.jsp"/>
            </c:if>
            <el-container>
                <el-main class="app-main">
                    <div>
                        <div class="app-main-top"><span class="header-search-left">学校管理</span></div>
                        <!-- 各种表单选择框 -->
                        <div class="app-main-head">
                            <div style="display: inline-block;width: 500px;">
                                <el-input placeholder="请输入内容" v-model="keyword" class="input-with-select">
                                    <el-select v-model="select" slot="prepend" placeholder="学校名称">
                                        <el-option label="学校名称" value="1"></el-option>
                                        <el-option label="行政区" value="2"></el-option>
                                    </el-select>
                                </el-input>
                            </div>
                            <el-checkbox-group v-model="schoolType" style="display: inline-block;">
                                <el-checkbox  v-for="item in schoolTypes"
                                              :key="item.itemID"
                                              :label="item.itemID"
                                              :value="item.itemID">{{item.itemName}}</el-checkbox>
                            </el-checkbox-group>
                            <el-button type="danger" size="mini" @click="searchBtn">搜索</el-button>
                            <el-button type="primary" size="mini" @click="resetSchoolForm">重置</el-button>
                        </div>
                        <div class="app-main-btns app-main-head" style="margin-top: 10px;">
                            <el-button v-show="verifyPermissions['hdc.school.manager.edit']" type="danger" size="mini" @click="addSchool" plain>新增学校</el-button>
                            <el-button v-show="verifyPermissions['hdc.school.manager.edit']" type="danger" size="mini" @click="editSchool" plain>编辑</el-button>
                            <el-button v-show="verifyPermissions['hdc.school.manager.edit']" type="danger" size="mini" @click="del" plain>删除</el-button>
                            <el-button v-show="verifyPermissions['hdc.school.manager.edit']" type="danger" size="mini" @click="downLoadTemplate" plain>下载模板</el-button>
                            <el-upload
                                    v-show="verifyPermissions['hdc.school.manager.edit']"
                                    class="upload-demo"
                                    action
                                    :multiple="false"
                                    :before-upload="beforeUpload"
                                    :on-change="handleChange"
                                    :file-list="fileList"
                                    :http-request="httpImageRequest1"
                                    style="display: inline-block;">
                                <el-button type="danger" size="mini" plain>导入</el-button>
                            </el-upload>
                            <el-button v-show="verifyPermissions['hdc.school.manager.edit']" type="danger" size="mini" @click="output" plain>导出</el-button>
                        </div>
                        <!-- 下方表格 -->
                        <div class="app-main-middle">
                            <el-table :data="logTableData" style="width: 100%" size="mini"
                                      v-loading="schoolLoading"
                                      highlight-current-row
                                      ref="registTable">
                                <el-table-column type="selection" width="55" align="center"> </el-table-column>
                                <el-table-column prop="schoolID" label="schoolID" v-if="false"></el-table-column>
                                <el-table-column prop="schoolName" label="学校" width="180">
                                    <template slot-scope="scope">
                                        <el-button type="text" size="mini" @click="getSchoolDetail(scope.row.schoolID)">
                                            {{scope.row.schoolName}}
                                        </el-button>
                                    </template>
                                </el-table-column>
                                <el-table-column prop="districtName" label="行政区"></el-table-column>
                                <el-table-column prop="gscopeName" label="板块"></el-table-column>
                                <el-table-column prop="schoolGradeName" label="学校等级"></el-table-column>
                                <el-table-column prop="schoolTypeName" label="学校类型"></el-table-column>
                                <el-table-column prop="sequence" label="排序分"></el-table-column>
                                <el-table-column prop="enrollmentScore" label="入学积分"></el-table-column>
                                <el-table-column prop="schoolPropertyName" label="公/私"></el-table-column>
                                <el-table-column prop="createTime" label="招生简章">
                                    <template slot-scope="scope">
                                        <el-button type="text" size="mini" @click="newPage(scope.row)">查看</el-button>
                                    </template>
                                </el-table-column>
                                <el-table-column prop="longitudes" label="经度"></el-table-column>
                                <el-table-column prop="latitudes" label="纬度"></el-table-column>
                                <el-table-column prop="createTime" label="日期"></el-table-column>
                            </el-table>
                        </div>
                        <el-dialog :close-on-click-modal="false" :visible.sync="schoolDetailVisible" width="70%">
                            <div style="margin-bottom: 10px">
                                <span style="font-size: 15px;">学校详情</span>
                                <el-divider></el-divider>
                            </div>
                            <el-form :model="schoolDetailForm" label-width="80px">
                                <el-row>
                                    <el-col :span="12">
                                        <el-form-item label="学校名称">
                                            <el-input v-model="schoolDetailForm.schoolName" :disabled="true"></el-input>
                                        </el-form-item>
                                    </el-col>
                                    <el-col :span="12">
                                        <el-form-item label="学校别名">
                                            <el-input v-model="schoolDetailForm.schoolShortName" :disabled="true"></el-input>
                                        </el-form-item>
                                    </el-col>
                                </el-row>
                                <el-row>
                                    <el-col :span="12">
                                        <el-form-item label="行政区">
                                            <el-input v-model="schoolDetailForm.districtName" :disabled="true"></el-input>
                                        </el-form-item>
                                    </el-col>
                                    <el-col :span="12">
                                        <el-form-item label="板块">
                                            <el-input v-model="schoolDetailForm.gscopeName" :disabled="true"></el-input>
                                        </el-form-item>
                                    </el-col>
                                </el-row>
                                <el-row>
                                    <el-col :span="24">
                                        <el-form-item label="学校地址">
                                            <el-input v-model="schoolDetailForm.schoolAddress" :disabled="true"></el-input>
                                        </el-form-item>
                                    </el-col>
                                </el-row>
                                <el-row>
                                    <el-col :span="6">
                                        <el-form-item label="学校等级">
                                            <el-input v-model="schoolDetailForm.schoolGradeName" :disabled="true"></el-input>
                                        </el-form-item>
                                    </el-col>
                                    <el-col :span="6">
                                        <el-form-item label="公/私">
                                            <el-input v-model="schoolDetailForm.schoolPropertyName" :disabled="true"></el-input>
                                        </el-form-item>
                                    </el-col>
                                    <el-col :span="6">
                                        <el-form-item label="经度">
                                            <el-input type="number" v-model="schoolDetailForm.longitudes" :disabled="true"></el-input>
                                        </el-form-item>
                                    </el-col>
                                    <el-col :span="6">
                                        <el-form-item label="纬度">
                                            <el-input type="number" v-model="schoolDetailForm.latitudes" :disabled="true"></el-input>
                                        </el-form-item>
                                    </el-col>
                                </el-row>
                                <el-row>
                                    <el-col :span="6">
                                        <el-form-item label="学校类型">
                                            <el-input v-model="schoolDetailForm.schoolTypeName" :disabled="true"></el-input>
                                        </el-form-item>
                                    </el-col>
                                    <el-col :span="6">
                                        <el-form-item label="入学积分">
                                            <el-input v-model="schoolDetailForm.enrollmentScore" :disabled="true"></el-input>
                                        </el-form-item>
                                    </el-col>
                                    <el-col :span="6">
                                        <el-form-item label="排序分">
                                            <el-input v-model="schoolDetailForm.sequence" :disabled="true"></el-input>
                                        </el-form-item>
                                    </el-col>
                                    <el-col :span="6">
                                        <el-form-item label="推荐标签">
                                            <el-input v-model="schoolDetailForm.recommendLabel" :disabled="true"></el-input>
                                        </el-form-item>
                                    </el-col>
                                </el-row>
                                <el-row>
                                    <el-col :span="24">
                                        <el-form-item label="特色标签">
                                            <el-checkbox-group v-model="schoolDetailForm.featureLabel">
                                                <el-checkbox disabled v-for="feature in featureLabeled" :label="feature" :key="feature">{{feature}}</el-checkbox>
                                            </el-checkbox-group>
                                        </el-form-item>
                                    </el-col>
                                </el-row>
                                <div style="margin-bottom: 10px">
                                    <el-divider></el-divider>
                                    <span style="font-size: 15px;">学校信息</span>
                                </div>
                                <el-row>
                                    <el-col :span="24">
                                        <el-form-item label="学校简介">
                                            <el-input type="textarea" :rows="2"
                                                    v-model="schoolDetailForm.schoolInfo" :disabled="true">
                                            </el-input>
                                        </el-form-item>
                                    </el-col>
                                </el-row>
                                <el-row>
                                    <el-col :span="24">
                                        <el-form-item label="校长介绍">
                                            <el-input type="textarea" :rows="2"
                                                      v-model="schoolDetailForm.headMasterInfo" :disabled="true">
                                            </el-input>
                                        </el-form-item>
                                    </el-col>
                                </el-row>
                                <el-row>
                                    <el-col :span="24">
                                        <el-form-item label="师资力量">
                                            <el-input type="textarea" :rows="2"
                                                      v-model="schoolDetailForm.teachersInfo" :disabled="true">
                                            </el-input>
                                        </el-form-item>
                                    </el-col>
                                </el-row>
                                <el-row>
                                    <el-col :span="24">
                                        <el-form-item label="硬件设施">
                                            <el-input type="textarea" :rows="2"
                                                      v-model="schoolDetailForm.facilitiesInfo" :disabled="true">
                                            </el-input>
                                        </el-form-item>
                                    </el-col>
                                </el-row>
                                <el-row>
                                    <el-col :span="24">
                                        <el-form-item label="所获奖项">
                                            <el-input type="textarea" :rows="2"
                                                      v-model="schoolDetailForm.awardsInfo" :disabled="true">
                                            </el-input>
                                        </el-form-item>
                                    </el-col>
                                </el-row>
                                <el-row>
                                    <el-col :span="24">
                                        <el-form-item label="学校特色">
                                            <el-input type="textarea" :rows="2"
                                                      v-model="schoolDetailForm.schoolFeature" :disabled="true">
                                            </el-input>
                                        </el-form-item>
                                    </el-col>
                                </el-row>
                                <el-row>
                                    <el-col :span="24">
                                        <el-form-item label="交通情况">
                                            <el-input type="textarea" :rows="2"
                                                      v-model="schoolDetailForm.trafficInfo" :disabled="true">
                                            </el-input>
                                        </el-form-item>
                                    </el-col>
                                </el-row>
                                <el-row>
                                    <el-col :span="24">
                                        <el-form-item label="招生电话">
                                            <el-input type="textarea" :rows="2"
                                                      v-model="schoolDetailForm.enrollmentTel" :disabled="true">
                                            </el-input>
                                        </el-form-item>
                                    </el-col>
                                </el-row>
                                <el-row>
                                    <el-col :span="24">
                                        <el-form-item label="对应小区">
                                            <el-tag style="margin-right: 10px"
                                                    :key="tag"
                                                    v-for="tag in schoolDetailForm.estateNames">
                                                {{tag}}
                                            </el-tag>

                                        </el-form-item>
                                    </el-col>
                                </el-row>
                                <el-row>
                                    <el-form-item label="学校图片">
                                        <el-col :span="24"
                                                class="indexList_box_school"
                                                v-for="(item,index) in schoolDetailForm.schoolImages"
                                                :key="item.imageID"
                                                :class="{ lastLine: (index + 1) % 4 == 0 }">
                                                <div style="position: relative">
                                                    <img class="up_shadow" v-if="item.isDefault" src="/static/img/cover.png"/>
                                                    <el-image style="width: 100%; height: 180px"
                                                              :src="item.imagePath"
                                                              :preview-src-list="srcList">
                                                    </el-image>
                                                </div>
                                        </el-col>
                                    </el-form-item>
                                </el-row>
                            </el-form>
                        </el-dialog>
                    </div>
                </el-main>
                <el-footer style="text-align: center;margin-top: 10px">
                    <!-- 分页 -->
                    <el-pagination
                            background
                            @size-change="handleSizeChange"
                            @current-change="handleCurrentChange"
                            :current-page="currentPage"
                            :page-sizes="[20, 30, 40, 50]"
                            :page-size="pageSize"
                            layout="total, sizes, prev, pager, next, slot"
                            :total="logTotal">
                        <span class="el-pagination__jump">前往
                            <div class="el-input el-pagination__editor is-in-pagination">
                                <input type="number" v-model.number="toCurrentPage" min="1"  @change="toCurrentPageChange" class="el-input__inner">
                            </div>页
                        </span>
                        <el-button  size="mini" type="primary" plain  @click="handleCurrentChange(toCurrentPage)">确定</el-button>
                    </el-pagination>
                </el-footer>
            </el-container>
        </el-container>
    </el-container>
    <%--//删除弹出框--%>
    <el-dialog :close-on-click-modal="false"
            title="提示"
            :visible.sync="deletes"
            width="30%"
            :before-close="handleClose">
        <span>确定要删除选中的数据吗？</span>
        <span slot="footer" class="dialog-footer">
    <el-button @click="deletes = false">取 消</el-button>
    <el-button type="primary" @click="onDeletet">确 定</el-button>
  </span>
    </el-dialog>
    <%--//招生简章列表弹出框--%>
    <el-dialog :close-on-click-modal="false" :title="zsjzDialogTitle" :visible.sync="zsjzDialog" width="40%">
        <el-button type="danger" @click="add_zsjz_btn" size="mini">新增</el-button>
        <el-table :data="zsjzData">
            <el-table-column property="admissionsID" label="admissionsID" width="150" v-if="false"></el-table-column>
            <el-table-column property="guideYear" label="招生简章年份" width="150"></el-table-column>
            <el-table-column prop="createTime" label="操作"  width="200">
                <template slot-scope="scope">
                    <el-button type="text" @click="subView(scope.row.admissionsID)">预览</el-button>
                    <el-button type="text" @click="subEdit(scope.row.admissionsID)">编辑</el-button>
                    <el-button type="text" @click="subDel(scope.row.admissionsID)">删除</el-button>
                </template>
            </el-table-column>
        </el-table>
    </el-dialog>
</div>
</body>

<script>
    var vue = new Vue({
        el: '#app',
        data() {
            return {
                srcList: [],
                featureLabeled: ['九年一贯','十二年一贯','完全初中','大学区'],
                schoolDetailVisible: false,
                currentPage: 1,  // 当前页码
                pageSize: 20,  // 每页显示的行数
                toCurrentPage: 1,  // 去往哪一页
                logTableData: [],
                logTotal: 0,
                pickedIndex: 4,
                menus: [],
                select:'1',
                keyword:'',
                districtNameMatch:'',
                schoolNameMatch:'',
                schoolType:[],
                schoolTypes:[],
                deletes:false,
                zsjzDialog:false,
                zsjzDialogTitle:"",
                zsjzData:[],
                schoolID:'',
                admissionID:'',
                fileList:[],
                verifyPermissions: ${verifyPermissions},
                schoolLoading: true,
                schoolDetailForm: {
                    estateNames: [],
                    schoolID:'',
                    schoolName:'',
                    schoolShortName:'',
                    schoolProperty:'',
                    schoolGrade:'',
                    schoolAddress:'',
                    longitudes:'',
                    latitudes:'',
                    schoolType:'',
                    enrollmentYear:'',
                    enrollmentScore:'',
                    sequence:'',
                    recommendLabel:'',
                    featureLabel: '',
                    schoolInfo:'',
                    headMasterInfo:'',
                    teachersInfo:'',
                    awardsInfo:'',
                    schoolFeature:'',
                    trafficInfo:'',
                    facilitiesInfo:'',
                    enrollmentTel:'',
                    schoolImages: []
                }
            }
        },
        mounted() {
            this.searchSchoolApi()
            hideText();
            getNavigationForAPlus().then(res=>{
                this.menus =res
            });
            this.initSelectSchoolTypes();
        },

        methods: {

             getSchoolDetail(schoolID) {
                let datas = {
                    schoolId: schoolID
                }
                this.schoolDetailVisible = true;
                const url = '/school/getSchoolById';
                axios.post(url, datas).then(
                    response => {
                        let data = response.data;
                        if (data.resultNo == 0) {
                            const result = response.data.result;
                            this.schoolDetailForm = result;
                            if (result.featureLabel != null) {
                                this.schoolDetailForm.featureLabel = result.featureLabel.split(",");
                            }
                            let schoolImageList = result.schoolImgs;
                            this.schoolDetailForm.schoolImages = schoolImageList;
                            if(schoolImageList.length > 0) {
                                this.srcList = [];
                                schoolImageList.forEach((item,index) =>{
                                    this.srcList.push(item.imagePath);
                                })
                            }
                        }else{
                            this.$message.error(data.message);
                        }
                    }
                ).catch(
                    response => {
                        this.$message.error('接口请求失败');
                    }
                )
            },

            output(){
                let url = "/school/outSchoolExcel?pageIndex="+ this.currentPage
                    +"&pageSize=" + this.pageSize + "&schoolType=" + this.schoolType;
                if(this.select == '1' ){
                    url += "&schoolNameMatch=" + this.keyword;
                }
                if(this.select == '2' ){
                    url += "&districtNameMatch=" + this.keyword;
                }
                window.location.href=url;
            },
            downLoadTemplate(){
                window.location.href="/school/downLoadTemplate"
            },
            beforeUpload(file) {
                const fileSuffix = file.name.substring(file.name.lastIndexOf(".") + 1);
                const whiteList = ["xls","xlsx","xlsm"];
                if (whiteList.indexOf(fileSuffix) === -1) {
                    this.$message({
                        message: '只能上传xls或xlsx文件',
                        type: 'warning'
                    });
                    return false;
                }
            },
            handleChange(file, fileList) {
                this.fileList = fileList.slice(-3);
            },
            // 重置
            resetSchoolForm() {
                this.schoolType = [];
                this.keyword = '',
                this.schoolNameMatch = '';
                this.districtNameMatch = '';
                this.searchSchoolApi();
            },
            searchBtn(){
                let datas = {
                    pageIndex: 1,
                    pageSize: 20,
                    schoolType: this.schoolType,
                }
                if(this.select == '1' ){
                    datas.schoolNameMatch = this.keyword;
                }
                if(this.select == '2' ){
                    datas.districtNameMatch = this.keyword;
                }

                // 发ajax请求，用以获取数据
                const url = '/school/searchSchool';
                axios.post(url, datas).then(
                    response => {
                        let data = response.data;
                        if (data.resultNo == 0) {
                            const result = response.data.result;
                            this.logTableData = result.list;
                            this.logTotal = result.total;
                        }else{
                            this.$message.error(data.message);
                        }
                    }
                ).catch(
                    response => {
                        this.$message.error('接口请求失败');
                    },
                );
            },
            //请求列表数据接口
            searchSchoolApi() {
                this.schoolLoading = true;
                let datas = {
                    pageIndex: this.currentPage,
                    pageSize: this.pageSize,
                    schoolType:this.schoolType,
                }
                if(this.select == '1' ){
                    datas.schoolNameMatch = this.keyword;
                }
                if(this.select == '2' ){
                    datas.districtNameMatch = this.keyword;
                }
                // 发ajax请求，用以获取数据
                const url = '/school/searchSchool';
                axios.post(url, datas).then(
                    response => {
                        let data = response.data;
                        if (data.resultNo == 0) {
                            const result = response.data.result;
                            this.logTableData = result.list;
                            this.logTotal = result.total;
                        }else{
                            this.$message.error(data.message);
                        }
                        this.schoolLoading = false;
                    }
                ).catch(
                    response => {
                        this.schoolLoading = false;
                        this.$message.error('接口请求失败');
                    },
                );
            },
            // size-change	pageSize 改变时会触发	每页条数size
            handleSizeChange: function (size) {
                this.pageSize = size
                console.log(this.pageSize) // 每页下拉显示数据
                this.searchSchoolApi();
            },
            // current-change	currentPage 改变时会触发	当前页currentPage
            handleCurrentChange: function (currentPage) {
                this.toCurrentPage = currentPage;
                this.currentPage = currentPage;
                console.log(this.currentPage) // 点击第几页
                this.searchSchoolApi();
            },

            hoverEven(data) {
                this.pickedIndex = data;
            },
            editSchool(){
                if(0 == this.$refs.registTable.selection.length){
                    this.$message({
                        message: '请选择一条数据！',
                        type: 'warning'
                    });
                }else if(1 < this.$refs.registTable.selection.length){
                    this.$message({
                        message: '请选择一条数据！',
                        type: 'warning'
                    });
                }else{
                    window.open("/school/editSchool?schoolId=" +this.$refs.registTable.selection[0].schoolID) ;
                }
            },
            userLogout() {
                userLogout();
            },
            hoverEven(data) {
                this.pickedIndex = data;
                console.log(data)
            },
            jumpUrl(navigationName, domainName, menuUrl) {
                if(navigationName != '楼盘字典') {
                    // 跳转
                    window.location.href = domainName+menuUrl
                } else {
                    // 跳转
                    window.location.href = menuUrl
                }
            },
            newPage(data) {
                this.zsjzDialogTitle = data.schoolName;
                let datas = {"schoolID":data.schoolID}
                // 发ajax请求，用以获取数据
                const url = '/school/searchSchoolAdmissions';
                axios.post(url, datas).then(
                    response => {
                        let data = response.data;
                        if (data.resultNo == 0) {
                            const result = response.data.result;
                            this.zsjzData = result;
                        }else{
                            this.$message.error(data.message);
                        }
                    }
                ).catch(
                    response => {
                        this.$message.error(data.message);
                    },
                );
                this.zsjzDialog = true;
                this.schoolID = data.schoolID;
            },

            del(){
                if(0 < this.$refs.registTable.selection.length){
                    this.deletes = true;
                }else{
                    this.$message({
                        message: '请选择数据！',
                        type: 'warning'
                    });
                }

            },
            onDeletet(){
                let data = {};
                data.schoolIdList = [];
                for (let i = 0; i < this.$refs.registTable.selection.length; i++) {
                    data.schoolIdList.push(this.$refs.registTable.selection[i].schoolID)
                }
                axios.post('/school/batchDeleteSchool', data).then(
                    response => {
                        let data = response.data;
                        if (data.resultNo == 0) {
                            this.$message({
                                message: '删除成功！',
                                type: 'success'
                            });
                        }else{
                            this.$message.error(data.message);
                        }
                        this.searchSchoolApi();
                    }
                ).catch(
                    response => {
                        this.$message.error(data.message);
                    },
                );
                this.deletes = false;
            },
            handleClose(done) {
                this.$confirm('确认关闭？')
                    .then(_ => {
                        done();
                    })
                    .catch(_ => {});
            },
            subDel(data){
                this.$confirm('确定删除该条数据？')
                    .then(_ => {
                        let datas = {"admissionsID":data};
                        // 发ajax请求，用以获取数据
                        const url = '/school/deleteSchoolAdmissions';
                        axios.post(url, datas).then(
                            response => {
                                let data = response.data;
                                if (data.resultNo == 0) {
                                    this.$message({
                                        message: '删除成功！',
                                        type: 'success'
                                    });
                                }else{
                                    this.$message.error(data.message);
                                }
                                //刷新招生简章列表
                                let datas = {"schoolID":this.schoolID}
                                // 发ajax请求，用以获取数据
                                const url = '/school/searchSchoolAdmissions';
                                axios.post(url, datas).then(
                                    response => {
                                        let data = response.data;
                                        if (data.resultNo == 0) {
                                            const result = response.data.result;
                                            this.zsjzData = result;
                                        }else{
                                            this.$message.error(response.data.message);
                                        }
                                    }
                                ).catch(
                                    response => {
                                        this.$message.error(response.data.message);
                                    },
                                );
                            }
                        ).catch(
                            response => {
                                this.$message.error('删除失败');
                            },
                        );
                    })
                    .catch(_ => {});
            },
            add_zsjz_btn(){
                window.open("/school/schooladmissionsEdit?type=add&schoolID=" + this.schoolID);
            },
            subEdit(data){
                window.open("/school/schooladmissionsEdit?type=edit&admissionsID=" + data + "&schoolID=" + this.schoolID);
            },
            subView(data){
                window.open("/school/schooladmissionsEdit?type=view&admissionsID=" + data  + "&schoolID=" + this.schoolID);
            },
            addSchool(){
                window.open("/school/addSchool");
            },
            httpImageRequest1(param) {
                this.schoolLoading = true;
                this.uploadFile(param)
            },
            uploadFile(data) {
                let params = new FormData()
                params.append('file', data.file)
                axios.post('/school/importSchoolExcel', params, {headers: {'Content-Type': 'multipart/form-data'}}).then(
                    response => {
                        let data = response.data;
                        if (data.resultNo == 0) {
                            this.$message({
                                message: '导入成功',
                                type: 'success'
                            });
                            this.searchSchoolApi();
                        }else{
                            this.$message.error(data.message);
                        }
                        this.schoolLoading = false;
                    }
                ).catch(
                    response => {
                        this.schoolLoading = false;
                        this.$message.error('导入失败');
                    },
                )
            },
            // 页码change事件
            toCurrentPageChange(){
                // 总数量/每页显示数量向上取整 计算出最大页码
                let maxPage = Math.ceil(this.logTotal/this.pageSize);
                // 如果超出最大页码则修改为最大页码
                if(this.toCurrentPage > maxPage){
                    this.toCurrentPage =  maxPage;
                }
            },
            // 查询学校类型
            initSelectSchoolTypes(){
                let datas1 = { "enumId": 6};
                // 发ajax请求，用以获取数据
                const url = '/opeartelog/enumItemList';
                axios.post(url, datas1).then(
                    response => {
                        let resultArry = response.data.result;
                        // 数据过滤 只显示幼儿园、小学、中学
                        this.schoolTypes =  resultArry.filter(item => {
                            return item.itemName === '幼儿园' || item.itemName === '小学' || item.itemName === '初中' || item.itemName === '中小学'
                        })
                    }
                ).catch(
                    response => {
                        this.$message.error('请求失败');
                    },
                );
            },
        },

    })
    function hideText(){
        $(".el-upload-list--text").attr("style","display:none;")
    }
</script>

</html>