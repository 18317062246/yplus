<%@ page language="java" contentType="text/html; charset=UTF-8" pageEncoding="UTF-8" %>
<%@ taglib prefix="c" uri="http://java.sun.com/jsp/jstl/core" %>
<!DOCTYPE html>
<html lang="en">
<head>
    <title>操作日志</title>
    <jsp:include page="../include/headNew.jsp"/>
    <style>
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
                        <div class="app-main-top"><span class="header-search-left">操作日志</span></div>
                        <!-- 各种表单选择框 -->
                        <div class="app-main-head">
                            功能模块：
                            <el-select size="mini" clearable placeholder="全部模块" v-model="enumId"
                                       @change="getOpertionItem(enumId)">
                                <el-option v-for="obj1 in enumIds"
                                           :value="obj1.itemID"
                                           :label="obj1.itemName"
                                           :key="obj1.itemID">
                                </el-option>
                            </el-select>
                            <el-select size="mini" clearable placeholder="全部操作项" v-model="OpertionItemSele">
                                <el-option v-for="obj1 in OpertionItemSeles"
                                           :value="obj1.itemID"
                                           :label="obj1.itemName"
                                           :key="obj1.itemID">
                                </el-option>
                            </el-select>
                            <el-select size="mini" clearable placeholder="全部操作类型" v-model="OpertionType">
                                <el-option v-for="obj1 in OpertionTypes"
                                           :value="obj1.itemID"
                                           :label="obj1.itemName"
                                           :key="obj1.itemID">
                                </el-option>
                            </el-select>
                            <br>
                            <div style="margin-top: 10px">
                                时       间：
                                <el-date-picker
                                        v-model="value1"
                                        type="daterange"
                                        unlink-panels
                                        range-separator="-"
                                        start-placeholder="开始日期"
                                        end-placeholder="结束日期"
                                        value-format="yyyy-MM-dd HH:mm:ss"
                                        :picker-options="pickerOptions"
                                        :default-time="['00:00:00', '23:59:59']"
                                        size="mini">
                                </el-date-picker>
                                <div style="display: inline-block;width: 200px;">
                                    <el-input placeholder="可输入操作人\关键字" v-model="keyword" size="mini"></el-input>
                                </div>
                                <el-button type="danger" size="mini" @click="searchBtn">搜索</el-button>
                                <el-button type="primary" size="mini" @click="resetOperateLogForm">重置</el-button>
                            </div>
                        </div>
                        <!-- 下方表格 -->
                        <div class="app-main-middle">
                            <el-table :data="logTableData" stripe style="width: 100%" size="mini">
                                <el-table-column prop="moduleTypeDesc" label="功能模块"></el-table-column>
                                <el-table-column prop="operationItemDesc" label="操作项"></el-table-column>
                                <el-table-column prop="operationTypeDesc" label="操作类型"></el-table-column>
                                <el-table-column  label="操作日志">
                                    <template slot-scope="scope">
                                        <div v-html="scope.row.operationContent"></div>
                                    </template>
                                </el-table-column>
                                <el-table-column prop="createUser" label="操作人"></el-table-column>
                                <el-table-column prop="createTime" label="操作时间"></el-table-column>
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
                            layout="total, sizes, prev, pager, next,slot"
                            :total="logTotal">

                        <span class="el-pagination__jump">前往
                            <div class="el-input el-pagination__editor is-in-pagination"><!---->
                                <input type="number" autocomplete="off" min="1" v-model.number="toCurrentPage"  @change="toCurrentPageChange" class="el-input__inner">

                            </div>页
                        </span>
                        <%--style="background-color: #409EFF;color: #FFF;"--%>

                        <el-button  size="mini" type="primary" plain  @click=" handleCurrentChange(toCurrentPage)"  >确定</el-button>
                    </el-pagination>

                </el-footer>
            </el-container>
        </el-container>
    </el-container>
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
                pageMax: 10,
                logTableData: [],
                logTotal: 0,
                value1:[],
                enumId:'',
                enumIds:[],
                OpertionItemSele:'',
                OpertionItemSeles:[],
                OpertionType:'',
                OpertionTypes:[],
                keyword:'',
                pickedIndex: 5,
                menus: [],
                pickerOptions: {
                    shortcuts: [{
                        text: '最近一周',
                        onClick(picker) {
                            const end = new Date();
                            const start = new Date();
                            start.setTime(start.getTime() - 3600 * 1000 * 24 * 6);
                            picker.$emit('pick', [start, end]);
                        }
                    }, {
                        text: '最近一个月',
                        onClick(picker) {
                            const end = new Date();
                            const start = new Date();
                            start.setTime(start.getTime() - 3600 * 1000 * 24 * 30);
                            picker.$emit('pick', [start, end]);
                        }
                    }]
                },
            }
        },
        mounted() {
            this.searchOperateLogApi()
            this.initSelect1()

            this.initSelect3()
            getNavigationForAPlus().then(res=>{
                this.menus =res
            });
        },

        methods: {
            // 重置
            resetOperateLogForm() {
                this.enumId = '';
                this.OpertionItemSele = '';
                this.OpertionType = '';
                this.value1 = [];
                this.keyword = '';
                this.searchOperateLogApi();
            },

            searchBtn(){
                let datas = {
                    keyWordMatch: this.keyword,
                    startTime: this.value1[0] == null ? '' : this.value1[0],
                    endTime: this.value1[1] == null ? '' : this.value1[1],
                    pageIndex: 1,
                    pageSize: 20,
                    moduleType:this.enumId,
                    operationItem:this.OpertionItemSele,
                    operationType:this.OpertionType,
                }
                // 发ajax请求，用以获取数据
                const url = '/opeartelog/searchOperateLog';
                axios.post(url, datas).then(
                    response => {
                        if(response.data.resultNo == '0'){
                            const result = response.data.result;
                            this.logTableData = result.list;
                            this.logTotal = result.total;
                        }else{
                            this.$message.error(response.data.message);
                        }

                    }
                ).catch(
                    response => {
                        this.$message.error('请求失败');
                    },
                );
            },

            initSelect1(){
                let datas1 = { "enumId": 11};
                // 发ajax请求，用以获取数据
                const url = '/opeartelog/enumItemList';
                axios.post(url, datas1).then(
                    response => {
                        let data = response.data;
                        if (data.resultNo == 0) {
                            this.enumIds = response.data.result;
                        }else {
                            this.$message.error(data.message);
                        }
                    }
                ).catch(
                    response => {
                        this.$message.error('请求失败');
                    },
                );
            },
            initSelect2(){
                let datas1 = { "enumId": 12};
                // 发ajax请求，用以获取数据
                const url = '/opeartelog/enumItemList';
                axios.post(url, datas1).then(
                    response => {
                        this.OpertionItemSeles = response.data.result;
                    }
                ).catch(
                    response => {
                        this.$message.error('请求失败');
                    },
                );
            },
            getOpertionItem(itemId){
                let datas1 = { "enumItemId": itemId};
                // 发ajax请求，用以获取数据
                const url = '/opeartelog/searchRelationByItemID';
                axios.post(url, datas1).then(
                    response => {
                        this.OpertionItemSeles = response.data.result;
                    }
                ).catch(
                    response => {
                        this.$message.error('请求失败');
                    },
                );
            },
            initSelect3(){
                let datas1 = { "enumId": 13};
                // 发ajax请求，用以获取数据
                const url = '/opeartelog/enumItemList';
                axios.post(url, datas1).then(
                    response => {
                        this.OpertionTypes = response.data.result;
                    }
                ).catch(
                    response => {
                        this.$message.error('请求失败');
                    },
                );
            },
            //请求列表数据接口
            searchOperateLogApi() {
                let datas = {
                    keyWordMatch: this.keyword,
                    startTime: this.value1[0] == null ? '' : this.value1[0] + " 00:00:00",
                    endTime: this.value1[1] == null ? '' : this.value1[1] + " 00:00:00",
                    pageIndex: this.currentPage,
                    pageSize: this.pageSize,
                    moduleType:this.enumId,
                    operationItem:this.OpertionItemSele,
                    operationType:this.OpertionType,
                }
                // 发ajax请求，用以获取数据
                const url = '/opeartelog/searchOperateLog';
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
                        this.$message.error('请求失败');
                    },
                );
            },
            // size-change	pageSize 改变时会触发	每页条数size
            handleSizeChange: function (size) {
                this.pageSize = size;
                console.log(this.pageSize) // 每页下拉显示数据
                this.searchOperateLogApi();
            },
            // current-change	currentPage 改变时会触发	当前页currentPage
            handleCurrentChange: function (currentPage) {
                this.currentPage = currentPage;
                this.toCurrentPage = currentPage;
                console.log(this.currentPage) // 点击第几页
                this.searchOperateLogApi();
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
            // 页码change事件
            toCurrentPageChange(){
                // 总数量/每页显示数量向上取整 计算出最大页码
                let maxPage = Math.ceil(this.logTotal/this.pageSize);
                // 如果超出最大页码则修改为最大页码
                if(this.toCurrentPage > maxPage){
                    this.toCurrentPage =  maxPage;
                }
            }

        },
    })
</script>

</html>