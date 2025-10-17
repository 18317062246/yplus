<%@ page language="java" contentType="text/html; charset=UTF-8" pageEncoding="UTF-8" %>
<!DOCTYPE html>
<html lang="en">
<head>
    <jsp:include page="../include/headNew.jsp"/>
    <jsp:include page="../include/common.jsp"/>
    <jsp:include page="../include/bigestate/manageedit.jsp"/>
    <link rel="stylesheet" type="text/css" href="/static/css/bigestate/manageedit.css"/>
    <script type="text/javascript" src="/static/js/bigestate/manageedit.js"></script>

</head>
<body>
<div id="bigEstateEdit">
    <el-container>
        <jsp:include page="../include/header.jsp"/>
        <el-container>
            <jsp:include page="../include/aside.jsp"/>
            <el-container>
                <div class="divBody">

                    <div id="font-one">${Title}</div>
                    <form class="layui-form" action="">
                        <!-- 新增&编辑部分 -->
                        <div class="main-content">
                            <span class="bigEstateTitle">大盘信息</span>
                            <hr>

                            <div class="layui-field-box">
                                <div class="layui-form block" action="">
                                    <div class="layui-inline">
                                        <div class="flexStyle"><p id="lableTop" >大盘名称：</p><p id="lableTop" class="required-fields">（必填）</p></div>
                                            <input type="text" name="estateName" id="estateName" placeholder="" lay-verify="required"
                                                   class="layui-input block-input"/>
                                    </div>
                                    <div class="layui-inline estateAliasHtml">
                                            <p id="lableTop">楼盘别名：</p>
                                            <div class="plusLeft">
                                            <input type="text" name="estateAlias"   placeholder=""
                                                   class="estateAlias layui-input block-input"/>
                                            </div>
                                            <div class="plus" onclick="plusEstateAlias();" >+</div>
                                    </div>

                                    <div class="layui-inline urbanRow">
                                        <div class="flexStyle widthLeft">
                                            <p id="lableTop">城市：</p><p id="lableTop" class="required-fields">（必填）</p>
                                        </div>
                                        <select class="selects" value="${cityValue}" name="cityID" id="cityID" lay-verify="required"
                                                lay-filter="cityID">
                                            <option value="">城市</option>
                                        </select>
                                        <div class="flexStyle widthRight" >
                                            <p id="lableTop-two">宗地号：</p>
                                        </div>
                                        <input type="text" name="landNumber" id="landNumber" placeholder=""
                                               class="layui-input block-input"/>
                                    </div>
                                    <div class="layui-inline urbanRow">
                                        <div class="flexStyle widthLeft" >
                                        <p id="lableTop" >行政区：</p><p id="lableTop" class="required-fields">（必填）</p>
                                        </div>
                                        <select class="selects" name="districtID" id="districtID" lay-verify="required"
                                                lay-filter="districtID">
                                            <option value="">行政区</option>
                                        </select>
                                        <div class="flexStyle widthRight" >
                                        <p id="lableTop-two" >板块：</p><p id="lableTop" class="required-fields">（必填）</p>
                                        </div>
                                        <select class="selects" name="gscopeID" id="gscopeID" lay-verify="required"
                                                lay-filter="gscopeID">
                                            <option value="">板块</option>
                                        </select>

                                    </div>
                                    <div class="layui-inline urbanRow">
                                        <div class="flexStyle widthLeft" >
                                        <p id="lableTop" >住宅战区：</p><p id="lableTop" class="required-fields">（必填）</p>
                                        </div>
                                        <select class="selects" name="webDistrictID" id="webDistrictID" lay-verify="required"
                                                 lay-filter="webDistrictID">
                                            <option value="">住宅战区</option>
                                        </select>
                                        <div class="flexStyle widthRight" >
                                        <p id="lableTop-two" >住宅片区：</p><p id="lableTop" class="required-fields">（必填）</p>
                                        </div>
                                        <select class="selects" name="zoneID" id="zoneID" lay-verify="required"
                                                lay-filter="zoneID">
                                            <option value="">住宅片区</option>
                                        </select>
                                    </div>
                                    <div class="layui-inline urbanRow">
                                        <div class="flexStyle widthLeft" >
                                            <p id="lableTop" >商铺战区：</p><p id="lableTop" class="required-fields">（必填）</p>
                                        </div>
                                        <select class="selects" name="shopDistrictID" id="shopDistrictID" lay-verify="required"
                                                lay-filter="shopDistrictID">
                                            <option value="">商铺战区</option>
                                        </select>
                                        <div class="flexStyle widthRight" >
                                            <p id="lableTop-two" >商铺片区：</p><p id="lableTop" class="required-fields">（必填）</p>
                                        </div>
                                        <select class="selects" name="shopZoneID" id="shopZoneID" lay-verify="required"
                                                lay-filter="shopZoneID">
                                            <option value="">商铺片区</option>
                                        </select>
                                    </div>
                                    <div class="layui-inline urbanRow">
                                        <div class="flexStyle widthLeft" >
                                            <p id="lableTop" >写字楼战区：</p><p id="lableTop" class="required-fields">（必填）</p>
                                        </div>
                                        <select class="selects" name="officeDistrictID" id="officeDistrictID" lay-verify="required"
                                                lay-filter="officeDistrictID">
                                            <option value="">写字楼战区</option>
                                        </select>
                                        <div class="flexStyle widthRight" >
                                            <p id="lableTop-two" >写字楼片区：</p><p id="lableTop" class="required-fields">（必填）</p>
                                        </div>
                                        <select class="selects" name="officeZoneID" id="officeZoneID" lay-verify="required"
                                                lay-filter="officeZoneID">
                                            <option value="">写字楼片区</option>
                                        </select>
                                    </div>
                                </div>
                                <!-- 右侧的input框 -->
                                <div class="layui-form  marginLeft block" action="">
                                    <div class="layui-inline estateAddressHtml">
                                        <div class="flexStyle"><p id="lableTop">楼盘地址：</p><p id="lableTop" class="required-fields">（必填）</p></div>
                                        <div class="plusLeft">
                                        <input type="text" name="detailAddress" id="detailAddress" placeholder="" lay-verify="required"
                                                class="detailAddress layui-input block-input"/>
                                        </div>
                                        <div class="plus" onclick="plusEstateAddress();" >+</div>
                                    </div>
                                    <div class="layui-inline sumoEstateDiv">
                                        <p id="lableTop">关联楼盘：</p>
