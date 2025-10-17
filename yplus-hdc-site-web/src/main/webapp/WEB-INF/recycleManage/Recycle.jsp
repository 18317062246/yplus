<%@ page language="java" contentType="text/html; charset=UTF-8" pageEncoding="UTF-8" %>
<%@ taglib prefix="c" uri="http://java.sun.com/jsp/jstl/core" %>
<!DOCTYPE html>
<html lang="en">
<head>
    <title>回收站</title>
    <jsp:include page="../include/headNew.jsp"/>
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
                        <div class="app-main-top"><span class="header-search-left">回收站</span></div>
                        <!-- 各种表单选择框 -->
                        <div class="app-main-head">
                            <el-row>
                                <div style="display: flex;margin: 0 10px">
                                    <el-select size="mini" clearable
                                               placeholder="住宅战区"
                                               v-model="businessDistrictId"
                                               @change="initSelect2">
                                        <el-option v-for="item in districtDistrictOptions"
                                                   :key="item.businessDistrictID"
                                                   :label="item.businessDistrictName"
                                                   :value="item.businessDistrictID">
                                        </el-option>
                                    </el-select>

                                    <el-select
                                            style="margin: 0 10px"
                                            size="mini"
                                            v-model="zoneId"
                                            clearable
                                            placeholder="住宅片区">
                                        <el-option
                                                v-for="obj in zones"
                                                :key="obj.zoneID"
                                                :label="obj.zoneName"
                                                :value="obj.zoneID">
                                        </el-option>
                                    </el-select>

                                    <el-select size="mini" clearable placeholder="楼盘" v-model="marketLevel">
                                        <el-option
                                                v-for="obj in marketLevelList"
                                                :key="obj.value"
                                                :label="obj.label"
                                                :value="obj.value">
                                        </el-option>
                                    </el-select>
                                    <div style="display: inline-block;width: 300px;margin: 0 10px">
                                        <el-input placeholder="请输入房源keyId" v-model="aplusId" size="mini"></el-input>
                                    </div>
                                </div>
                            </el-row>
                            <el-row>
                                <div style="display: flex;margin: 10px 10px 0px 10px">
                                    <div style="display: inline-block">
                                        <el-autocomplete style="width: 400px"v-model="estateNameMatch"
                                                         placeholder="请输入楼盘名称"
                                                         :fetch-suggestions="remoteEstateMethod"
                                                         size="mini">
                                        </el-autocomplete>
                                    </div>

                                    <div style="display: inline-block;;margin: 0 10px">
                                        <el-select
                                                size="mini"
                                                v-model="buildingNameMatch"
                                                filterable
                                                remote
                                                reserve-keyword
                                                placeholder="请输入栋座单元"
                                                :remote-method="remoteBudingMethod"
                                                :loading="loading3" clearable >
                                            <el-option
                                                    v-for="obj in buildingList"
                                                    :key="obj.buildingName"
                                                    :label="obj.buildingName"
                                                    :value="obj.buildingName">
                                            </el-option>
                                        </el-select>
                                    </div>

                                    <div style="display: inline-block;margin: 0 10px">
                                        <el-select
                                                size="mini"
                                                v-model="roomNoMatch"
                                                filterable
                                                remote
                                                reserve-keyword
                                                placeholder="请输入房间号"
                                                :remote-method="remoteRoomMethod"
                                                :loading="loading4" clearable >
                                            <el-option
                                                    v-for="obj in rooms"
                                                    :key="obj.roomNo"
                                                    :label="obj.roomNo"
                                                    :value="obj.roomNo">
                                            </el-option>
                                        </el-select>
                                    </div>

                                    <el-button type="danger" size="mini" @click="searchBtn">搜索</el-button>
                                    <el-button type="primary" size="mini" @click="resetRecycleLogForm">重置</el-button>
                                </div>
                            </el-row>
                        </div>
                        <el-button v-show="verifyPermissions['hdc.recycle-bin.house.recovery']" type="danger" size="mini" @click="batchRestore">恢复房源</el-button>
                        <el-button v-show="verifyPermissions['hdc.recycle-bin.house.delete']" type="danger" size="mini" @click="batchDelete">删除房源</el-button>
                        <!-- 下方表格 -->
                        <div class="app-main-middle">
                            <el-table
                                    v-loading="loadingSerch"
                                    :data="RecycleTableData"
                                    stripe
                                    style="width: 100%"
                                    size="mini"
                                    @selection-change="handleSelectionChange"
                                    ref="registTable">
                                <el-table-column type="selection" width="55" align="center"> </el-table-column>
                                <el-table-column prop="businessDistrictName" label="住宅战区"></el-table-column>
                                <el-table-column prop="zoneName" label="住宅片区"></el-table-column>
                                <el-table-column prop="houseCode" label="房源编号">
                                    <template slot-scope="scope">
                                        <el-button type="text" @click="newPage(scope.row.propertyDetailUrl)">{{scope.row.houseCode}}</el-button>
                                    </template>
                                </el-table-column>
                                <el-table-column prop="estateName" label="楼盘名称"></el-table-column>
                                <el-table-column prop="buildingName" label="栋座单元"></el-table-column>
                                <el-table-column prop="roomNo" label="房号"></el-table-column>
                                <el-table-column prop="updateTime" label="删除时间"></el-table-column>
                                <el-table-column prop="updateUserName" label="删除人	"></el-table-column>
                                <el-table-column prop="createTime" label="操作">
                                    <template slot-scope="scope">
                                        <el-button v-show="verifyPermissions['hdc.recycle-bin.house.recovery']"
                                                   @click="handleClick(scope.row)" type="text" size="mini">恢复</el-button>
                                        <el-button v-show="verifyPermissions['hdc.recycle-bin.house.delete']"
                                                   @click="del(scope.row)" type="text" size="mini">删除</el-button>
                                    </template>
                                </el-table-column>
                                <el-table-column prop="aplusId" label="aplusId" v-if="false"></el-table-column>
                            </el-table>
                        </div>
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
                            :total="RecycleTotal">
                        <span class="el-pagination__jump">前往
                            <div class="el-input el-pagination__editor is-in-pagination">
                                <input type="number" v-model.number="toCurrentPage" min="1" @change="toCurrentPageChange" class="el-input__inner">
                            </div>页
                        </span>
                        <el-button  size="mini" type="primary" plain  @click="handleCurrentChange(toCurrentPage)">确定</el-button>
                    </el-pagination>
                </el-footer>
            </el-container>
        </el-container>
    </el-container>
    <%--//恢复弹出框--%>
    <el-dialog :close-on-click-modal="false"
            title="提示"
            :visible.sync="restores"
            width="30%"
            :before-close="handleClose">
        <span>确定要恢复选中的数据吗？</span>
        <span slot="footer" class="dialog-footer">
    <el-button @click="restores = false">取 消</el-button>
    <el-button type="primary" @click="onRestore">确 定</el-button>
  </span>
    </el-dialog>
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
</div>
</body>

