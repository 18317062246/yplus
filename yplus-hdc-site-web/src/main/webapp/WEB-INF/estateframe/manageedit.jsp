<%@ page language="java" contentType="text/html; charset=UTF-8" pageEncoding="UTF-8" %>
<!DOCTYPE html>
<html lang="en">
<head>
    <jsp:include page="../include/headNew.jsp"/>
    <jsp:include page="../include/common.jsp"/>
    <jsp:include page="../include/estateframe/manageedit.jsp"/>
    <link rel="stylesheet" type="text/css" href="/static/css/estateframe/manageedit.css"/>
    <script type="text/javascript" src="/static/js/estateframe/manageedit.js"></script>

</head>
<body>
<div id="estateframeEdit">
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
                            <span class="chapter">楼盘信息</span>
                            <hr>
                            <div class="layui-field-box">
                                <div class="layui-form block">
                                    <div class="layui-inline">
                                        <div class="flexStyle"><p class="lableTop">楼盘名称：</p><p class="lableTop required-fields">（必填）</p></div>
                                        <input id="estateName" lay-verify="required"  name="estateName" type="text" placeholder=""
                                               class="layui-input block-input"/>
                                    </div>
                                    <div class="layui-inline">
                                        <div class="flexStyle"><p class="lableTop">官网名称：</p><p class="lableTop required-fields" >（必填）</p></div>
                                        <input id="webEstateName" name="webEstateName" type="text" placeholder="" lay-verify="required"
                                               class="layui-input block-input"/>
                                    </div>
                                    <div class="layui-inline sumoDetailAddressDiv">
                                        <div class="flexStyle"><p class="lableTop">详细地址：</p><p class="lableTop required-fields">（必填）</p></div>
<%--                                        <input id="detailAddress" name="detailAddress" type="text" placeholder="" lay-verify="required"
                                               class="layui-input block-input"/>--%>
                                        <div class="selectMargin">
<%--                                        <select lay-ignore class="detailAddress" id="detailAddress" name="detailAddress" >
                                            <option></option>
                                        </select>--%>
                                            <el-autocomplete style=""
                                                             v-model="detailAddress"
                                                             placeholder="请输入详细地址"
                                                             :fetch-suggestions="remoteDetailAddressMethod"
                                                             size="mini"
                                                             lay-verify="required"
                                                             class="detailAddress" id="detailAddress" name="detailAddress">
                                            </el-autocomplete>
                                        </div>
                                    </div>
<%--                                    <div class="layui-inline sumoDiv">
                                        <p class="lableTop">大盘：</p>
&lt;%&ndash;                                        <select class="selects" name="parentEstateID" lay-verify="required"   id="parentEstateID" lay-verify=""
                                                lay-filter="parentEstateID">
                                            <option value="">大盘</option>
                                        </select>&ndash;%&gt;
                                        <select lay-ignore multiple="multiple" placeholder="请选择" class="estateSumo">
                                        </select>
                                    </div>--%>
                                    <div class="selectStyle">
                                        <div class="layui-inline marginRight">
                                            <div class="flexStyle"><p class="lableTop">城市：</p><p class="lableTop required-fields">（必填）</p></div>
                                            <select class="selects" value="${cityValue}" name="cityID" id="cityID" lay-verify="required"  lay-filter="cityID">
                                                <option value="">城市</option>
                                            </select>

                                            <div class="flexStyle"><p class="lableTop">行政区：</p><p class="lableTop required-fields">（必填）</p></div>
                                            <select class="selects" name="districtID" lay-verify="required"   id="districtID"
                                                    lay-filter="districtID">
                                                <option value="">行政区</option>
                                            </select>
                                            <div class="flexStyle"><p class="lableTop">住宅战区：</p><p class="lableTop required-fields">（必填）</p></div>
                                            <select class="selects" name="webDistrictID" lay-verify="required"   id="webDistrictID"
                                                    lay-filter="webDistrictID">
                                                <option value="">住宅战区</option>
                                            </select>
<%--                                            <div style="visibility: hidden"><p class="lableTop">占位</p></div>
                                            <div style="visibility: hidden"><select class="selects" ><option value="">占位</option></select></div>--%>
                                            <div class="flexStyle"><p class="lableTop">商铺战区：</p><p class="lableTop required-fields">（必填）</p></div>
                                            <select class="selects" name="shopDistrictID" lay-verify="required"   id="shopDistrictID"
                                                    lay-filter="shopDistrictID">
                                                <option value="">商铺战区</option>
                                            </select>
                                            <div class="flexStyle"><p class="lableTop">写字楼战区：</p><p class="lableTop required-fields">（必填）</p></div>
                                            <select class="selects" name="officeDistrictID" lay-verify="required"   id="officeDistrictID"
                                                    lay-filter="officeDistrictID">
                                                <option value="">写字楼战区</option>
                                            </select>
                                        </div>

                                        <div class="layui-inline marginRight">
