<%@ page language="java" contentType="text/html; charset=UTF-8" pageEncoding="UTF-8" %>
<%@ taglib prefix="c" uri="http://java.sun.com/jsp/jstl/core" %>
<!DOCTYPE html>
<html lang="en">
<head>
    <jsp:include page="../include/headNew.jsp"/>
    <jsp:include page="../include/common.jsp"/>
    <jsp:include page="../include/estateframe/managelist.jsp"/>
    <link rel="stylesheet" type="text/css" href="/static/css/estateframe/managelist.css" />
    <script type="text/javascript" src="/static/js/estateframe/managelist.js"></script>

</head>
<body>
<div id="estateFrame">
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


                    <div class="font-one">楼盘框架</div>
                    <!-- 各种表单选择框 -->
                    <div class="main-top">
                        <div class="layui-inline selects-div-middle">
                            <select class="selects" value="${cityValue}"  name="selectCity" id="selectCity"  lay-verify="" lay-filter="selectCity">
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

                        <jsp:include page="${cityShortEname}/managelist/part1.jsp"/>


<%--                        <div class="layui-inline selects-div-middle"  >
                            <select class="selects" name="selectLockType" id="selectLockType" lay-verify="" lay-filter="selectLockType">
                                <option value="estateLock">楼盘锁定</option>
                                <option value="houseTypeImgLock">户型图锁定</option>
                            </select>
                        </div>--%>
                        <div class="layui-inline selects-div-middlelarge"  >
                            <select class="selects" name="selectLock" id="selectLock" lay-verify="" lay-filter="selectLock">
                                <option value="">是否锁定</option>
                                <option value="1">楼盘锁定</option>
                                <option value="2">楼盘不锁定</option>
                                <option value="3">户型图锁定</option>
                                <option value="4">户型图不锁定</option>
                                <option value="5">小区图锁定</option>
                                <option value="6">小区图不锁定</option>
                            </select>
                        </div>
                        <div class="layui-inline selects-div-middle"  >
                            <select class="selects" name="selectMarketLevel" id="selectMarketLevel" lay-verify="" lay-filter="selectMarketLevel">
                                <option value="">全部类别</option>
                                <option value="2">一手</option>
                                <option value="3">二手</option>
                            </select>
                        </div>
                        <div class="layui-inline selects-div-large selectPropertyUsageDiv"  >
<%--                            <select class="selects" name="selectPropertyUsage" id="selectPropertyUsage" lay-verify="" lay-filter="selectPropertyUsage">
                                <option value="">物业用途</option>
                            </select>--%>
                            <select  lay-ignore multiple="multiple" class="" placeholder="物业用途" name="selectPropertyUsage" id="selectPropertyUsage"  >
                            </select>
                        </div>
                        <div class="layui-inline selects-div-middle"  >
                            <select class="selects" name="selectSearchStr" id="selectSearchStr" lay-verify="" lay-filter="selectSearchStr">
                                <option value="estateName">楼盘名称</option>
                                <option value="certName">楼盘产证名</option>
                                <option value="detailAddress">楼盘地址</option>
                                <option value="bigEstateName">大盘名称</option>
                                <option value="bigEstateAddress">大盘地址</option>
                            </select>
                        </div>
                        <div class="layui-inline">
                            <input style="display: none" type="text" placeholder="" id="communityName" class="layui-input input-height el-autocomplete" />

<%--                            <select lay-ignore class="communityName" id="communityName" name="communityName" >
                                <option>楼盘名称</option>
                            </select>--%>
                            <%--<input type="text"  placeholder="楼盘名称"  placeholder="" id="communityName" class="layui-input input-height" />--%>
                            <div id="communityNameDiv" class="el-autocompleteDiv" style="" >
                                <el-autocomplete style=""
                                                 v-model="estateName"
                                                 placeholder="请输入楼盘名称"
                                                 :fetch-suggestions="remoteEstateMethod"
                                                 :popper-class="el-autocomplete-suggestion"
                                                 :popper-append-to-body="false"
                                                 size="mini">
                                </el-autocomplete>
                            </div>
                            <div id="bigEstateNameDiv" class="el-autocompleteDiv" style=" display: none">
                                <el-autocomplete style=""
                                                 v-model="bigEstateName"
                                                 placeholder="请输入大盘名称"
                                                 :fetch-suggestions="remoteBigEstateMethod"
                                                 :popper-class="el-autocomplete-suggestion"
                                                 :popper-append-to-body="false"
                                                 size="mini">
                                </el-autocomplete>
                            </div>
                        </div>
                        <div class="layui-inline selects-div-large">
                            <select lay-ignore class="schoolName" id="schoolName" name="schoolName" >
                                <option></option>
                            </select>
                        </div>
                        <!-- 2个按钮 -->
                        <div class="layui-inline">
                            <input type="button" class="search-middle" id="btnSearch"  value="搜索"/>
                            <input type="button" class="reset" id="btnReset"  value="重置"/>
                        </div>
                    </div>

                    <!-- 下方表格 -->
                    <div class="main-bottom">
                        <div class="main-bottom-btns">
