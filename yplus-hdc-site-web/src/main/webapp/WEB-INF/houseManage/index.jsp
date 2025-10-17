<%@ page language="java" contentType="text/html; charset=UTF-8" pageEncoding="UTF-8" %>
<%@ taglib prefix="c" uri="http://java.sun.com/jsp/jstl/core" %>
<!DOCTYPE html>
<html lang="en">
<head>
    <title>楼盘管理列表</title>
    <jsp:include page="../include/headNew.jsp"/>
</head>
<body>
<div id="estateManage">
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
                        <div class="app-main-top"><span class="header-search-left">楼盘管理</span></div>
                        <!-- 各种表单选择框 -->
                        <div class="app-main-head">
                            <el-row>
                                <div style="display: flex;margin: 0 10px">
                                    <el-select size="mini" clearable placeholder="城市" v-model="cityValue">
                                        <el-option
                                                v-for="item in citys"
                                                :key="item.cityID"
                                                :label="item.cityName"
                                                :value="item.cityID">
                                        </el-option>
                                    </el-select>

                                    <el-select style="margin: 0 10px"
                                               size="mini"
                                               clearable
                                               placeholder="行政区"
                                               v-model="districtID"
                                               @change="getGScopeByDistrictId(districtID)">
                                        <el-option v-for="item in districtOptions"
                                                   :key="item.districtID"
                                                   :label="item.districtName"
                                                   :value="item.districtID"></el-option>
                                    </el-select>
                                    <el-select style="margin: 0 10px"
                                               size="mini"
                                               clearable
                                               placeholder="板块"
                                               v-model="gscopeID">
                                        <el-option v-for="item in gScopeOptions"
                                                   :key="item.gscopeID"
                                                   :label="item.gscopeName"
                                                   :value="item.gscopeID"></el-option>
                                    </el-select>
                                    <jsp:include page="${cityShortEname}/index/part2.jsp"/>