<%--                                            <p class="lableTop" style="visibility: hidden">占位：</p>
                                            <input id="" name="" style="visibility: hidden" type="text" placeholder=""
                                                   class="layui-input block-input"/>--%>
                                            <p class="lableTop">宗地号：</p>
                                            <input id="landNumber" name="landNumber" type="text" placeholder=""
                                                   class="layui-input block-input"/>

                                            <div class="flexStyle"><p class="lableTop">板块：</p><p class="lableTop required-fields">（必填）</p></div>
                                            <select class="selects" name="gscopeID" id="gscopeID" lay-verify="required"   lay-filter="gscopeID">
                                                <option value="">板块</option>
                                            </select>

                                            <div class="flexStyle"><p class="lableTop">住宅片区：</p><p class="lableTop required-fields">（必填）</p></div>
                                            <select class="selects" name="zoneID" id="zoneID" lay-verify="required"    lay-filter="zoneID">
                                                <option value="">住宅片区</option>
                                            </select>
<%--                                            <div class="flexStyle"><p class="lableTop">房源类型：</p><p class="lableTop required-fields">（必填）</p></div>
                                            <select class="selects" name="districtType" id="districtType" lay-verify="required"    lay-filter="districtType">
                                                <option value="">房源类型</option>
                                            </select>--%>

                                            <div class="flexStyle"><p class="lableTop">商铺片区：</p><p class="lableTop required-fields">（必填）</p></div>
                                            <select class="selects" name="shopZoneID" id="shopZoneID"   lay-verify="required"  lay-filter="shopZoneID">
                                                <option value="">商铺片区</option>
                                            </select>
                                            <div class="flexStyle"><p class="lableTop">写字楼片区：</p><p class="lableTop required-fields">（必填）</p></div>
                                            <select class="selects" name="officeZoneID" id="officeZoneID"  lay-verify="required"   lay-filter="officeZoneID">
                                                <option value="">写字楼片区</option>
                                            </select>

                                        </div>



                                    </div>
                                </div>
                                <!-- 右侧的input框 -->
                                <div class="layui-form  marginLeft block">
                                    <div class="layui-inline">
                                        <p class="lableTop">楼盘产证名：</p>
                                        <input id="certName" name="certName" type="text" placeholder=""
                                               class="layui-input block-input"/>
                                    </div>
                                    <div class="layui-inline estateAliasHtml">
                                        <p class="lableTop">楼盘别名：</p>
                                        <div class="plusLeft">
                                        <input   name="estateAlias" type="text" placeholder=""
                                               class="layui-input block-input estateAlias"/>
                                        </div>
                                        <div class="plus" onclick="plusEstateAlias();" >+</div>
                                    </div>
                                    <div class="layui-inline sumoBigEstateDiv">
                                        <p class="lableTop">大盘：</p>
<%--                                        <select lay-ignore multiple="multiple" placeholder="请选择" class="estateSumo">
                                        </select>--%>
                                        <div class="selectMargin">
                                        <select lay-ignore class="estateSumo2" id="estateSumo2" name="estateSumo2" >
                                            <option></option>
                                        </select>
                                        </div>
                                    </div>


                                    <div class="selectStyle-two inputMarginTop">
                                        <div class="layui-inline marginRight sumoPropertyUsageDiv">
                                            <div class="flexStyle">
                                            <p class="lableTop">物业用途：</p><p class="lableTop required-fields">（必填）</p>
                                            </div>
                                            <select lay-ignore multiple="multiple" cname="物业用途"   placeholder="请选择" class=" propertyUsage">
                                            </select>
                                            <div class="flexStyle">
                                            <p class="lableTop">房号规则：</p><p class="lableTop required-fields">（必填）</p>
                                            </div>
                                            <div class="selects-div-large">
                                            <select class="selects" name="roomNoRule" lay-verify="required"  id="roomNoRule" lay-verify=""
                                                    lay-filter="roomNoRule">
                                                <option value="">房号规则</option>
                                            </select>
                                            </div>
                                            <div class="flexStyle">
                                                <p class="lableTop">竣工年代：</p>
                                            </div>
                                            <input type="text" name="completeYear" id="completeYear" placeholder=""
                                                   class="layui-input  block-input"/>
                                        </div>

                                        <div class="layui-inline marginRight">

                                            <p class="lableTop">指导均价：</p>
                                            <input id="avgPrice" name="avgPrice" type="text" placeholder=""
                                                   class="layui-input block-input"/>
                                            <p class="square">元/平</p>

