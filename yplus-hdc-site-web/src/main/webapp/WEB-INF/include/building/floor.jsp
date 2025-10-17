<%@ page language="java" contentType="text/html; charset=UTF-8" pageEncoding="UTF-8" %>

<!-- 楼层列表 -->
<script type="text/x-jquery-tmpl" class="floorListHtml">
                            <form class="layui-form layui-form-pane floorListForm" action="" >
                                <div class="editBtns">
                                    <div class="batchAddFloor">批量新增楼层</div>
                                    <div class="addFloor">新增单个楼层</div>
                                    <div class="batchEditFloor">批量编辑</div>
                                    <div class="batchDeleteFloor" id="batchDeleteFloor">批量删除</div>
                                </div>

                                <div class="tableList">
                                    <table class="layui-table" lay-even="" lay-skin="nob" lay-size="sm">
                                        <thead>
                                        <tr>
                                            <th>
                                                <input type="checkbox" name="" id="cbxChooseAllBuildingFloor" class="cbxChooseAllBuildingFloor" lay-skin="primary" lay-filter="cbxChooseAllBuildingFloor">
                                            </th>
                                            <th>楼层</th>
                                            <th>物业用途</th>
                                            <th>划盘用途</th>
                                            <th>描述</th>
                                            <th>楼层字典</th>
                                            <th>禁止放盘</th>
                                            <th>只租不售</th>
                                            <th>房号规则</th>
                                            <th>操作</th>
                                        </tr>
                                        </thead>
                                        <tbody  id="tdBuildingFloorInfo">


                                        </tbody>

                                    </table>

                                </div>

                                <div class="popEditBtns">
                                    <div class="cancelAdd" >取消</div>
                                    <%--<div class="popSave">保存</div>--%>
                                </div>
                            </form>



                    </script>

<!-- 编辑楼层 -->
<script type="text/x-jquery-tmpl" class="editFloorHtml">
                            <form class="layui-form layui-form-pane editFloorForm" action="" >
                                    <div class="CheckBox" style="margin-left: -10px;">
                                        <div class="CheckBox-one">
                                            <input type="checkbox" id="noPublic" title="禁止放盘" name="noPublic" lay-filter="noPublic" lay-skin="primary"/>
                                        </div>

                                        <div class="CheckBox-two">
                                            <input type="checkbox" id="isOnlyRent" title="只租不售" name="isOnlyRent" lay-filter="isOnlyRent" lay-skin="primary" />
                                        </div>
                                    </div>
                                    <div>
                                            <div class="margintop-two">
                                                <div class='inlineblock-parent marginbottom-one'>
                                                    <p class="p-2-1">描述</p>
                                                    <p class="p-2-2">楼层字典</p>
                                                    <p class=" required-fields">（必填）</p>
                                                </div>
                                                <div class='inlineblock-parent'>
                                                    <input type="text"   class="layui-input input-2-1" id="floorDESC" name="floorDESC"/>
                                                    <div class="div-2-2">
                                                        <select lay-ignore cname="楼层字典" class="mappingFloor" id="mappingFloor" name="mappingFloor" >
                                                            <option></option>
                                                        </select>
                                                    </div>
                                                </div>
                                            </div>
                                            <div class="margintop-two">
                                                <div class="flexStyle marginbottom-one">
                                                    <p  class="">物业用途</p>
                                                    <p  class=" required-fields">（必填）</p>
                                                </div>
                                                <div class="bjlc">
                                                    <select class="" name="propertyUsage" lay-verify="required"  id="selectPropertyUsage"  lay-filter="selectPropertyUsage">
                                                            <option value="">物业用途</option>
                                                    </select>
                                                </div>
                                            </div>
                                            <div class="margintop-two">
                                                <div class="layui-inline inputWidth">
                                                    <p class='marginbottom-one'>层高</p>
                                                    <div class="inputBoxTwo">
                                                        <input type="text"   class="layui-input inputStyle inputLarge3" style="width: 258px !important;" id="floorHight" name="floorHight"/>
                                                        <p class="square-edit" >米</p>
                                                    </div>
                                                </div>
                                            </div>
                                            <div class="margintop-two">
                                                <div class="flexStyle">
                                                    <p class="marginbottom-one">房号规则</p>
                                                    <p class="required-fields">（必填）</p>
                                                </div>
                                                <div class="bjlc">
                                                    <select class="" name="roomNoRule" lay-verify="required"   id="roomNoRule"
                                                            lay-filter="roomNoRule">
                                                        <option value="">房号规则</option>
                                                    </select>
                                                </div>
                                            </div>

                                            <div class="margintop-two">
                                                <div class="flexStyle">
                                                    <p class="marginbottom-one">划盘用途</p>
                                                    <p class="required-fields">（必填）</p>
                                                </div>
                                                <div class="bjlc">
                                                    <select class="selects" name="estateBusinessType" id="selectEstateBusinessType" lay-verify="required"  lay-filter="selectEstateBusinessType">
                                                        <option value="">划盘用途</option>
                                                    </select>
                                                </div>
                                            </div>
                                    </div>
                                    <div class="tableEditTwoBtn" >
                                        <div id="cancel" class="cancelAdd">取消</div>
                                        <div  name="editBuildingFloorDetail" id="editBuildingFloorDetail" class="submitAdd" lay-submit lay-filter="editBuildingFloorDetail">保存</div>
                                    </div>
                            </form>



                    </script>


