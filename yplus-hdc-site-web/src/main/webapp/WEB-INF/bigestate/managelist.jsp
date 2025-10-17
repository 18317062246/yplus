<%@ page language="java" contentType="text/html; charset=UTF-8" pageEncoding="UTF-8" %>
<%@ taglib prefix="c" uri="http://java.sun.com/jsp/jstl/core" %>
<!DOCTYPE html>
<html lang="en">
<head>
    <jsp:include page="../include/headNew.jsp"/>
    <jsp:include page="../include/common.jsp"/>
    <jsp:include page="../include/bigestate/managelist.jsp"/>
    <link rel="stylesheet" type="text/css" href="/static/css/bigestate/managelist.css" />
    <script type="text/javascript" src="/static/js/bigestate/managelist.js"></script>

</head>
<body>
<div id="bigEstate">
    <el-container>
        <c:if test="${ inCentaSpace != '1' }">
            <jsp:include page="../include/header.jsp"/>
        </c:if>
        <el-container>
            <c:if test="${ inCentaSpace != '1' }">
                <jsp:include page="../include/aside.jsp"/>
            </c:if>
            <el-container>
                <div class="layui-form">


                    <div class="font-one">大盘管理</div>

                    <!-- 各种表单选择框 -->
                    <div class="main-top">
                        <div class="layui-inline selects-div-middle" >
                            <select  placeholder="城市" value="${cityValue}"  name="selectCity" id="selectCity" lay-verify="" lay-filter="selectCity">
                                <option value="">城市</option>
                            </select>
                        </div>
                        <div class="layui-inline selects-div-middle" >
                            <select  name="selectDistrict" id="selectDistrict" lay-verify="" lay-filter="selectDistrict">
                                <option value="">行政区</option>
                            </select>
                        </div>
                        <div class="layui-inline selects-div-middle" >
                            <select  name="selectGscope" id="selectGscope" lay-verify="" lay-filter="selectGscope">
                                <option value="">板块</option>
                            </select>
                        </div>
                        <div class="layui-inline selects-div-large" >
                            <select  name="selectWebDistrict" id="selectWebDistrict" lay-verify="" lay-filter="selectWebDistrict">
                                <option value="">住宅战区</option>
                            </select>
                        </div>
                        <div class="layui-inline selects-div-large" >
                            <select  name="selectZone" id="selectZone" lay-verify="" lay-filter="selectZone">
                                <option value="">住宅片区</option>
                            </select>
                        </div>
                        <div class="layui-inline selects-div-large" >
                            <select  name="selectShopDistrict" id="selectShopDistrict" lay-verify="" lay-filter="selectShopDistrict">
                                <option value="">商铺战区</option>
                            </select>
                        </div>
                        <div class="layui-inline selects-div-large" >
                            <select  name="selectShopZone" id="selectShopZone" lay-verify="" lay-filter="selectShopZone">
                                <option value="">商铺片区</option>
                            </select>
                        </div>
                        <div class="layui-inline selects-div-large" >
                            <select  name="selectOfficeDistrict" id="selectOfficeDistrict" lay-verify="" lay-filter="selectOfficeDistrict">
                                <option value="">写字楼战区</option>
                            </select>
                        </div>
                        <div class="layui-inline selects-div-large" >
                            <select  name="selectOfficeZone" id="selectOfficeZone" lay-verify="" lay-filter="selectOfficeZone">
                                <option value="">写字楼片区</option>
                            </select>
                        </div>
                        <div class="layui-inline selects-div-middle"  >
                            <select class="selects" name="selectSearchStr" id="selectSearchStr" lay-verify="" lay-filter="selectSearchStr">
                                <option value="estateName">大盘名</option>
                                <option value="certName">楼盘产证名</option>
                                <option value="detailAddress">楼盘地址</option>
                            </select>
                        </div>
                        <div class="layui-inline">
                            <input style="display: none" type="text" placeholder="大盘名称" id="communityName" class="layui-input input-height el-autocomplete" />
