<%@ page language="java" contentType="text/html; charset=UTF-8" pageEncoding="UTF-8"%>
<script type="text/x-jquery-tmpl" id="tdEstateFrameInfoTmpl" length="19">
            <tr>
                <td><a target="_blank" class="edit" href="edit?estateID={{= estateID}}">{{= estateName}}</a></td>
<%--                <td>{{= cityName}}</td>--%>
<%--                    <td>{{= districtName}}</td>
                    <td>{{= gscopeName}}</td>--%>
                    <td>{{= certName}}</td>
                    <td>{{= marketLevel}}</td>
                    <td><a  class='edit' target=”_blank” href="/hdc/bigestate/manage/edit?estateID={{= parentEstateID}}">{{= parentEstateName}}</a></td>
                    <td><a  class='edit' target=”_blank” href="/hdc/estatemanage/estatedetail?estateId={{= estateID}}&isImage=0">查看</a></td>
                    <td>{{if districtName!='无'&&districtName!=''&&districtName!=null}}{{= districtName}}/{{= gscopeName}}{{/if}}</td>
                    <td><jsp:include page="${cityShortEname}/managelist/part1.jsp"/>
                    </td>

<%--                    <td>{{= businessDistrictName}}</td>
                    <td>{{= businessZoneName}}</td>--%>

<%--                    <td>{{= shopDistrictName}}</td>
                    <td>{{= shopZoneName}}</td>--%>
<%--                    <td>{{= officeDistrictName}}</td>
                    <td>{{= officeZoneName}}</td>--%>
                <td>{{= detailAddress}}</td>
                <td>{{= propertyUsage}}</td>
                <td><a  class='edit' target=”_blank” href="/hdc/building/manage/list?estateID={{= estateID}}">{{= buildingNum}}</a></td>
<%--                <td>{{= roomNum}}</td>--%>
                <td>{{= isLock}}</td>
                <td>{{= imgNum}}/{{= houseTypeImgNum}}</td>
                <td>{{= completeYear}}</td>
                <td>{{= createTime}}</td>
                <td  class="nowarp">
<%--                    <div><a target="_blank" class="edit" href="edit?estateID={{= estateID}}">编辑</a></div>--%>
                    <div><a target="_blank" class="edit" estateID="{{= estateID}}" gscopeID="{{= gscopeID}}" businessDistrictID="{{= businessDistrictID}}" districtID="{{= districtID}}" onclick="transfer(this)">转移区域</a></div>
                    <div onclick="deleteEstateFrame(this)" estateID="{{= estateID}}" class="edit">删除</div>
                    <div><a target="_blank" class="edit" estateID="{{= estateID}}" gscopeID="{{= gscopeID}}" businessDistrictID="{{= businessDistrictID}}" districtID="{{= districtID}}" onclick="transferImage(this)">转移图库</a></div>
                </td>
            </tr>
</script>

<!-- 转移区域 -->
<script type="text/x-jquery-tmpl" class="transferHtml">
                            <form class="layui-form layui-form-pane" action="" class="transferHtmlForm">
                                <div class="transferTop">
                                    <div class="flexStyle smallTop">选中的楼盘转移到</div>
                                    <div class="flexStyle smallTop">
                                        <p class="pSize smallRight">请选择</p>
                                        <div class="layui-inline selects-div-slarge"  >
                                            <select class="selects" name="selectSingleGscope" id="selectSingleGscope" lay-verify="required" lay-filter="selectSingleGscope">
                                                <option value="">板块</option>
                                            </select>
                                        </div>
                                    </div>
                                    <div class="smallTop required-fields">
                                        注意：只能够在所属的当前行政区下变更
                                    </div>
                                </div>
                                <div  class="transferDown">
                                    <div id="closeBtn" class="cancelAdd">取消</div>
                                    <div id="saveBtn"  class="submitAdd" name="saveBtn"  lay-submit lay-filter="saveBtn" >保存</div>
                                </div>
                            </form>
</script>


<!-- 转移图库 -->
<script type="text/x-jquery-tmpl" class="transferImageHtml">
                            <form class="layui-form layui-form-pane transferHtmlForm" action="" >
                            <div class="transferFlex" >
                                    <div class="transferDivFlex">图片库选取：</div>
                                    <div class="transferDivFlex">
                                        <input id="xqImage" name="xqImage" type="checkbox" name="" title="小区图" lay-skin="primary" >
                                        <input id="dsImage" name="dsImage" type="checkbox" name="" title="大厦图" lay-skin="primary" >
                                        <input id="hxImage" name="hxImage" type="checkbox" name="" title="户型图" lay-skin="primary" >
                                        <input id="pmImage" name="pmImage" type="checkbox" name="" title="平面图" lay-skin="primary" >
                                    </div>
                                </div>
                                <div class="transferFlex" >
                                    <div class="transferDivFlex">转移图片库至：</div>
                                    <div class="transferDivFlex">
                                        <div class="layui-inline selects-div-superlarge">

                                            <select lay-ignore cname="楼盘" class="estateSumo2" id="estateSumo2" name="state" >
                                                <option></option>
                                            </select>
                                        </div>
                                    </div>
                                </div>
                                <div  class="transferDown">
                                    <div id="closeBtn" class="cancelAdd">取消</div>
                                    <div id="saveBtn"  class="submitAdd" name="saveBtn"  lay-submit lay-filter="saveBtn" >保存</div>
                                </div>
                            </form>
</script>