<!-- 批量编辑楼层 -->
<script type="text/x-jquery-tmpl" class="batchEditFloorHtml">
                            <form class="layui-form layui-form-pane batchEditFloorForm" action="" >
                                <div class="CheckBox" style='margin-left: -10px;'>
                                    <div class="CheckBox-one">
                                        <input type="checkbox" id="noPublic" title="禁止放盘" name="noPublic" lay-filter="noPublic" lay-skin="primary"/>
                                    </div>

                                    <div class="CheckBox-two">
                                        <input type="checkbox" id="isOnlyRent" title="只租不售" name="isOnlyRent" lay-filter="isOnlyRent" lay-skin="primary" />
                                    </div>
                                </div>
                                <div>

                                            <div class="flexStyle">
                                                <p  class="p-single">物业用途</p>
                                                <p  class="p-single required-fields marginLeft0">（必填）</p>
                                            </div>
                                            <div class="input-single bjlc">
                                                <select class="" name="propertyUsage" lay-verify="required"  id="selectPropertyUsage"  lay-filter="selectPropertyUsage">
                                                        <option value="">物业用途</option>
                                                </select>
                                            </div>
                                            <div class="flexStyle">
                                                <p class="p-single">房号规则</p>
                                                <p class="p-single required-fields marginLeft0">（必填）</p>
                                            </div>
                                            <div class="input-single bjlc">
                                                <select class="" name="roomNoRule" lay-verify="required"   id="roomNoRule"
                                                        lay-filter="roomNoRule">
                                                    <option value="">房号规则</option>
                                                </select>
                                            </div>
                                            <div class="flexStyle">
                                                <p class="p-single">划盘用途</p>
                                                <p class="p-single required-fields marginLeft0">（必填）</p>
                                            </div>
                                            <div class="input-single bjlc">
                                                <select class="selects" name="estateBusinessType" id="selectEstateBusinessType" lay-verify="required"  lay-filter="selectEstateBusinessType">
                                                    <option value="">划盘用途</option>
                                                </select>
                                            </div>
                                </div>
                                <div class="tableEditTwoBtn" >
                                    <div id="cancel" class="cancelAdd">取消</div>
                                    <div  name="editBuildingFloorDetail" id="editBuildingFloorDetail" class="submitAdd" lay-submit lay-filter="editBuildingFloorDetail">保存</div>
                                </div>
                            </form>



                    </script>