<%--                            <div id="communityNameDiv" >
                                <select  lay-ignore class="communityNameSelect" id="communityNameSelect" name="communityNameSelect" >
                                    <option></option>
                                </select>
                            </div>--%>
                            <div id="communityNameDiv" style="height: 54px;">
                            <el-autocomplete style=""
                                             v-model="estateName"
                                             placeholder="请输入大盘名称"
                                             :fetch-suggestions="remoteEstateMethod"
                                             :popper-class="el-autocomplete-suggestion"
                                             :popper-append-to-body="false"
                                             size="mini">
                            </el-autocomplete>
                            </div>
                        </div>

                        <div class="layui-inline" >
                            <!-- 2个按钮 -->
                            <div class="btns">
                                <input type="button" class="search-middle" id="btnSearch"  value="搜索"/>
                                <input type="button" class="reset" id="btnReset"  value="重置"/>
                            </div>
                        </div>
                    </div>

                    <!-- 下方表格 -->
                    <div class="main-bottom">
                        <div class="main-bottom-btns">
                            <a class="hdcestate-bigmanageradd" href="/hdc/bigestate/manage/edit" target="view_window"><div class="search-middle">新增</div> </a>
                            <%--<div id="main-bottom-btns-export" class="search-middle">导出</div>--%>
                            <div id="main-bottom-btns-del" class="search-middle hdcestate-bigmanagerdelete">删除</div>
                        </div>
                        <div class="bigestateTableDiv">

                        <table class="layui-table bigestateTable" lay-even lay-skin="nob">

                            <thead>
                            <tr>
                                <th style="width: 10px !important;" class="checkFirst"><input type="checkbox" name="" class="cbxChooseAll" lay-skin="primary" lay-filter="cbxChooseAll"></th>
                                <th style="width: 50px;">大盘名称</th>
                                <th style="width: 25px;">城市</th>
                               <%-- <th>行政区</th>
                                <th>板块</th>
                                <th>住宅战区</th>
                                <th>住宅片区</th>
                                <th>商铺战区</th>
                                <th>商铺片区</th>
                                <th>写字楼战区</th>
                                <th>写字楼片区</th>--%>
                                <th style="width: 70px">行政区/板块</th>
                                <th style="width: 200px">战区/片区</th>
                                <th style="width: 100px">大盘地址</th>
                                <th style="width: 40px;">楼盘数</th>
                                <th style="width: 40px;">栋座数</th>
                                <th style="width: 40px;">房间数</th>
                                <th style="width: 50px;">登记时间</th>
                                <th style="width: 50px;">更新时间</th>
                                <th style="width: 40px;">更新人</th>
<%--                                <th>操作</th>--%>
                            </tr>
                            </thead>
                            <tbody id="tdCommunityInfo">

                            </tbody>
                        </table>
                        </div>
                    </div>

                    <!-- 分页 -->
                    <div class="laypage">
                        <div id="page">
                        </div>
                    </div>

                </div>
            </el-container>
        </el-container>
    </el-container>
</div>



</body>
<%--<jsp:include page="../include/vue.jsp">
    <jsp:param  name="el" value="bigEstate"/>
    <jsp:param  name="pickedIndex" value="0"/>
</jsp:include>--%>
<script>
    let v= new Vue({
        el: '#bigEstate',
        data() {
            return {
                pickedIndex: 0,
                menus: [],
                estateOptions: [],
                estateName: '',
                currentPage: 1,  // 当前页码
                pageSize: 20  // 每页显示的行数
            }
        },

        mounted() {
            getNavigationForAPlus().then(res=>{
                this.menus =res
            });
        },
        methods: {
            hoverEven(data) {
                this.pickedIndex = data;
                console.log(data)
            },
            userLogout() {
                userLogout();
            },
            jumpUrl(navigationName, domainName, menuUrl) {
                if(navigationName !== '楼盘字典') {
                    // 跳转
                    window.location.href = domainName+menuUrl
                } else {
                    // 跳转
                    window.location.href = menuUrl
                }
            },
            remoteEstateMethod(queryString, cb) {
                if (queryString !== '') {
                    let datas = {
                        estateName: queryString.trim(),
                        pageIndex: 1,
                        pageSize: 20,
                        isBigEstate:true
                    }
                    // 发ajax请求，用以获取数据
                    const url = '/estatemanage/searchEstate';
                    axios.post(url, datas).then(
                        response => {
                            const data = response.data;
                            if (data.resultNo == 0) {
                                this.estateOptions = data.result.list;
                                let results = this.estateOptions.filter(item=>{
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
                        response => { alert('请求失败') },
                    );
                } else {
                    this.estateOptions = [];
                    cb([]);
                }
            }
        },
    })

</script>


</html>