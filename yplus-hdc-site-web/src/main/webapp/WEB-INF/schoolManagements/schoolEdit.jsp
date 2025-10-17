<%@ page language="java" contentType="text/html; charset=UTF-8" pageEncoding="UTF-8" %>
<%@ taglib prefix="c" uri="http://java.sun.com/jsp/jstl/core" %>
<!DOCTYPE html>
<html lang="en">
<head>
    <title>学校管理</title>
    <script src="/static/lib/layui-v2.6.8/layui.js"></script>
    <jsp:include page="../include/headNew.jsp"/>
    <style>
        .app-main-btns .el-button:hover{
            color:#606266;
            border-color:#EE6B6B;
            background-color:#EE6B6B;
            !important;
        }
        .el-select .el-input {
            width: 130px;
        }
        #adclass .el-form-item{
            margin-top: 10px;
            margin-bottom:0;!important;
        }
        .els{
            display: inline-block;
            margin-right: 60px;
        }
        .sub{
            width: 20%;
        }
        .imageObj {
            width: 294px;
            height: 294px;
            display: inline-block;
            position: relative;
        }
        .mb{
            background-color: #B6B6B6;
            position: absolute;
            width: 100%;
            height: 100%;
            bottom:0px;
            opacity: 0.8
        }
        .fmt{
            margin-top: 50%;
            margin-left: 36%;
        }
        .unitSearch {
            display: inline-block;
            margin-right: -5px;
        }
        .unitSearch .el-input{
            width:100% !important;
        }
        .unitSearch .el-input__inner{
            width:100% !important;
        }
        .unitSearch .el-input--suffix .el-input__inner{
            width:100% !important;
        }
        .unitSearch .el-input__icon{
            height:100%;
        }
    </style>