<!-- 新增单个楼层 -->
<script type="text/x-jquery-tmpl" class="addFloorHtml">
                            <form class="layui-form layui-form-pane addFloorForm" action="" >
                                    <div class="CheckBox" style="margin-left: -10px;">
                                        <div class="CheckBox-one">
                                            <input type="checkbox" id="noPublic" title="禁止放盘" name="noPublic" lay-filter="noPublic" lay-skin="primary"/>
                                        </div>

                                        <div class="CheckBox-two">
                                            <input type="checkbox" id="isOnlyRent" title="只租不售" name="isOnlyRent" lay-filter="isOnlyRent" lay-skin="primary" />
                                        </div>
                                    </div>
                                    <div>
                                            <div class="margintop-two">
                                                <div class='inlineblock-parent marginbottom-one'>
                                                    <p class="">楼层</p>
                                                    <p class=" required-fields">（必填）</p>
                                                    <p class="addfloor-p-2-2">描述</p>

                                                </div>
                                                <div class='inlineblock-parent'>
                                                    <input type="text" lay-verify="number"     class="layui-input input-2-1" id="floorName" name="floorName"/>
                                                    <input type="text"   class="layui-input input-2-2" id="floorDESC" name="floorDESC"/>
<%--                                                    <div class="div-2-2">
                                                        <select lay-ignore class="mappingFloor" id="mappingFloor" name="mappingFloor" >
                                                            <option></option>
                                                        </select>
                                                    </div>--%>
                                                </div>
                                            </div>
                                            <div class="margintop-two">
                                                <div class="flexStyle marginbottom-one">
                                                    <p  class="">楼层字典</p>
                                                    <p  class=" required-fields">（必填）</p>
                                                </div>
                                                <div class="div-1">
                                                    <select lay-ignore cname="楼层字典" class="mappingFloor" id="mappingFloor" name="mappingFloor" >
                                                            <option></option>
                                                        </select>
                                                </div>
                                            </div>
                                            <div class="margintop-two">
                                                <div class="flexStyle marginbottom-one">
                                                    <p  class="">物业用途</p>
                                                    <p  class=" required-fields">（必填）</p>
                                                </div>
                                                <div class="bjlc">
                                                    <select class="" name="propertyUsage" lay-verify="required"  id="selectPropertyUsage"  lay-filter="selectPropertyUsage">
                                                            <option value="">物业用途</option>
                                                    </select>
                                                </div>
                                            </div>
                                            <div class="margintop-two">
                                                <div class="layui-inline inputWidth">
                                                    <p class='marginbottom-one'>层高</p>
                                                    <div class="inputBoxTwo">
                                                        <input type="text"   class="layui-input inputStyle inputLarge3" style="width: 258px !important;" id="floorHight" name="floorHight"/>
                                                        <p class="square-edit" >米</p>
                                                    </div>
                                                </div>
                                            </div>
                                            <div class="margintop-two">
                                                <div class="flexStyle">
                                                    <p class="marginbottom-one">房号规则</p>
                                                    <p class="required-fields">（必填）</p>
                                                </div>
                                                <div class="bjlc">
                                                    <select class="" name="roomNoRule" lay-verify="required"   id="roomNoRule"
                                                            lay-filter="roomNoRule">
                                                        <option value="">房号规则</option>
                                                    </select>
                                                </div>
                                            </div>

                                            <div class="margintop-two">
                                                <div class="flexStyle">
                                                    <p class="marginbottom-one">划盘用途</p>
                                                    <p class="required-fields">（必填）</p>
                                                </div>
                                                <div class="bjlc">
                                                    <select class="selects" name="estateBusinessType" id="selectEstateBusinessType" lay-verify="required"  lay-filter="selectEstateBusinessType">
                                                        <option value="">划盘用途</option>
                                                    </select>
                                                </div>
                                            </div>
                                    </div>
                                    <div class="tableEditTwoBtn" >
                                        <div id="cancel" class="cancelAdd">取消</div>
                                        <div  name="editBuildingFloorDetail" id="editBuildingFloorDetail" class="submitAdd" lay-submit lay-filter="editBuildingFloorDetail">保存</div>
                                    </div>
                            </form>



                    </script>

