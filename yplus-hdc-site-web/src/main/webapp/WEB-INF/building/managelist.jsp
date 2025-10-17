<%@ page language="java" contentType="text/html; charset=UTF-8" pageEncoding="UTF-8" %>

<!DOCTYPE html>
<html lang="en">
<head>
    <jsp:include page="../include/headNew.jsp"/>
    <jsp:include page="../include/common.jsp"/>
    <jsp:include page="../include/building/managelist.jsp"/>
    <link rel="stylesheet" type="text/css" href="/static/css/building/managelist.css"/>
    <script type="text/javascript" src="/static/js/building/managelist.js"></script>


</head>
<body>
<div id="building">
    <el-container>
        <jsp:include page="../include/header.jsp"/>
        <el-container>
            <jsp:include page="../include/aside.jsp"/>
            <el-container>
                <div class="bodyDiv" >
                    <div class="BuildingP">
                        <div id="font-one">栋座</div>
                    </div>
                    <div class="main-top-single">
                        <div class="main-title">
                            <p>
                            <div id="estateName" class="font-one-single"></div>
                            </p>
                            <p>
                            <div class="font-two">楼盘产证名：<span id="estateFrameDetailCertName"></span></div>
                            </p>
                        </div>

                        <div class="title">
                            <div class="one-font">
                                <span>战区：<span id="districtName"></span></span>
                                <span class="loupanNo">片区：<span id="zoneName"></span></span>
                                <span class="loupanNo">楼盘编号：<span id="estateCode"></span></span>
                            </div>
                        </div>
                    </div>

                    <!-- 内容框卡片部分 -->
                    <div class="main-middle layui-form">
                        <div class="main-bottom-btns">

                            <form class="layui-form" action="">
                                <div class="main-bottom-btns-add addBuilding">新增栋座</div>
                            </form>

                            <div  class="batchEditBuilding divButton-middle">批量编辑</div>
                            <div id="batchLockBuilding" >批量锁定</div>
                            <div id="batchUnLockBuilding" >批量解锁</div>
                            <div id="transferEstateBuilding" onclick="transferbuilding(this)">转移</div>
                            <div id="mergeEstateBuilding" onclick="mergebuilding(this)">合并</div>
                            <div id="delEstateBuilding" class="deleteBuilding">删除</div>
                        </div>

                        <!-- 列表部分 -->
                        <div class="tableList">
                            <table class="layui-table" lay-even lay-skin="nob">
                                <colgroup>
                                    <col width="10">
                                    <col width="130">
                                    <col>
                                </colgroup>
                                <thead>
                                <tr>
                                    <th class="checkFirst">
                                        <input type="checkbox" name="" class="cbxChooseAllEstateFrameBuilding" lay-skin="primary"
                                               lay-filter="cbxChooseAllEstateFrameBuilding">
                                    </th>
                                    <th>栋座名称</th>
                                    <th>栋座产证名</th>
                                    <th>物业用途</th>
                                    <th>栋座类型</th>
<%--                                    <th>划盘用途</th>--%>
                                    <th>起始层</th>
                                    <th>总层数</th>
                                    <th>梯/户</th>
                                    <%--<th>竣工年代</th>--%>
                                    <th>楼梯类型</th>
                                    <th>禁增</th>
                                    <th>禁删</th>
                                    <th>房间</th>
                                </tr>
                                </thead>
                                <tbody id="tdEstateFrameBuildingInfo">

                                </tbody>
                            </table>
                        </div>
                        <!-- 分页 -->
                        <div class="laypage">
                            <div id="page">

                            </div>
                        </div>

                        <div id="test"></div>


                    </div>



                </div>
            </el-container>
        </el-container>
    </el-container>
</div>


</body>


<jsp:include page="../include/vue.jsp">
    <jsp:param  name="el" value="building"/>
    <jsp:param  name="pickedIndex" value="0"/>
</jsp:include>
</html>