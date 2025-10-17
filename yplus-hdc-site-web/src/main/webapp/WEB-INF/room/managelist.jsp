<%@ page language="java" contentType="text/html; charset=UTF-8" pageEncoding="UTF-8" %>
<!DOCTYPE html>
<html lang="en">
<head>
    <jsp:include page="../include/headNew.jsp"/>
    <jsp:include page="../include/common.jsp"/>
    <jsp:include page="../include/room/managelist.jsp"/>
    <link rel="stylesheet" type="text/css" href="/static/css/room/managelist.css"/>
    <script type="text/javascript" src="/static/js/room/managelist.js"></script>

</head>
<body>
<div id="room">
    <el-container>
        <jsp:include page="../include/header.jsp"/>
        <el-container>
            <jsp:include page="../include/aside.jsp"/>
            <el-container>
                <div class="bodyDiv">

                        <div class="BuildingP">
                            <p>框架列表</p>
                        </div>
                        <div class="main-top-single">
                            <p class="main-top-one"><span id="districtName"></span> - <span id="gscopeName"></span> - <span id="estateName"></span> - <span id="buildingName"></span></p>
                            <p class="main-top-two" >共<span id="roomCount"></span>间房间</p>
                        </div>

                        <!-- 内容框卡片部分 -->
                        <div class="main-middle">
                            <div class="main-bottom-btns">

                                <form class="layui-form" action="">
                                    <div class="main-bottom-btns-add">批量编辑</div>
                                </form>
                                <form class="layui-form" action="">
                                    <div class="layoutPic">关联户型图</div>
                                </form>


                                <div class="layoutImgCancel" id="layoutImgCancel">取消户型图</div>
                            </div>

                            <div class="tableList layui-form tabelDiv">
                                <table class="layui-table tableRoom" lay-even lay-skin="nob">
                                    <colgroup>
                                        <col width="10">
                                        <col width="55">
                                        <col>
                                    </colgroup>
                                    <thead id="theadRoomList">

                                    </thead>
                                    <tbody id="tbodyRoomList">

                                    </tbody>
                                </table>
                            </div>
                        </div>



                    </div>
            </el-container>
        </el-container>
    </el-container>
</div>
</body>

<jsp:include page="../include/vue.jsp">
    <jsp:param  name="el" value="room"/>
    <jsp:param  name="pickedIndex" value="0"/>
</jsp:include>
</html>