<!-- 批量新增楼层 -->
<script type="text/x-jquery-tmpl" class="batchAddFloorHtml">
                            <form class="layui-form layui-form-pane batchAddFloorForm" action="" >
                                <div class="CheckBox">
                                    <div class="CheckBox-one">
                                        <input type="checkbox" id="noPublic" title="禁止放盘" name="noPublic" lay-filter="noPublic" lay-skin="primary"
                                               />
                                    </div>

                                    <div class="CheckBox-two">
                                        <input type="checkbox" id="isOnlyRent" title="只租不售" name="isOnlyRent" lay-filter="isOnlyRent" lay-skin="primary"
                                               />
                                    </div>
                                </div>
                                <div class="inputBox">
                                    <div class="inputBox-two">
                                        <div class="layui-inline inputWidth">
                                            <p>生成楼层</p>
                                            <span>（必填）起始/结束楼层需填写整数数字</span>
<%--                                            <div class="inputBoxTwo">
                                                <input type="text" placeholder="" class="layui-input inputStyle" lay-verify="number" id="floorName" name="floorName"/>
                                                <p class="square">层</p>
                                            </div>--%>
                                            <div class="flexStyle">
                                                <input type="text"  placeholder="起始楼层" class="batchAddFloor-Floor layui-input" lay-verify="number" id="startFloor" name="startFloor"/>
                                                <input type="text"  placeholder="结束楼层" class="batchAddFloor-Floor layui-input" lay-verify="number" id="totalFloors" name="totalFloors"/>
                                            </div>


                                        </div>
                                    </div>
                                    <div class="inputBox-two" >
                                        <div class="layui-inline inputWidth">
                                            <p>物业用途</p>
                                            <span>（必填）</span>
                                            <div class="inputBoxTwo xzlc batchAddFloorMargin" >
                                                <select class="selects" name="propertyUsage" id="selectPropertyUsage" lay-verify="required" lay-filter="selectPropertyUsage">
                                                    <option value="">物业用途</option>
                                                </select>
                                            </div>
                                        </div>
                                    </div>
                                    <div class="inputBox-two" >
                                        <div class="layui-inline inputWidth">
                                            <p>划盘用途</p>
                                            <span>（必填）</span>
                                            <div class="inputBoxTwo xzlc batchAddFloorMargin" >
                                                <select class="selects" name="estateBusinessType" id="selectEstateBusinessType" lay-verify="required" lay-filter="selectEstateBusinessType">
                                                    <option value="">划盘用途</option>
                                                </select>
                                            </div>
                                        </div>
                                    </div>
                                    <div class="inputBox-two">
                                        <div class="layui-inline inputWidth">
                                            <p>层高</p>
                                            <div class="inputBoxTwo">
                                                <input type="text"   class="layui-input inputStyle inputLarge3" style="width: 257px !important;" id="floorHight" name="floorHight"/>
                                                <div class="square-batchaddfloor">米</div>
                                            </div>
                                        </div>
                                    </div>
                                    <div class="inputBox-two">
                                        <div class="layui-inline inputWidth fhgz">
                                            <p>房号规则</p>
                                            <span>（必填）</span>
                                            <div class="inputBoxTwo batchAddFloorMargin">
                                                <select class="" name="roomNoRule" lay-verify="required"   id="roomNoRule" lay-verify=""
                                                        lay-filter="roomNoRule">
                                                    <option value="">房号规则</option>
                                                </select>
                                            </div>
                                        </div>
                                    </div>

                                </div>
                                <div class="addEstateTwoBtn">
                                    <div id="cancel" class="cancelAdd">取消</div>
                                    <div name="addBuildingFloorDetail" id="addBuildingFloorDetail" class="submitAdd" lay-submit
                                         lay-filter="addBuildingFloorDetail">保存
                                    </div>
                                </div>
                            </form>

                    </script>


