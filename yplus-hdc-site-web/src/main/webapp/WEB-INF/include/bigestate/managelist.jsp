<%@ page language="java" contentType="text/html; charset=UTF-8" pageEncoding="UTF-8"%>
<script type="text/x-jquery-tmpl" id="tdCommunityInfoTmpl" length="18">

                <tr>
                    <td class="checkFirst">
                        <input type="checkbox" level='1'  {{= checked}}  name="cbxChoose" lay-skin="primary" estateid="{{= estateID}}" class="cbxChoose" " lay-filter="cbxChoose">
<%--                        <div class="layui-unselect layui-form-checkbox"   lay-skin="primary">
                            <i class="layui-icon layui-icon-ok"></i>
                        </div>--%>
                    </td>
                    <td><a target="_blank" class='edit hdcestate-bigmanageredit' href="edit?estateID={{= estateID}}">{{= estateName}}</a></td>
                    <td>{{= cityName}}</td>
                    <%--<td>{{= districtName}}</td>
                    <td>{{= gscopeName}}</td>
                    <td>{{= businessDistrictName}}</td>
                    <td>{{= businessZoneName}}</td>

                    <td>{{= shopDistrictName}}</td>
                    <td>{{= shopZoneName}}</td>
                    <td>{{= officeDistrictName}}</td>
                    <td>{{= officeZoneName}}</td>--%>

                    <td>{{if districtName!='无'&&districtName!=''&&districtName!=null}}{{= districtName}}/{{= gscopeName}}{{/if}}</td>
                    <td>{{if businessDistrictName!='无'&&businessDistrictName!=''&&businessDistrictName!=null}}住宅战区/住宅片区：{{= businessDistrictName}}/{{= businessZoneName}}{{/if}}<br>
                        {{if shopDistrictName!='无'&&shopDistrictName!=''&&shopDistrictName!=null}}商铺战区/商铺片区：{{= shopDistrictName}}/{{= shopZoneName}}<br>{{/if}}
                        {{if officeDistrictName!='无'&&officeDistrictName!=''&&officeDistrictName!=null}}写字楼战区/写字楼片区：{{= officeDistrictName}}/{{= officeZoneName}}{{/if}}
                    </td>

                    <td>{{= detailAddress}}</td>
                    <td><a class='edit navhdcestateframe' target="_blank" href="/hdc/estateframe/manage/list?estateID={{= estateID}}">{{= estateNum}}</a></td>
                    <td>{{= buildingNum}}</td>
                    <td>{{= houseNum}}</td>
                    <td>{{= createTime}}</td>
                    <td>{{= updateTime}}</td>
                    <td>{{= updateUserName}}</td>
<%--                    <td  class="nowarp">
                        <div><a target="_blank" class='edit' href="edit?estateID={{= estateID}}">编辑</a></div>
                    </td>--%>
                </tr>
    </script>