<%--                                    <el-select style="margin: 0 10px"--%>
<%--                                               size="mini"--%>
<%--                                               clearable--%>
<%--                                               placeholder="类型"--%>
<%--                                               v-model="marketLevel">--%>
<%--                                        <el-option label="一手楼盘" value="2"></el-option>--%>
<%--                                        <el-option label="二手楼盘" value="3"></el-option>--%>
<%--                                    </el-select>--%>
                                    <el-select size="mini"
                                               style="margin: 0 10px"
                                               clearable
                                               placeholder="物业用途"
                                               v-model="propertyUsageValue">
                                        <el-option
                                                v-for="item in propertyUsages"
                                                :key="item.enumItemID"
                                                :label="item.enumItemName"
                                                :value="item.enumItemID">
                                        </el-option>
                                    </el-select>
                                    <el-select style="margin: 0 10px"
                                               size="mini"
                                               clearable
                                               placeholder="地铁线路"
                                               v-model="lineID">
                                        <el-option v-for="item in lineOptions"
                                                   :key="item.lineID"
                                                   :label="item.lineName"
                                                   :value="item.lineID">
                                        </el-option>
                                    </el-select>
                                </div>
                            </el-row>
                            <el-row>
                                <div style="display: flex;margin: 10px 10px 0px 10px">
                                    <el-select
                                            v-model="schoolID"
                                            clearable
                                            filterable
                                            remote
                                            reserve-keyword
                                            placeholder="请输入对口学校"
                                            :remote-method="remoteMethod"
                                            :loading="loading"
                                            size="mini">
                                        <el-option
                                                v-for="item in schoolOptions"
                                                :key="item.schoolID"
                                                :label="item.schoolName"
                                                :value="item.schoolID">
                                        </el-option>
                                    </el-select>
                                                                        <el-select style="margin: 0 10px"
                                                                                   size="mini"
                                                                                   :remote-method="searchMethod"
                                                                                   v-model="searchOption">
                                                                            <el-option label="楼盘名称" key="1" value="1"></el-option>
                                                                            <el-option label="楼盘别名" key="2" value="2"></el-option>
                                                                            <el-option label="楼盘地址" key="3" value="3"></el-option>
                                                                        </el-select>

                                    <el-autocomplete style="margin: 0 10px;width: 400px"
                                            v-model="estateName"
                                            :placeholder="estateNamePlaceholder"
                                            :fetch-suggestions="remoteEstateMethod"
                                            size="mini">
                                    </el-autocomplete>
                                    <el-button type="danger" size="mini" @click="searchEstateApi">搜索</el-button>
                                    <el-button type="primary" size="mini" @click="resetEstateForm">重置</el-button>
                                </div>
                            </el-row>
                        </div>
                        <!-- 下方表格 -->
                        <div class="app-main-middle">
                            <el-table :data="estateTableData" stripe style="width: 100%" size="mini" v-loading="serchLoading">
                                <el-table-column prop="estateName" label="楼盘名称" width="200">
                                    <template slot-scope="scope">
                                        <el-button type="text" size="mini" @click="getEstateById(scope.row.estateID, 0)">
                                            {{scope.row.estateName}}
                                        </el-button>
                                    </template>
                                </el-table-column>
                                <el-table-column prop="districtName" label="行政区"></el-table-column>
                                <el-table-column prop="gscopeName" label="板块"></el-table-column>
                                <jsp:include page="${cityShortEname}/index/part1.jsp"/>
                                <el-table-column prop="detailAddress" label="地址"></el-table-column>
                                <el-table-column prop="propertyUsagesStr" label="物业用途"></el-table-column>
                                <el-table-column prop="departmentName" label="归属部门"></el-table-column>
                                <el-table-column prop="buildingNum" label="栋座数"></el-table-column>
                                <el-table-column prop="houseNum" label="总户数"></el-table-column>
                                <el-table-column prop="imgNum" label="照片">
                                    <template slot-scope="scope">
                                        <el-button type="text" size="mini" @click="getEstateById(scope.row.estateID, 1)">
                                            {{Number(scope.row.imgNum) + Number(scope.row.houseTypeImgNum)}}
                                        </el-button>
                                    </template>
                                </el-table-column>
                                <el-table-column prop="schoolCount" label="对口学校"></el-table-column>
                            </el-table>
                        </div>
                    </div>
                </el-main>
                <el-footer style="text-align: center;margin-top: 10px">
                    <!-- 分页 -->
                    <el-pagination
                            background
                            @size-change="handleSizeEstateChange"
                            @current-change="handleCurrentEstateChange"
                            :current-page="currentPage"
                            :page-sizes="[20, 30, 40, 50]"
                            :page-size="pageSize"
                            layout="total, sizes, prev, pager, next, slot"
                            :total="estateTotal">
                        <span class="el-pagination__jump">前往
                            <div class="el-input el-pagination__editor is-in-pagination">
                                <input type="number" v-model.number="toCurrentPage" min="1"  @change="toCurrentPageChange"  class="el-input__inner">
                            </div>页
                        </span>
                        <el-button  size="mini" type="primary" plain  @click="handleCurrentEstateChange(toCurrentPage)">确定</el-button>
                    </el-pagination>
                </el-footer>

                <el-dialog :close-on-click-modal="false" title="照片查看" :visible.sync="estateImageVisible">
                    <el-row class="indexListBoxRow">
                        <el-col class="indexList_box"
                                v-for="(item,index) in estateImages"
                                :key="item.estateImgID"
                                :class="{ lastLine: (index + 1) % 5 == 0 }">
                            <div>
                                <img class="up_shadow" v-if="item.isDefault" src="/static/img/cover.png"/>
                                <el-image style="width: 100%; height: 180px"
                                          :src="item.imgPath"
                                          :preview-src-list="srcList">
                                </el-image>

                                <el-select v-if="item.imgType==25"
                                           disabled="true"
                                           style="width: 100%;margin-top: 5px"
                                           v-model="item.imgSubType" clearable
                                           placeholder="请选择小区图类型">
                                    <el-option
                                            v-for="item in estateImgTypeOptions"
                                            :key="item.itemID"
                                            :label="item.itemName"
                                            :value="item.itemID">
                                    </el-option>
                                </el-select>
                                <el-input
                                        v-if="item.imgType==25"
                                        disabled="true"
                                        style="width: 100%;margin-top: 5px"
                                        type="textarea"
                                        placeholder="请输入图片描述"
                                        v-model="item.imgDesc"
                                        maxlength="50"
                                        show-word-limit>
                                </el-input>
                            </div>
                        </el-col>
                    </el-row>
                </el-dialog>
            </el-container>
        </el-container>
    </el-container>