<%--                                        <select lay-ignore multiple="multiple" placeholder="请选择" class="estateSumo">
                                        </select>--%>
                                        <div class="marginTop6">
                                            <select lay-ignore class="estateSumo2" name="estateSumo2" multiple="multiple">
                                            </select>
                                        </div>
                                    </div>

<%--                                    <div class="layui-inline">
                                        <p id="lableTop">宗地号：</p>
                                        <input type="text" name="landNumber" id="landNumber" placeholder=""
                                               class="layui-input block-input"/>
                                    </div>--%>


                                    <div class="layui-inline urbanRow">
                                        <div class="flexStyle">
                                        <p id="lableTop">竣工年代：</p>
                                        <p id="lableTop" class="required-fields" >（必填）</p>
                                        </div>
                                        <input type="text" name="completeYear" id="completeYear" placeholder="" lay-verify="required"
                                                class="layui-input  block-input"/>
                                    </div>
                                    <div class="layui-inline urbanRow">
                                        <div class="flexStyle">
                                            <p id="lableTop">物业用途：</p>
                                            <p id="lableTop" class="required-fields">（必填）</p>
                                        </div>
                                        <select lay-ignore cname="物业用途" multiple="multiple" placeholder="请选择" class="propertyUsage">
                                        </select>
                                    </div>
                                </div>

                            </div>
                            <div class="saveBtnLarge hdcestate-bigmanageradd hdcestate-bigmanageredit" name="manageEdit" id="manageEdit" lay-submit lay-filter="manageEdit">保存</div>


                        </div>
                        <!-- <div class="saveBtn">
                           保存
                        </div> -->
                    </form>
                </div>
            </el-container>
        </el-container>
    </el-container>
</div>
</body>

<jsp:include page="../include/vue.jsp">
    <jsp:param  name="el" value="bigEstateEdit"/>
    <jsp:param  name="pickedIndex" value="0"/>
</jsp:include>

</html>