<%--                            <div id="import" class="search-middle">导入</div>
                            <div id="export" class="search-middle">导出</div>--%>
                            <%--                <a href="/estateframe/manage/edit"  target="_blank"><div  class="search-long">新增一手框架</div></a>--%>
                            <div id="addBtn" url="/hdc/estateframe/manage/edit" class="search-long">新增二手框架</div>
                        </div>
                        <div class="estateframeTableDiv">
                            <table class="layui-table estateframeTable" lay-even="" lay-skin="nob">
                                <thead>
                                <tr>
                                    <th style="width: 50px;">楼盘名称</th>
<%--                                    <th style="width: 25px;">城市</th>--%>
<%--                                    <th>行政区</th>
                                    <th>板块</th>--%>
                                    <th style="width: 50px;">楼盘产证名</th>
                                    <th style="width: 25px;">类别</th>
                                    <th style="width: 50px;">所属大盘</th>
                                    <th style="width: 50px;">楼盘管理页</th>
                                    <th style="width: 70px">行政区/板块</th>
                                    <th style="width: 200px;"><jsp:include page="${cityShortEname}/managelist/part2.jsp"/></th>
<%--                                    <th>住宅战区</th>
                                    <th>住宅片区</th>
                                    <th>商铺战区</th>
                                    <th>商铺片区</th>--%>
<%--                                    <th>写字楼战区</th>
                                    <th>写字楼片区</th>--%>
                                    <th style="width: 100px">楼盘地址</th>
                                    <th style="width: 50px">物业用途</th>
                                    <th style="width: 30px;">栋座数</th>
<%--                                    <th style="width: 40px;">房间数</th>--%>
                                    <th style="width: 25px">锁定</th>
                                    <th style="width: 40px">图片数</th>
                                    <th style="width: 50px">竣工年代</th>
                                    <th style="width: 60px">新增时间</th>
                                    <th style="width: 25px">操作</th>
                                </tr>
                                </thead>
                                <tbody id="tdEstateFrameInfo">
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
    <jsp:param  name="el" value="estateFrame"/>
    <jsp:param  name="pickedIndex" value="2"/>
</jsp:include>--%>

<script>
    let v= new Vue({
        el: '#estateFrame',
        data() {
            return {
                pickedIndex: 2,
                menus: [],
                estateOptions: [],
                estateName: '',
                bigEstateName:'',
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
                this.EstateMethod(queryString, cb,false)
            },
            remoteBigEstateMethod(queryString, cb) {
                this.EstateMethod(queryString, cb,true)
            },

            EstateMethod(queryString, cb,isBigEstate){
                console.log('queryString',queryString)
                if (!!queryString ) {
                    let datas = {
                        estateName: queryString.trim(),
                        pageIndex: 1,
                        pageSize: 20,
                        isBigEstate:isBigEstate
                    }
                    // 发ajax请求，用以获取数据
                    const url = '/estatemanage/searchEstate';
                    axios.post(url, datas).then(
                        response => {
                            const data = response.data;
                            if (data.resultNo === 0) {
                                console.log('111',data)
                                this.estateOptions = data.result.list;
                                let results = this.estateOptions.filter(item=>{
                                    item.value = item.estateName;
                                    return item
                                    /*                                    if (item.estateName.indexOf(queryString) > -1) {
                                                                            item.value = item.estateName;
                                                                            return item;
                                                                        }*/
                                });
                                console.log('222',results)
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