</div>
</body>

<script>
    new Vue({
        el: '#estateManage',
        data() {
            return {
                estateOptions: [],
                estateName: '',
                estateImages: [],
                menus: [],
                srcList: [],
                lineOptions: [],
                estateImageVisible: false,
                districtID: '',
                gscopeID: '',
                businessDistrictID:'',
                zoneID:'',
                lineID: '',
                schoolID: '',
                marketLevel: '',
                loading: false,
                currentPage: 1,  // 当前页码
                pageSize: 20,  // 每页显示的行数
                toCurrentPage: 1,  // 去往哪一页
                estateTableData: [],
                estateTotal: 0,
                pickedIndex: 1,
                menus: [],
                citys: '',
                cityValue: ${cityValue},
                propertyUsages: '',
                propertyUsageValue: '',
                estateID:'',
                districtDistrictOptions: [],
                regionsOptions: [],
                schoolOptions: [],
                districtOptions: [],
                gScopeOptions: [],
                businessDistrictOptions:[],
                zoneOptions:[],

                estateImgTypeOptions: [],
                serchLoading: true,
                searchOption:'1',
                estateNamePlaceholder:"请输入楼盘名称"
            }
        },

        mounted() {
            this.searchEstateApi();
            this.searchCityList();
            this.searchPropertyUsage();
            this.getAllBusinessDistrict();
            this.getAllLines();
            this.getAllDistrict();
            getNavigationForAPlus().then(res=>{
                this.menus =res
            });
        },
        watch:{
            searchOption:function () {
                if(this.searchOption=='1'){
                    this.estateNamePlaceholder="请输入楼盘名称"
                }
                if(this.searchOption=='2'){
                    this.estateNamePlaceholder="请输入楼盘别名"
                }
                if(this.searchOption=='3'){
                    this.estateNamePlaceholder="请输入楼盘地址"
                }
            }
        },
        methods: {
            //小区楼盘信息下拉使用，只显示20条
            remoteEstateMethod(queryString, cb) {
                if (queryString !== ''&&(this.searchOption=='1'||this.searchOption=='2')) {
                    let datas = {
                        pageIndex: 1,
                        pageSize: 20
                    }
                    if(this.searchOption=="1"){
                        datas['estateName']=queryString.trim()
                    }
                    if(this.searchOption=="2"){
                        datas['estateAlias']=queryString.trim()
                    }

                    // 发ajax请求，用以获取数据
                    const url = '/estatemanage/searchEstate';
                    axios.post(url, datas).then(
                        response => {
                            const data = response.data;
                            if (data.resultNo == 0) {
                                this.estateOptions = data.result.list;
                                let results = this.estateOptions.filter(item=>{
                                    if(this.searchOption=="1"){
                                        item.value = item.estateName;
                                    }
                                    if(this.searchOption=="2"){
                                        item.value = item.estateAlias;
                                    }

                                    return item;
/*                                    if (item.estateName.indexOf(queryString) > -1) {
                                        item.value = item.estateName;
                                        return item;
                                    }*/
                                });
                                cb(results);
                            } else {
                                this.$message.error(data.message);
                            }
                        }
                    ).catch(
                        response => { this.$message.error('请求失败') },
                    );
                } else {
                    this.estateOptions = [];
                    cb([]);
                }
            },
            getAllLines() {
                let datas = {}
                const url = '/dictionarymanage/line/searchLine';
                axios.post(url, datas).then(
                    response => {
                        const data = response.data;
                        if (data.resultNo == 0) {
                            this.lineOptions = data.result
                        } else {
                            this.$message.error(data.message);
                        }
                    }
                ).catch(
                    response => {
                        this.$message.error('请求失败');
                    },
                );
            },

            getAllDistrict() {
                let datas = {
                    districtNameMatch: ''
                }
                const url = '/dictionarymanage/district/getAllDistrict';
                axios.post(url, datas).then(
                    response => {
                        const data = response.data;
                        if (data.resultNo == 0) {
                            this.districtOptions = data.result
                        }
                    }
                ).catch(
                    response => {
                        this.$message.error('请求失败');
                    },
                );
            },

            getGScopeByDistrictId:function(districtId) {
                let datas = {
                    districtID: districtId
                }
                const url = '/dictionarymanage/block/getGScopeByDistrictId';
                axios.post(url, datas).then(
                    response => {
                        const data = response.data;
                        if (data.resultNo == 0) {
                            this.gScopeOptions = data.result
                        }
                    }
                ).catch(
                    response => {
                        this.$message.error('请求失败');
                    },
                );
            },
            getZoneByBusinessDistrictId:function(businessDistrictId) {
                let datas = {
                    businessDistrictID: businessDistrictId,
                    pageIndex:1,
                    pageSize:200
                }
                const url = '/dictionarymanage/businessZone/list';
                axios.post(url, datas).then(
                    response => {
                        const data = response.data;
                        console.log('bbb',data)
                        if (data.resultNo == 0) {
                            this.zoneOptions = data.data
                            console.log('aaa',this.zoneOptions)
                        }
                    }
                ).catch(
                    response => {
                        this.$message.error('请求失败');
                    },
                );
            },
            // 根据楼盘id获取小区图 栋座图
            searchEstateImgApi(estateId) {
                this.estateImageVisible = true;
                searchEnumItemByEnumName('EstateImgType').then(res=>{
                    this.estateImgTypeOptions =res
                });
                let datas = {
                    estateId: estateId,
                }
                const url = '/estatemanage/getEstateImg';
                axios.post(url, datas).then(
                    response => {
                        let data = response.data;
                        if (data.resultNo == 0) {
                            this.estateImages = data.result;
                            if(data.result.length > 0) {
                                this.srcList = [];
                                data.result.forEach((item,index) =>{
                                    this.srcList.push(item.imgPath);
                                })
                            }
                        } else {
                            this.$message.error(data.message);
                        }
                    }
                ).catch(
                    response => {
                        this.$message.error('请求失败');
                    },
                );
            },
            getEstateById(estateId, isImage) {
                window.open('/estatemanage/estatedetail?estateId='+estateId+'&isImage='+isImage);
            },
            getAllBusinessDistrict() {
                let datas = {
                    cityID: this.cityValue
                }
                const url = '/dictionarymanage/district/getAllBusinessDistrict';
                axios.post(url, datas).then(
                    response => {
                        const data = response.data;
                        if (data.resultNo == 0) {
                            this.businessDistrictOptions = data.result
                        }
                    }
                ).catch(
                    response => {
                        this.$message.error('请求失败');
                    },
                );
            },
            getRegionsByBusinessDistrictID:function(businessDistrictID) {
                let datas = {
                    businessDistrictID: businessDistrictID,
                    pageIndex: this.currentPage,
                    pageSize: 100
                }
                const url = '/dictionarymanage/regions/searchBusinessZone';
                axios.post(url, datas).then(
                    response => {
                        const data = response.data;
                        if (data.resultNo == 0) {
                            this.regionsOptions = data.result.list
                        }
                    }
                ).catch(
                    response => {
                        this.$message.error('请求失败');
                    },
                );
            },
            searchCityList() {
                let datas = {
                }
                const url = '/dictionarymanage/city/list';
                axios.post(url, datas).then(
                    response => {
                        const result = response.data;
                        this.citys = result.data;
                    }
                ).catch(
                    response => {
                        this.$message.error('请求失败');
                    },
                );
            },
            searchPropertyUsage() {
                let datas = {
                    enumName: "PropertyUsage",
                    isShow: true
                }
                const url = '/dictionarymanage/enumitem/list';
                axios.post(url, datas).then(
                    response => {
                        const result = response.data;
                        this.propertyUsages = result.data;
                    }
                ).catch(
                    response => {
                        this.$message.error('请求失败');
                    },
                );
            },
            // 重置
            resetEstateForm() {
                this.districtID = '';
                this.lineID = '';
                this.cityValue = ${cityValue};
                this.estateName = '';
                this.marketLevel = '';
                this.propertyUsageValue = '';
                this.gscopeID = '';
                this.schoolID = '';

                this.businessDistrictID = '';
                this.zoneID='';
                this.searchEstateApi();
            },
            searchEstateApi() {
                this.serchLoading = true;
                let datas = {
                    cityId: this.cityValue,
                    districtID: this.districtID,
                    lineID: this.lineID,
                    gscopeID: this.gscopeID,
                    schoolID: this.schoolID,
                    propertyUsages: this.propertyUsageValue == '' ? [] : [this.propertyUsageValue],
                    //estateName: this.estateName.trim(),
                    marketLevel: this.marketLevel,
                    pageIndex: this.currentPage,
                    pageSize: this.pageSize,

                    businessDistrictID:this.businessDistrictID,
                    zoneID:this.zoneID
                }

                if(this.searchOption=="1"){
                    datas['estateName']=this.estateName.trim()
                }
                if(this.searchOption=="2"){
                    datas['estateAlias']=this.estateName.trim()
                }
                if(this.searchOption=="3"){
                    datas['detailAddress']=this.estateName.trim()
                }
                // 发ajax请求，用以获取数据
                const url = '/estatemanage/searchEstate';
                axios.post(url, datas).then(
                    response => {
                        const data = response.data;
                        if (data.resultNo == 0){
                            this.estateTableData = data.result.list;
                            this.estateTotal = data.result.total;
                        } else {
                            this.$message.error(data.message);
                        }
                        this.serchLoading = false;
                    }
                ).catch(
                    response => {
                        this.serchLoading = false;
                        this.$message.error('请求失败');
                    },
                );
            },
            remoteMethod(query) {
                if (query !== '') {
                    let datas = {
                        schoolNameMatch: query,
                        pageIndex: 1,
                        pageSize: 20
                    }
                    const url = '/estatemanage/searchSchool';
                    axios.post(url, datas).then(
                        response => {
                            const data = response.data;
                            if (data.resultNo == 0){
                                this.schoolOptions = data.result.list;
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
                    this.schoolOptions = [];
                }
            },
            searchMethod(query) {

            },

            handleSizeEstateChange: function (size) {
                this.pageSize = size
                console.log(this.pageSize) // 每页下拉显示数据
                this.searchEstateApi();
            },
            handleCurrentEstateChange: function (currentPage) {
                this.currentPage = currentPage;
                this.toCurrentPage = currentPage;
                console.log(this.currentPage) // 点击第几页
                this.searchEstateApi();
            },
            hoverEven(data) {
                this.pickedIndex = data;
                console.log(data)
            },
            userLogout() {
                userLogout();
            },
            jumpUrl(navigationName, domainName, menuUrl) {
                if(navigationName != '楼盘字典') {
                    // 当前页面打开新的地址
                    window.open(domainName+menuUrl, '_blank');
                } else {
                    // 跳转
                    window.location.href = menuUrl
                }
            },
            // 页码change事件
            toCurrentPageChange(){
                // 总数量/每页显示数量向上取整 计算出最大页码
                let maxPage = Math.ceil(this.estateTotal/this.pageSize);
                // 如果超出最大页码则修改为最大页码
                if(this.toCurrentPage > maxPage){
                    this.toCurrentPage =  maxPage;
                }
            }
        },
    })
</script>

</html>