<%--                                            <p class="lableTop">行家对应楼盘：</p>
                                            <input type="text" id="estateExpert" name="estateExpert" placeholder=""
                                                   class="layui-input block-input"/>--%>

                                            <p class="lableTop" style="">已出房产证：</p>
                                            <select class="selects" name="isCertificate" lay-verify="required"  id="isCertificate" lay-verify=""
                                                    lay-filter="isCertificate">
                                                <option selected value="true">是</option>
                                                <option value="false">否</option>
                                            </select>


                                            <div class="flexStyle">
                                            <p class="lableTop">物业类型：</p><p class="lableTop required-fields">（必填）</p>
                                            </div>
                                            <select class="selects" name="floorHeightType" lay-verify="required"  id="floorHeightType" lay-verify=""
                                                    lay-filter="floorHeightType">
                                                <option value="">物业类型</option>
                                            </select>
                                        </div>

                                        <div class="layui-inline">

                                            <p class="lableTop" style="visibility: hidden">占位：</p>
                                            <input style="visibility: hidden"  type="text" class="layui-input block-input"/>

                                            <p class="lableTop" style="visibility: hidden">占位：</p>
                                            <input type="text" style="visibility: hidden" class="layui-input block-input"/>
                                            <div class="flexStyle" >
                                                <p class="lableTop">房源类型：</p><p id="districtTypeRequiredText" style="display: none" class="lableTop required-fields">（必填）</p>
                                            </div>
                                            <select class="selects" name="districtType" id="districtType"    lay-filter="districtType">
                                                <option value="">房源类型</option>
                                            </select>
                                        </div>
                                    </div>

                                    <div class="CheckBox">
                                        <div class="CheckBox-one">
                                            <input id="isLock" name="isLock"  type="checkbox" name="" title="清洗后锁定" lay-skin="primary">
                                        </div>

                                        <div class="CheckBox-two">
                                            <input id="isHouseTypeImgLock" name="isHouseTypeImgLock" type="checkbox" name="" title="户型图锁定" lay-skin="primary">
                                        </div>

                                        <div class="CheckBox-three">
                                            <input id="isEstateImgLock" name="isEstateImgLock" type="checkbox" name="" title="小区图锁定" lay-skin="primary">
                                        </div>
                                    </div>
                                    <div class="CheckBox">
                                        <div class="CheckBox-four">
                                            <input id="isOnlyRent" name="isOnlyRent" type="checkbox" name="" title="只租不售" lay-skin="primary">
                                        </div>
                                        <div class="CheckBox-five">
                                            <input id="showInWeb" name="showInWeb" type="checkbox" name="" title="官网显示" lay-skin="primary">
                                        </div>
                                        <div class="CheckBox-five">
                                            <input id="isMainEstate" name="isMainEstate" type="checkbox" name="" title="主营楼盘" lay-skin="primary">
                                        </div>

<%--                                        <div class="CheckBox-five">
                                            <input id="cbx6" name="cbx6" type="checkbox" name="" title="禁止放盘" lay-skin="primary">
                                        </div>--%>
                                    </div>
                                </div>

                            </div>
                            <div class="saveBtnLarge" name="manageEdit" id="manageEdit" lay-submit lay-filter="manageEdit">保存</div>

                        </div>

<%--                        <div class="main-content-down">
                            <span>端口房源对应名称</span>
                            <a class="searchVillage" href="/hdc/estateframe/village/search" target="_blank">查询磐石小区</a>
                            <hr>
                            <div id="portConfigurationHtml" class="layui-inline marginLeftTop">
&lt;%&ndash;                                <div class="layui-inline marginRight">
                                    <p>新浪</p>
                                    <input id="sinaName" name="sinaName" type="text" placeholder="" class="layui-input inputWidth"/>
                                </div>
                                <div class="layui-inline marginRight">
                                    <p>搜房</p>
                                    <input id="sofangName" name="sofangName" type="text" placeholder="" class="layui-input inputWidth"/>
                                </div>
                                <div class="layui-inline marginRight">
                                    <p>安居客</p>
                                    <input id="anjukeName" name="anjukeName" type="text" placeholder="" class="layui-input inputWidth"/>
                                </div>&ndash;%&gt;
                            </div>
                            <div class="saveBtnLarge" name="manageEdit" id="manageEdit" lay-submit lay-filter="manageEdit">保存</div>
                        </div>--%>

                    </form>
                </div>
            </el-container>
        </el-container>
    </el-container>
</div>

</body>

<%--<jsp:include page="../include/vue.jsp">
    <jsp:param  name="el" value="estateframeEdit"/>
    <jsp:param  name="pickedIndex" value="0"/>
</jsp:include>--%>

<script>
    let v= new Vue({
        el: '#estateframeEdit',
        data() {
            return {
                pickedIndex: 0,
                menus: [],
                detailAddress: '',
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
            remoteDetailAddressMethod(queryString, cb) {
                let results = [];

                if(gBigEstateDetailAddress!=null) {
                    $.each(gBigEstateDetailAddress.split(','), function (index, item) {
                        //if (item.indexOf(queryString) > -1  ) {
                            results.push({"value": item});
                        //}
                    });
                }
                console.log('123',results)
                cb(results);

            }
        },
    })

</script>
</html>