<!-- 批量编辑楼层 废弃 合并到编辑楼层 -->
<%--<script type="text/x-jquery-tmpl" class="batchEditTwoHtml">
                            <form class="layui-form layui-form-pane" action="" style="margin-left:65px; margin-top: 20px;">
                                <div class="CheckBox">
&lt;%&ndash;                                    <div class="CheckBox-one">
                                        <input type="checkbox" id="noPublic" title="禁止放盘" name="noPublic" lay-filter="noPublic" lay-skin="primary" checked/>
                                    </div>&ndash;%&gt;

                                    <div class="CheckBox-two">
                                        <input type="checkbox" id="isOnlyRent" title="只租不售" name="isOnlyRent" lay-filter="isOnlyRent" lay-skin="primary" checked/>
                                    </div>
                                </div>
                                <div class="inputBox">
                                    <div class="inputBox-one">
                                        <div class="layui-form-item">
                                        <p>用电类型</p>
                                            <div style="margin-left: 20px;" class="plbjlc">
                                            <select name="electricityType" id="electricityType" class="electricityType"  lay-verify="" lay-filter="electricityType">
                                                <option value="-1">请选择</option>
                                                <option value="民电">民电</option>
                                                <option value="商电">商电</option>
                                            </select>
                                            </div>
                                        </div>
                                    </div>
                                    <div class="inputBox-two">
                                        <div class="layui-inline inputWidth">
                                            <p>物业用途</p>
                                            <div  style="margin-left: 20px;" class="plbjlc">
                                            <select class="selects" name="selectPropertyUsage" id="selectPropertyUsage" lay-verify="" lay-filter="selectPropertyUsage">
                                                <option value="-1">物业类型</option>
                                            </select>
                                            </div>
                                        </div>
                                    </div>
                                    <div class="inputBox-three">
                                        <div class="layui-inline inputWidth">
                                            <p>房号规则</p>
                                            <input type="text" name="roomNoRule" id="roomNoRule" placeholder="楼层+房间号（1位字母）" style="width: 299px !important;" class="layui-input inputWidth"/>
                                        </div>
                                    </div>
                                </div>
                                <div class="TwoBtn">
                                    <div id="cancel" class="cancelAdd">取消</div>
                                    <div name="batchEditBuildingFloorDetail" id="batchEditBuildingFloorDetail" lay-submit lay-filter="batchEditBuildingFloorDetail" >保存</div>
                                </div>
                            </form>


                    </script>--%>


<script type="text/x-jquery-tmpl" id="tdBuildingFloorInfoTmpl" length="8">
                            <tr>
                                <td>
                                    <input type="checkbox" name="cbxChooseBuildingFloor" id="cbxChooseBuildingFloor" lay-skin="primary" floorID="{{= floorID}}" class="cbxChooseBuildingFloor" " lay-filter="cbxChooseBuildingFloor">
                                    <div class="layui-unselect layui-form-checkbox"   lay-skin="primary">
                                        <i class="layui-icon layui-icon-ok"></i>
                                    </div>
                                </td>
                                <td>{{= floor}}</td>
                                <td>{{= propertyUsage}}</td>
                                <td>{{= estateBusinessTypeStr}}</td>
                                <td>{{= floorDESC}}</td>
                                <td>{{= searchFloorName}}</td>
                                <td>{{= noPublic}}</td>
                                <td>{{= isOnlyRent}}</td>
                                <td>{{= roomNoRule}}</td>
                                <td class="nowarp">
                                    <div floorID="{{= floorID}}" floorName="{{= floorName}}" class="tableEdit edit editFloor">编辑</div>
                                    <div floorID="{{= floorID}}" class="tableEdit edit" id="deleteFloor">删除</div>
                                </td>
                            </tr>



</script>