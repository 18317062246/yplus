<%@ page language="java" contentType="text/html; charset=UTF-8" pageEncoding="UTF-8"%>
<script type="text/x-jquery-tmpl" id="tdEstateFrameInfoTmpl" length="19">
            <tr>
                <td><a target="_blank" class="edit" href="edit?estateID={{= estateID}}">{{= estateName}}</a></td>
<%--                <td>{{= cityName}}</td>--%>
<%--                    <td>{{= districtName}}</td>
                    <td>{{= gscopeName}}</td>--%>
                    <td>{{= certName}}</td>
                    <td>{{if districtName!='无'&&districtName!=''&&districtName!=null}}{{= districtName}}/{{= gscopeName}}{{/if}}</td>
                    <td>{{if businessDistrictName!='无'&&businessDistrictName!=''&&businessDistrictName!=null}}住宅战区/住宅片区：{{= businessDistrictName}}/{{= businessZoneName}}{{/if}}<br>
                        {{if shopDistrictName!='无'&&shopDistrictName!=''&&shopDistrictName!=null}}商铺战区/商铺片区：{{= shopDistrictName}}/{{= shopZoneName}}<br>{{/if}}
                        {{if officeDistrictName!='无'&&officeDistrictName!=''&&officeDistrictName!=null}}写字楼战区/写字楼片区：{{= officeDistrictName}}/{{= officeZoneName}}{{/if}}
                    </td>

<%--                    <td>{{= businessDistrictName}}</td>
                    <td>{{= businessZoneName}}</td>--%>

<%--                    <td>{{= shopDistrictName}}</td>
                    <td>{{= shopZoneName}}</td>--%>
<%--                    <td>{{= officeDistrictName}}</td>
                    <td>{{= officeZoneName}}</td>--%>
                <td>{{= detailAddress}}</td>
                <td>{{= propertyUsage}}</td>
                <td>{{= isMainEstate}}</td>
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