</head>
<body>
<div id="app">
    <input style="display: none;" value="${data.featureLabel}" id="getFeatureLabel">
    <el-container>
        <jsp:include page="../include/header.jsp"/>
        <el-container class="el-container">
            <jsp:include page="../include/aside.jsp"/>
            <el-container>
                <el-main class="app-main">
                    <div>
                        <div class="app-main-top"><span class="header-search-left">编辑学校</span></div>
                        <!-- 各种表单选择框 -->
                        <div class="app-main-head">
                            <b><span style="font-size: 14px;">基本信息</span></b>
                            <hr>
                            <div style="width: 100%;">
                                <div class="els">
                                    <p style="font-size: 12px;">学校名称<span style="color: red;">(必填)</span></p>
                                    <el-input v-model="schoolName" placeholder="请输入内容" size="mini"></el-input>
                                </div>
                                <div class="els" style="width: 76%;">
                                    <p style="font-size: 12px;">学校别名</p>
                                    <el-input v-model="schoolShortName" placeholder="请输入内容" size="mini"></el-input>
                                </div>
                            </div>
                            <div style="width: 100%;">
                                <div class="els sub">
                                    <p style="font-size: 12px;">行政区<span style="color: red;">(必填)</span></p>
                                    <el-select v-model="districtID" @change="initSelect2(districtID)" placeholder="请选择" size="mini">
                                        <el-option
                                                v-for="item in districts"
                                                :key="item.districtID"
                                                :label="item.districtName"
                                                :value="item.districtID"
                                                >
                                        </el-option>
                                    </el-select>
                                </div>
                                <div class="els sub">
                                    <p style="font-size: 12px;">板块<span style="color: red;">(必填)</span></p>
                                    <el-select v-model="gscopeID" placeholder="请选择" size="mini">
                                        <el-option
                                                v-for="item in gscopes"
                                                :key="item.gscopeID"
                                                :label="item.gscopeName"
                                                :value="item.gscopeID">
                                        </el-option>
                                    </el-select>
                                </div>
                                <div class="els sub">
                                    <p style="font-size: 12px;">公/私<span style="color: red;">(必填)</span></p>
                                    <el-select v-model="schoolProperty" placeholder="请选择" size="mini">
                                        <el-option
                                                v-for="item in propertys"
                                                :key="item.itemID"
                                                :label="item.itemName"
                                                :value="item.itemID">
                                        </el-option>
                                    </el-select>
                                </div>
                                <div class="els sub">
                                    <p style="font-size: 12px;">学校等级
                                        <%--<span style="color: red;">(必填2)</span>--%>
                                    </p>
                                    <el-select v-model="schoolGrade" placeholder="请选择" size="mini">
                                        <el-option
                                                v-for="item in schoolGrades"
                                                :key="item.itemID"
                                                :label="item.itemName"
                                                :value="item.itemID">
                                        </el-option>
                                    </el-select>
                                </div>
                            </div>
                            <div style="width: 100%;">
                                <div class="els" style="width: 45%;margin-right: 52px;">
                                    <p style="font-size: 12px;">学校地址<span style="color: red;">(必填)</span></p>
                                    <el-input v-model="schoolAddress" placeholder="请输入内容" size="mini"></el-input>
                                </div>
                                <div class="els sub">
                                    <p style="font-size: 12px;">经度<span style="color: red;">(必填)</span></p>
                                    <el-input type="number" placeholder="请输入内容" v-model="longitudes" size="mini">
                                        <template slot="append"><a href="http://api.map.baidu.com/lbsapi/getpoint/index.html" target="_blank">获取经纬度</a></template>
                                    </el-input>
                                </div>
                                <div class="els sub">
                                    <p style="font-size: 12px;">纬度<span style="color: red;">(必填)</span></p>
                                    <el-input type="number" placeholder="请输入内容" v-model="latitudes" size="mini">
                                        <template slot="append"><a href="http://api.map.baidu.com/lbsapi/getpoint/index.html" target="_blank">获取经纬度</a></template>
                                    </el-input>
                                </div>
                            </div>

                            <div style="width: 100%; display: flex">
                                <div class="els sub">
                                    <p style="font-size: 12px;">学校类型<span style="color: red;">(必填)</span></p>
                                    <el-select v-model="schoolType" placeholder="请选择" size="mini">
                                        <el-option
                                                v-for="item in schoolTypes"
                                                :key="item.itemID"
                                                :label="item.itemName"
                                                :value="item.itemID">
                                        </el-option>
                                    </el-select>
                                </div>
                                <div class="els sub">
                                    <p style="font-size: 12px;">入学积分</p>
                                    <div style="display: flex">
                                        <el-select v-model="enrollmentYear" placeholder="请选择" size="mini">
                                            <el-option
                                                    v-for="item in enrollmentYears"
                                                    :key="item"
                                                    :label="item"
                                                    :value="item">
                                            </el-option>
                                        </el-select>
                                        <el-input type="textarea" style="margin-left: 10px"
                                                  autosize
                                                  v-model="enrollmentScore"
                                                  placeholder="请输入内容"
                                                  size="mini">
                                        </el-input>
                                    </div>
                                </div>
                                <div class="els sub">
                                    <p style="font-size: 12px;">排序分</p>
                                    <el-input v-model="sequence" placeholder="请输入内容" size="mini" type="number"></el-input>
                                </div>
                            </div>
                            <div style="width: 100%;">
                                <div class="els" style="width: 94%;">
                                    <p style="font-size: 12px;">推荐标签</p>
                                    <el-input v-model="recommendLabel" placeholder="请输入内容" size="mini"></el-input>
                                </div>
                            </div>
                            <div style="width: 100%;">
                                <div class="els">
                                    <p style="font-size: 12px;">特色标签<span style="color: red;">（九年/十二年只能二选一）</span></p>
                                    <el-checkbox-group v-model="featureLabel">
                                        <el-checkbox v-for="obj in featureLabeled" :label="obj" :key="obj">{{obj}}</el-checkbox>
                                    </el-checkbox-group>

                                </div>
                            </div>
                        </div>
                    </div>
                    <br>
                    <div>
                        <div class="app-main-head">
                            <b><span style="font-size: 14px;">学校信息</span></b>
                            <hr>
                            <div style="width: 100%;">
                                    <p style="font-size: 12px;">学校简介</p>
                                    <el-input
                                            type="textarea"
                                            :rows="2"
                                            placeholder="请输入内容"
                                            v-model="schoolInfo"
                                            maxlength="200">
                                    </el-input>
                            </div>
                            <div style="width: 100%;">
                                <p style="font-size: 12px;">校长介绍</p>
                                <el-input
                                        type="textarea"
                                        :rows="2"
                                        placeholder="请输入内容"
                                        v-model="headMasterInfo"
                                        maxlength="200">
                                </el-input>
                            </div>
                            <div style="width: 100%;">
                                <p style="font-size: 12px;">师资力量</p>
                                <el-input
                                        type="textarea"
                                        :rows="2"
                                        placeholder="请输入内容"
                                        v-model="teachersInfo"
                                        maxlength="200">
                                </el-input>
                            </div>
                            <div style="width: 100%;">
                                <p style="font-size: 12px;">硬件设施</p>
                                <el-input
                                        type="textarea"
                                        :rows="2"
                                        placeholder="请输入内容"
                                        v-model="facilitiesInfo"
                                        maxlength="200">
                                </el-input>
                            </div>
                            <div style="width: 100%;">
                                <p style="font-size: 12px;">所获奖项</p>
                                <el-input
                                        type="textarea"
                                        :rows="2"
                                        placeholder="请输入内容"
                                        v-model="awardsInfo"
                                        maxlength="200">
                                </el-input>
                            </div>
                            <div style="width: 100%;">
                                <p style="font-size: 12px;">学校特色</p>
                                <el-input
                                        type="textarea"
                                        :rows="2"
                                        placeholder="请输入内容"
                                        v-model="schoolFeature"
                                        maxlength="200">
                                </el-input>
                            </div>
                            <div style="width: 100%;">
                                <p style="font-size: 12px;">交通情况</p>
                                <el-input
                                        type="textarea"
                                        :rows="2"
                                        placeholder="请输入内容"
                                        v-model="trafficInfo"
                                        maxlength="200">
                                </el-input>
                            </div>
                            <div style="width: 100%;">
                                <p style="font-size: 12px;">招生电话</p>
                                <el-input
                                        type="textarea"
                                        :rows="2"
                                        placeholder="请输入内容"
                                        v-model="enrollmentTel"
                                        maxlength="200">
                                </el-input>
                            </div>
                            <div style="width: 100%;">
                                <div style="width: 100%;" class="unitSearch">
                                    <p style="font-size: 12px;">对应小区</p>
                                    <el-select
                                            v-model="textarea"
                                            multiple
                                            filterable
                                            placeholder=""
                                            remote
                                            reserve-keyword
                                            :remote-method="remoteEstateMethod"
                                            :disabled="true"
                                            :loading="loading" style="width: 100%;display: block;">
                                        <el-option
                                                v-for="estate in estateOptions"
                                                :key="estate.estateID"
                                                :label="estate.estateName"
                                                :value="estate.estateID">
                                        </el-option>
                                    </el-select>
                                </div>
                            </div>
                            </div>
                        </div>
                        <br>
                    <div>
                        <div class="app-main-head">
                            <b><span style="font-size: 14px;">学校图片</span></b>
                            <el-upload
                                    action
                                    multiple
                                    :show-file-list="false"
                                    :http-request="httpImageRequest1"
                            style="display: inline-block;float: right;">
                                <el-button size="mini">上传图片</el-button>
                            </el-upload>
                            <hr>
                            <div class="imageList" >
                                <c:forEach items="${imgs}" var="img">
                                    <div class="imageObj">
                                        <img style="width: auto;height: 100%;max-width: 100%;max-height: 100%;height: 100%;" src="${img.imagePath}">
                                        <div class="mb" style="display: none;">
                                            <button type="button" class="fmt">设为封面</button>
                                        </div>
                                        <c:if test="${img.isDefault}">
                                            <div style="position: absolute; top: 0px; left: 0px;" class="image_fmt">
                                                <img style="width: 100%;" src="/static/img/cover.png">
                                            </div>
                                        </c:if>
                                        <div style="position: absolute; bottom: 0px; right: 0px;" class="view_image" >
                                            <img style="width: 100%;" src="/static/img/look.png" onclick="previewImg(this)">
                                        </div>
                                        <div style="position: absolute; top: 0px; right: 0px;" class="close_image">
                                            <i class="el-icon-close"></i>
                                        </div>
                                    </div>
                                </c:forEach>
                            </div>
                        </div>
                    </div>

                    <el-button type="danger" size="mini" @click="save">保存</el-button>
                </el-main>
            </el-container>
        </el-container>
    </el-container>
