<%@ page language="java" contentType="text/html; charset=UTF-8" pageEncoding="UTF-8" %>
<!DOCTYPE html>
<html lang="en">
<head>
    <jsp:include page="../../include/headNew.jsp"/>
    <jsp:include page="../../include/common.jsp"/>
    <jsp:include page="../../include/estateframe/village/search.jsp"/>
    <link rel="stylesheet" type="text/css" href="/static/css/estateframe/village/search.css" />
    <script type="text/javascript" src="/static/js/estateframe/village/search.js"></script>

</head>
<body>
<%--<jsp:include page="../include/topNew.jsp"/>--%>
<div id="estateFrame">
    <el-container>
        <jsp:include page="../../include/header.jsp"/>
        <el-container>
            <jsp:include page="../../include/aside.jsp"/>
            <el-container>
                <div class="layui-body layui-form" style="left: 0px">


                    <div class="font-one">选择房源</div>
                    <!-- 各种表单选择框 -->
                    <div class="main-top">
                        <div class="layui-inline">
                            楼盘名称：
                        </div>
                        <div class="layui-inline selects-div">
                            <input type="text"  placeholder="楼盘名称"  placeholder="" id="name" class="layui-input input-height" />
                        </div>

                        <!-- 2个按钮 -->
                        <div class="layui-inline">
                            <input type="button" class="search-middle" id="btnSearch"  value="搜索"/>
                        </div>
                    </div>

                    <!-- 下方表格 -->
                    <div class="main-bottom">

                        <table class="layui-table" lay-even="" lay-skin="nob">
                            <thead>
                            <tr>
                                <th>磐石小区id</th>
                                <th>磐石小区名称</th>
                                <th>小区地址</th>
                                <th>主商圈名称</th>
                                <th>主商圈区域名称</th>
                            </tr>
                            </thead>
                            <tbody id="tdVillage">
                            </tbody>
                        </table>
                    </div>
                    <!-- 分页 -->
<%--                    <div class="laypage">
                        <div id="page">

                        </div>
                    </div>--%>

                </div>
            </el-container>
        </el-container>
    </el-container>
</div>

</body>


<jsp:include page="../../include/vue.jsp">
    <jsp:param  name="el" value="estateFrame"/>
    <jsp:param  name="pickedIndex" value="2"/>
</jsp:include>

</html>