<script>
    new Vue({
        el: '#app',
        data() {
            return {
                currentPage: 1,  // 当前页码
                pageSize: 20,  // 每页显示的行数
                toCurrentPage: 1,  // 去往哪一页
                roomNoMatch:'',
                zoneId:'',
                marketLevel:'',
                estateNameMatch:'',
                businessDistrictId:'',
                aplusId:'',
                buildingNameMatch:'',
                districtDistrictOptions:[],
                zones:[],
                estateList:[],
                buildingList:[],
                rooms:[],
                marketLevelList:[
                    {value:'',label:'全部'},{value:'2',label:'一手代理楼盘'},{value:'3',label:'二手楼盘'}
                ],
                restores: false,//恢复弹框可视
                deletes:false,//删除弹框可视
                RecycleTableData:[],
                RecycleTotal:0,
                pickedIndex: 6,
                loading:false,
                loading2:false,
                loading3:false,
                loading4:false,
                menus: [],
                loadingSerch:true,
                verifyPermissions: ${verifyPermissions},
            }
        },
        mounted() {
            this.searchRecycleBinApi()
            this.getAllBusinessDistrict()
            getNavigationForAPlus().then(res=>{
                this.menus =res
            });
        },

        methods: {
            //楼盘下拉使用，只显示20条
            remoteEstateMethod(queryString, cb) {
                if (queryString !== '') {
                    let datas = {
                        estateName: queryString.trim(),
                        pageIndex: 1,
                        pageSize: 20
                    }
                    // 发ajax请求，用以获取数据
                    const url = '/estatemanage/searchEstate';
                    axios.post(url, datas).then(
                        response => {
                            const data = response.data;
                            if (data.resultNo == 0){
                                this.estateList = this.unique(data.result.list, "estateName");
                                let results = this.estateList.filter(item=>{
                                    if (item.estateName.indexOf(queryString) > -1) {
                                        item.value = item.estateName;
                                        return item;
                                    }
                                });
                                cb(results);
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
                    this.estateList = [];
                    cb([]);
                }
            },
            //单元下拉使用
            remoteBudingMethod(query) {
                if (query !== '') {
                    this.loading3 = true;
                    let datas = {
                        estateName: this.estateNameMatch,
                        buildingName:query.trim(),
                        pageIndex: 1,
                        pageSize: 20
                    }
                    // 发ajax请求，用以获取数据
                    const url = '/estatemanage/searchBuildingList';
                    axios.post(url, datas).then(
                        response => {
                            const data = response.data;
                            if (data.resultNo == 0){
                                this.buildingList = this.unique(data.result.list, "buildingName");
                            } else {
                                this.$message.error(data.message);
                            }
                            this.loading3 = false;
                        }
                    ).catch(
                        response => {
                            this.$message.error('请求失败');
                            this.loading3 = false;
                        },
                    );
                } else {
                    this.buildingList = [];
                }
            },
            //房间下拉
            remoteRoomMethod(query) {
                if (query !== '') {
                    this.loading4 = true;
                    let datas = {
                        estateNameMatch: this.estateNameMatch,
                        buildingNameMatch:this.buildingNameMatch,
                        roomNoMatch:query.trim(),
                        pageIndex: 1,
                        pageSize: 20
                    }
                    // 发ajax请求，用以获取数据
                    const url = '/recyclebin/searchRecycleBins';
                    axios.post(url, datas).then(
                        response => {
                            const data = response.data;
                            if (data.resultNo == 0){
                                this.rooms = this.unique(data.result.list, "roomNo");
                            } else {
                                this.$message.error(data.message);
                            }
                            this.loading4 = false;
                        }
                    ).catch(
                        response => {
                            this.$message.error('请求失败');
                            this.loading4 = false;
                        },
                    );
                } else {
                    this.rooms = [];
                }
            },
            searchBtn(){
                this.loadingSerch = true;
                let datas = {
                    pageIndex: 1,
                    pageSize: 20,
                }
                if(this.aplusId != null && this.aplusId != ''){
                    datas.aplusId=this.aplusId
                }
                if(this.buildingNameMatch != null && this.buildingNameMatch != ''){
                    datas.buildingNameMatch=this.buildingNameMatch
                }
                if(this.businessDistrictId != null && this.businessDistrictId != ''){
                    datas.businessDistrictId=this.businessDistrictId
                }
                if(this.estateNameMatch != null && this.estateNameMatch != ''){
                    datas.estateNameMatch=this.estateNameMatch
                }
                if(this.marketLevel != null && this.marketLevel != ''){
                    datas.marketLevel=this.marketLevel
                }
                if(this.roomNoMatch != null && this.roomNoMatch != ''){
                    datas.roomNoMatch=this.roomNoMatch
                }
                if(this.zoneId != null && this.zoneId != ''){
                    datas.zoneId=this.zoneId
                }
                // 发ajax请求，用以获取数据
                const url = '/recyclebin/searchRecycleBins';
                axios.post(url, datas).then(
                    response => {
                        const r = response.data;
                        if (r.resultNo == 0) {
                            this.RecycleTableData = r.result.list;
                            this.RecycleTotal = r.result.total;
                        } else {
                            this.$message.error(r.message);
                        }
                        this.loadingSerch = false;
                    }
                ).catch(
                    response => {
                        this.loadingSerch = false;
                        alert('请求失败');
                    },
                );

            },
            // 重置
            resetRecycleLogForm() {
                this.aplusId = '';
                this.buildingNameMatch = '';
                this.businessDistrictId = '';
                this.estateNameMatch = '';
                this.marketLevel = '';
                this.roomNoMatch = '';
                this.zoneId = '';
                this.searchRecycleBinApi();
            },

            getAllBusinessDistrict() {
                let datas = {
                    businessDistrictName: ''
                }
                const url = '/dictionarymanage/district/getAllBusinessDistrict';
                axios.post(url, datas).then(
                    response => {
                        const data = response.data;
                        if (data.resultNo == 0) {
                            this.districtDistrictOptions = data.result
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

            handleSelectionChange(val) {
                this.multipleSelection = val;
            },
            initSelect2() {
                let datas1 = { "pageIndex": 0,"pageSize":1000,"businessDistrictID":this.businessDistrictId};
                // 发ajax请求，用以获取数据
                const url = '/dictionarymanage/businessZone/list';
                axios.post(url, datas1).then(
                    response => {
                        const r = response.data;
                        if (r.resultNo == 0) {
                            this.zones = r.data
                        }
                    }
                ).catch(
                    response => {
                        alert('请求失败');
                    },
                );
            },
            //请求列表数据接口
            searchRecycleBinApi() {
                this.loadingSerch = true;
                let datas = {
                    pageIndex: this.currentPage,
                    pageSize: this.pageSize
                }
                if(this.aplusId != null && this.aplusId != ''){
                    datas.aplusId=this.aplusId
                }
                if(this.buildingNameMatch != null && this.buildingNameMatch != ''){
                    datas.buildingNameMatch=this.buildingNameMatch
                }
                if(this.businessDistrictId != null && this.businessDistrictId != ''){
                    datas.businessDistrictId=this.businessDistrictId
                }
                if(this.estateNameMatch != null && this.estateNameMatch != ''){
                    datas.estateNameMatch=this.estateNameMatch
                }
                if(this.marketLevel != null && this.marketLevel != ''){
                    datas.marketLevel=this.marketLevel
                }
                if(this.roomNoMatch != null && this.roomNoMatch != ''){
                    datas.roomNoMatch=this.roomNoMatch
                }
                if(this.zoneId != null && this.zoneId != ''){
                    datas.zoneId=this.zoneId
                }
                // 发ajax请求，用以获取数据
                const url = '/recyclebin/searchRecycleBins';
                axios.post(url, datas).then(
                    response => {
                        const r = response.data;
                        if (r.resultNo == 0) {
                            this.RecycleTableData = r.result.list;
                            this.RecycleTotal = r.result.total;
                        } else {
                            this.$message.error(r.message);
                        }
                        this.loadingSerch = false;
                    }
                ).catch(
                    response => {
                        this.loadingSerch = false;
                        alert('请求失败');
                    },

                );

            },
            // size-change	pageSize 改变时会触发	每页条数size
            handleSizeChange: function (size) {
                this.pageSize = size
                console.log(this.pageSize) // 每页下拉显示数据
                this.searchRecycleBinApi();
            },
            // current-change	currentPage 改变时会触发	当前页currentPage
            handleCurrentChange: function (currentPage) {
                this.toCurrentPage = currentPage;
                this.currentPage = currentPage;
                console.log(this.currentPage) // 点击第几页
                this.searchRecycleBinApi();
            },
            handleClick(row) {
                this.$confirm('确定恢复该房源?', '提示', {
                    confirmButtonText: '确定',
                    cancelButtonText: '取消',
                    type: 'warning'
                }).then(() => {
                    let data = {};
                    data.houseIdList = [];
                    data.houseIdList.push(row.houseID);
                    axios.post('/recyclebin/batchRestoreHouse', data).then(
                        response => {
                            this.$message({
                                message: '恢复成功！',
                                type: 'success'
                            });
                            this.searchRecycleBinApi();
                        }
                    ).catch(
                        response => {
                            this.$message.error('请求失败');
                        },
                    );
                }).catch(() => {
                    this.$message({
                        type: 'info',
                        message: '已取消恢复'
                    });
                });
            },
            del(dataRow){
                this.$confirm('此操作将删除该数据, 是否继续?', '提示', {
                    confirmButtonText: '确定',
                    cancelButtonText: '取消',
                    type: 'warning'
                }).then(() => {
                     let data = {};
                    data.houseIdList = [];
                    data.houseIdList.push(dataRow.houseID);
                    axios.post('/recyclebin/batchDeleteHouse', data).then(
                        response => {
                            this.$message({
                                message: '删除成功！',
                                type: 'success'
                            });
                            this.searchRecycleBinApi();
                        }
                    ).catch(
                        response => {
                            this.$message.error('请求失败');
                        },
                    );
                }).catch(() => {
                    this.$message({
                        type: 'info',
                        message: '已取消删除'
                    });
                });
            },
            hoverEven(data) {
                this.pickedIndex = data;
            },
            userLogout() {
                userLogout();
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
            batchRestore(){
                console.log(this.$refs.registTable.selection)
                console.log(this.$refs.registTable.selection.length)
                if(this.$refs.registTable.selection.length > 0){
                    this.restores= true;
                }else{
                    this.opens();
                }

            },
            batchDelete(){
                console.log(this.$refs.registTable.selection)
                console.log(this.$refs.registTable.selection.length)
                if(this.$refs.registTable.selection.length > 0){
                    this.deletes= true;
                }else{
                    this.opens();
                }
            },
            handleClose(done) {
                this.$confirm('确认关闭？')
                    .then(_ => {
                        done();
                    })
                    .catch(_ => {});
            },
            onDeletet(){
                this.deletes = false;
                let data = {};
                data.houseIdList = [];
                for (let i = 0; i < this.$refs.registTable.selection.length; i++) {
                    data.houseIdList.push(this.$refs.registTable.selection[i].houseID)
                }
                axios.post('/recyclebin/batchDeleteHouse', data).then(
                    response => {
                        this.$message({
                            message: '删除成功！',
                            type: 'success'
                        });
                        this.searchRecycleBinApi();
                    }
                ).catch(
                    response => {
                        this.$message.error('请求失败');
                    },
                );

            },
            onRestore(){
                this.restores = false;
                let data = {};
                data.houseIdList = [];
                for (let i = 0; i < this.$refs.registTable.selection.length; i++) {
                    data.houseIdList.push(this.$refs.registTable.selection[i].houseID)
                }
                axios.post('/recyclebin/batchRestoreHouse', data).then(
                    response => {
                        this.$message({
                            message: '恢复成功！',
                            type: 'success'
                        });
                        this.searchRecycleBinApi();
                    }
                ).catch(
                    response => {
                        alert('请求失败');
                    },
                );
            },
            opens() {
                this.$message({
                    message: '请选择数据！',
                    type: 'warning'
                });
            },
            newPage(data){
                window.open(data)
            },
            unique(arr, val) {
                const res = new Map()
                return arr.filter((item) => !res.has(item[val]) && res.set(item[val], 1))
            },

            // 页码change事件
            toCurrentPageChange(){
                // 总数量/每页显示数量向上取整 计算出最大页码
                let maxPage = Math.ceil(this.RecycleTotal/this.pageSize);
                // 如果超出最大页码则修改为最大页码
                if(this.toCurrentPage > maxPage){
                    this.toCurrentPage =  maxPage;
                }
            }
        },
    })
</script>

</html>