</div>
</body>

<script>
    var vue = new Vue({
        el: '#app',
        data() {
            return {
                cityID:'${cityID}',
                pickedIndex: 4,
                menus: [],
                schoolID:'${data.schoolID}',
                districts:[],
                gscopes:[],
                propertys:[],
                enrollmentYears:[],
                schoolGrades:[],
                schoolTypes:[],
                schoolName:'${data.schoolName}',
                schoolShortName:'${data.schoolShortName}',
                districtID:${data.districtID},
                gscopeID:${data.gscopeID},
                schoolProperty:${data.schoolProperty},
                schoolGrade:${data.schoolGradeStr},
                schoolAddress:'${data.schoolAddress}',
                longitudes:'${data.longitudes}',
                latitudes:'${data.latitudes}',
                schoolType:${data.schoolType},
                enrollmentYear:'${data.enrollmentYear}',
                enrollmentScore:`${data.enrollmentScore}`,
                sequence:'${data.sequence}',
                recommendLabel:'${data.recommendLabel}',
                featureLabel:[],
                featureLabeled:['九年一贯','十二年一贯','完全初中','大学区'],
                schoolInfo:'${data.schoolInfo}',
                headMasterInfo:`${data.headMasterInfo}`,
                teachersInfo:`${data.teachersInfo}`,
                awardsInfo:`${data.awardsInfo}`,
                schoolFeature:`${data.schoolFeature}`,
                trafficInfo:`${data.trafficInfo}`,
                facilitiesInfo: `${data.facilitiesInfo}`,
                enrollmentTel:`${data.enrollmentTel}`,
                options:[{label:"a",value:"a"},{label:"b",value:"b"},{label:"c",value:"c"}],
                schoolImgs:[],
                textarea:[],
                estateOptions:[],
                loading:false,
            }
        },
        mounted() {
            this.initSelect1();
            this.initSelect2('${data.districtID}');
            this.initSelect3();
            this.initSelect4();
            this.initSelect5();
            this.initEnrollmentYears();
            this.featureLabel = dataSplit();
            this.getEstate();
            // this.remoteEstateMethod('#');
            getNavigationForAPlus().then(res=>{
                this.menus =res
            });
        },

        methods: {
            getEstate(){
                var datas = {"schoolId":this.schoolID}
                // 发ajax请求，用以获取数据
                const url = '/school/getEstateBySchoolId';
                axios.post(url, datas).then(
                    response => {
                        const result = response.data.result;
                        for (let i = 0; i < result.length; i++) {
                            this.textarea.push(result[i].estateID)
                        }
                        this.estateOptions =response.data.result;
                    }
                ).catch(
                    response => {
                        this.$message.error('请求失败');
                    },
                );
            },
            //小区楼盘信息下拉使用，只显示20条
            remoteEstateMethod(query) {
                if (query !== '') {
                    let datas = {
                        estateName: query.trim(),
                        pageIndex: 1,
                        pageSize: 20
                    }
                    // 发ajax请求，用以获取数据
                    const url = '/estatemanage/searchEstate';
                    axios.post(url, datas).then(
                        response => {
                            const data = response.data;
                            if (data.resultNo == 0){
                                this.estateOptions = data.result.list;
                            } else {
                                this.$message.error(data.message);
                            }
                        }
                    ).catch(
                        response => {
                            this.$message.error('请求失败');
                        },
                    );
                } else {
                    this.estateOptions = [];
                }
            },
            initEnrollmentYears() {
                const timeOne = new Date()
                const yearReduce = timeOne.getFullYear() - 1
                const year = timeOne.getFullYear()
                const yearAdd = timeOne.getFullYear() + 1
                this.enrollmentYears.push(yearReduce)
                this.enrollmentYears.push(year)
                this.enrollmentYears.push(yearAdd)
            },
            initSelect1(){
                // 发ajax请求，用以获取数据
                const url = '/dictionarymanage/district/getAllDistrict';
                axios.post(url, {districtNameMatch:''}).then(
                    response => {
                        this.districts = response.data.result;
                    }
                ).catch(
                    response => {
                        this.$message.error('请求失败');
                    },
                );
            },
            initSelect2(item){
                if(item != '' && item != null){
                    // 发ajax请求，用以获取数据
                    const url = '/dictionarymanage/block/getGScopeByDistrictId';
                    axios.post(url, {districtID:item}).then(
                        response => {
                            this.gscopes = response.data.result;
                        }
                    ).catch(
                        response => {
                            this.$message.error('请求失败');
                        },
                    );
                }
            },
            initSelect3(){
                let datas1 = { "enumId": 8};
                // 发ajax请求，用以获取数据
                const url = '/opeartelog/enumItemList';
                axios.post(url, datas1).then(
                    response => {
                        this.propertys = response.data.result;
                    }
                ).catch(
                    response => {
                        this.$message.error('请求失败');
                    },
                );
            },
            initSelect4(){
                let datas1 = { "enumId": 7};
                // 发ajax请求，用以获取数据
                const url = '/opeartelog/enumItemList';
                axios.post(url, datas1).then(
                    response => {
                        this.schoolGrades = response.data.result;
                    }
                ).catch(
                    response => {
                        this.$message.error('请求失败');
                    },
                );
            },
            initSelect5(){
                let datas1 = { "enumId": 6};
                // 发ajax请求，用以获取数据
                const url = '/opeartelog/enumItemList';
                axios.post(url, datas1).then(
                    response => {
                        this.schoolTypes = response.data.result;
                    }
                ).catch(
                    response => {
                        this.$message.error('请求失败');
                    },
                );
            },
            httpImageRequest1(param) {
                this.uploadImage1(param)
            },
            uploadImage1(data) {
                let params = new FormData()
                params.append('file', data.file)
                axios.post('/common/uploadImg', params, {headers: {'Content-Type': 'multipart/form-data'}}).then(
                    response => {
                        let data = response.data;
                        if (data.resultNo == 0) {
                            append_image(data.result.fileUrl);
                            this.$forceUpdate()
                        } else {
                            this.$message.error(data.message);
                        }
                    }
                ).catch(
                    response => {
                        this.$message.error('接口请求失败');
                    },
                )
            },
            userLogout() {
                userLogout();
            },
            hoverEven(data) {
                this.pickedIndex = data;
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
            save(){
                if(this.schoolName == '' || this.schoolName == null){
                    this.$message.error('学校名称不得为空');
                    return
                }
                if(this.districtID == '' || this.districtID == null){
                    this.$message.error('行政区不得为空');
                    return
                }
                if(this.gscopeID == '' || this.gscopeID == null){
                    this.$message.error('板块不得为空');
                    return
                }
                if(this.schoolProperty == '' || this.schoolProperty == null){
                    this.$message.error('学校公/私不得为空');
                    return
                }
/*                if(this.schoolGrade == '' || this.schoolGrade == null){
                    this.$message.error('学校等级不得为空');
                    return
                }*/
                if(this.schoolAddress == '' || this.schoolAddress == null){
                    this.$message.error('学校地址不得为空');
                    return
                }
                if(this.longitudes == '' || this.longitudes == null){
                    this.$message.error('经度不得为空');
                    return
                }
                if(this.latitudes == '' || this.latitudes == null){
                    this.$message.error('纬度不得为空');
                    return
                }
                if(this.schoolType == '' || this.schoolType == null){
                    this.$message.error('学校类型不得为空');
                    return
                }
                if(this.schoolAddress == '' || this.schoolAddress == null){
                    this.$message.error('学校地址不得为空');
                    return
                }
                if(this.schoolAddress == '' || this.schoolAddress == null){
                    this.$message.error('学校地址不得为空');
                    return
                }
                if(this.featureLabel.indexOf('九年一贯') != -1 && this.featureLabel.indexOf('十二年一贯') != -1){
                    this.$message.error('九年/十二年只能二选一');
                    return
                }

                let isLatitudes = new RegExp(/^[+]?((0|[1-8]?[0-9]?)(([.][0-9]{1,6})?)|90(([.][0]{1,6})?))$/,'g');
                if (!isLatitudes.test(this.latitudes)) {
                    this.$message.error('请输入正确的纬度');
                    return
                }

                let isLongitudes = new RegExp(/^[+]?(((\d|[1-9]\d|1[0-7]\d|0{1,3})\.\d{0,6})|(\d|[1-9]\d|1[0-7]\d|0{1,3})|180\.0{0,6}|180)$/,'g');
                if (!isLongitudes.test(this.longitudes)) {
                    this.$message.error('请输入正确的经度');
                    return
                }

                let data = {};
                let model = {};
                let imgs = getImages();
                model.cityID = this.cityID;
                model.schoolID = this.schoolID;
                model.districtID = this.districtID;
                model.awardsInfo = this.awardsInfo;
                model.enrollmentYear = this.enrollmentYear;
                model.enrollmentScore = this.enrollmentScore;
                model.enrollmentTel = this.enrollmentTel;
                model.featureLabel = '';
                for (let i = 0; i < this.featureLabel.length; i++) {
                    model.featureLabel += this.featureLabel[i].toString() + ',';
                }
                if(this.featureLabel.length > 0){
                    model.featureLabel = model.featureLabel.substring(0,model.featureLabel.length - 1)
                }
                model.gscopeID = this.gscopeID;
                model.headMasterInfo = this.headMasterInfo;
                model.latitudes = this.latitudes;
                model.longitudes = this.longitudes;
                model.recommendLabel = this.recommendLabel;
                model.schoolAddress = this.schoolAddress;
                model.schoolFeature = this.schoolFeature;
                model.schoolGrade = this.schoolGrade;
                model.schoolImgs = imgs;
                model.schoolInfo = this.schoolInfo;
                model.schoolName = this.schoolName;
                model.schoolShortName = this.schoolShortName;
                model.schoolProperty = this.schoolProperty;
                model.sequence = this.sequence;
                model.schoolType = this.schoolType;
                model.teachersInfo = this.teachersInfo;
                model.trafficInfo = this.trafficInfo;
                model.facilitiesInfo = this.facilitiesInfo;
                model.updateTime = getDate();
                data.model = model;
                console.log(data)
                // 发ajax请求，用以获取数据
                const url = '/school/updateSchool';
                axios.post(url, data).then(
                    response => {
                        this.$message({
                            message: '修改成功！',
                            type: 'success'
                        });
                        window.location.href="/school/index"
                    }
                ).catch(
                    response => {
                        this.$message.error('修改失败');
                    },
                );

            },
        },
    })
    //离开元素
    $(".imageObj").mouseleave(function(){
        console.log($(this).find("div")[0])
        let obj = $(this).find("div")[0];
        $(obj).attr("style","display:none;")


    })
    $(".imageObj").mouseenter(function(){
        console.log($(this).find("div")[0])
        let obj = $(this).find("div")[0];
        $(obj).attr("style","display:block;")
    })

    $(".close_image").click(function(){
        $(this).parent().remove();
    })
    function previewImg(obj) {
        console.log(obj)
        var imgDom = $(obj).parent().parent().find("img")[0]
        var img = new Image();
        img.src = imgDom.src;
        var height = img.height + 50; // 原图片大小
        var width = img.width; //原图片大小
        var imgHtml = "<img src='" + imgDom.src + "' width='98%' height='98%'/>";
        //弹出层
        layer.open({
            type: 1,
            shade: 0.8,
            offset: 'auto',
            area: [(width + 20) + 'px',(height + 20 )+'px'], //原图显示
            shadeClose:true,
            scrollbar: false,
            title: "图片预览", //不显示标题
            content: imgHtml, //捕获的元素，注意：最好该指定的元素要存放在body最外层，否则可能被其它的相对元素所影响
            cancel: function () {
                //layer.msg('捕获就是从页面已经存在的元素上，包裹layer的结构', { time: 5000, icon: 6 });
            }
        });
    };
    function append_image(data){
        let html = '';
        if($(".imageObj").length > 0){
            html = '                                <div class="imageObj">\n' +
                '                                    <img style="width: auto;height: 100%;max-width: 100%;max-height: 100%;height: 100%;" src="'+data+'">\n' +
                '                                    <div class="mb" style="display: none;">\n' +
                '                                         <button type="button" class="fmt" style="margin-top: 50%;margin-left: 36%;">设为封面</button>\n' +
                '                                    </div>\n' +
                '                                    <div style="position: absolute; bottom: 0px; right: 0px;" class="view_image" >\n' +
                '                                        <img style="width: 100%;" src="/static/img/look.png" onclick="previewImg(this)">\n' +
                '                                    </div>\n' +
                '                                    <div style="position: absolute; top: 0px; right: 0px;" class="close_image">\n' +
                '                                        <i class="el-icon-close"></i>\n' +
                '                                    </div>\n' +
                '                                </div>';
        }else{
            html = '                                <div class="imageObj">\n' +
                '                                    <img style="width: auto;height: 100%;max-width: 100%;max-height: 100%;height: 100%;" src="'+data+'">\n' +
                '                                    <div class="mb" style="display: none;">\n' +
                '                                         <button type="button" class="fmt" style="margin-top: 50%;margin-left: 36%;">设为封面</button>\n' +
                '                                    </div>\n' +
                '                                    <div style="position: absolute; top: 0px; left: 0px;" class="image_fmt">\n' +
                '                                        <img style="width: 100%;" src="/static/img/cover.png">\n' +
                '                                    </div>\n' +
                '                                    <div style="position: absolute; bottom: 0px; right: 0px;" class="view_image" >\n' +
                '                                        <img style="width: 100%;" src="/static/img/look.png" onclick="previewImg(this)">\n' +
                '                                    </div>\n' +
                '                                    <div style="position: absolute; top: 0px; right: 0px;" class="close_image">\n' +
                '                                        <i class="el-icon-close"></i>\n' +
                '                                    </div>\n' +
                '                                </div>';
        }

        $(".imageList").append(html);
        $(document).on("mouseleave",".imageObj",function(){
            console.log($(this).find("div")[0])
            let obj = $(this).find("div")[0];
            $(obj).attr("style","display:none;")
        });

        $(document).on("mouseenter",".imageObj",function(){
            console.log($(this).find("div")[0])
            let obj = $(this).find("div")[0];
            $(obj).attr("style","display:block;")});

        $(document).on("click",".fmt",function(){
            $(".image_fmt").remove();
            $(this).parent().parent().append('<div style="position: absolute; top: 0px; left: 0px;" class="image_fmt">\n' +
                '<img style="width: 100%;" src="/static/img/cover.png">\n' +
                '</div>')
        });

        $(document).on("click",".close_image",function(){
            $(this).parent().remove();
        });
    }
    $(".fmt").click(function(){
        $(".image_fmt").remove();
        $(this).parent().parent().append('                                    <div style="position: absolute; top: 0px; left: 0px;" class="image_fmt">\n' +
            '                                        <img style="width: 100%;" src="/static/img/cover.png">\n' +
            '                                    </div>')
    })
    function getImages(){
        var objs = [];
        for (let i = 0; i < $(".imageObj").length; i++) {
            var obj = {};
            obj.imagePath = $(".imageObj").eq(i).find("img").eq(0).attr("src");
            obj.isDefault = $(".imageObj").eq(i).find(".image_fmt").length > 0;
            objs.push(obj);
        }
        return objs;
    }
    function dataSplit(){
        var obj = [];
        obj = $("#getFeatureLabel").val().split(",");
        return obj;
    }
    function getDate(){
        var myDate = new Date((new Date).getTime() + 8*60*60*1000);
        var time = myDate.toJSON().split('T').join(' ').substr(0,19);
        return time;
    }
</script>

</html>