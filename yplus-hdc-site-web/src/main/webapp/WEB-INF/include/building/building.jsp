<%@ page language="java" contentType="text/html; charset=UTF-8" pageEncoding="UTF-8" %>


<!-- 转移栋座 -->
<script type="text/x-jquery-tmpl" class="transferBuildingHtml">
                            <form class="layui-form layui-form-pane transferHtmlForm" action="" >
                                <div class="transferTop">
                                    <div class="smallTop">选中的栋座转移到</div>
                                    <div class="smallTop">
                                        <div class="layui-inline selects-div-superlarge">
<%--                                            <select cname="栋座" lay-ignore multiple="multiple" placeholder="请选择" class="estateSumo">
                                            </select>--%>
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

<!-- 合并栋座 -->
<script type="text/x-jquery-tmpl" class="mergeBuildingHtml">
                            <form class="layui-form layui-form-pane transferHtmlForm" action="" >
                                <div class="transferTop">
                                    <div class="smallTop">选中的栋座合并到</div>
                                    <div class="smallTop" >
                                        <div class="layui-inline selects-div-superlarge">
<%--                                            <select lay-ignore multiple="multiple" placeholder="请选择" class="estateSumo">
                                            </select>--%>
                                        <select lay-ignore class="estateSumo2" id="estateSumo2" name="state" >
                                            <option></option>
                                        </select>
                                        </div>
                                    </div>
                                    <div class="smallTop">栋座对应关系</div>
                                    <div class="flexStyle smallTop">
                                        <div class="layui-inline smallRight" >
                                            <table class="layui-table" id="tableBuildingRelationLeft">
                                                <thead><tr><th style="display:none">隐藏</th><th>栋座</th></tr></thead>
                                                <tbody id="tdBuildingRelationLeft">
                                                </tbody>
                                            </table>
                                        </div>

                                        <div class="layui-inline">
                                            <table class="layui-table" id="tableBuildingRelationRight">
                                                <thead><tr><th style="display:none">隐藏</th><th>合并入的栋座</th></tr></thead>
                                                <tbody id="tdBuildingRelationRight">
                                                </tbody>

                                            </table>
                                        </div>
                                    </div>
                                </div>
                                <div  class="transferDown">
                                    <div id="closeBtn" class="cancelAdd">取消</div>
                                    <div id="saveBtn"  class="submitAdd" name="saveBtn"  lay-submit lay-filter="saveBtn" >保存</div>
                                </div>
                            </form>
</script>
<script type="text/x-jquery-tmpl" id="tdBuildingRelationLeftTmpl" length="1">
                <tr>
                    <td style="display:none">{{= fromBuildingID}}</td>
                    <td>
                        {{= fromBuildingName}}
                    </td>
                </tr>
</script>
<script type="text/x-jquery-tmpl" id="tdBuildingRelationRightTmpl" length="1">
                <tr>
                    <td style="display:none">{{= fromBuildingID}}</td>
                    <td>

                                        <div class="width100" >
<%--                                            <select lay-ignore cname="栋座" multiple="multiple" placeholder="请选择" class="buildingSumo">
                                            </select>--%>
                                        <select lay-ignore cname="栋座" class="buildingSumo{{= fromBuildingID}}" id="buildingSumo{{= fromBuildingID}}" name="state" >
                                            <option></option>
                                        </select>
                                        </div>
                    </td>
                </tr>
</script>


<!-- 批量编辑栋座 -->
<script type="text/x-jquery-tmpl" class="batchEditBuildingHtml">
                            <form class="layui-form layui-form-pane openForm" action="">
                                <div class="BatchEditBuildingDivOne">
                                    <div class="CheckBox-one">
                                        <input type="checkbox" id="cbxDenyAdd" title="禁止新增" name="cbxDenyAdd"    lay-skin="primary" />
                                    </div>

                                    <div class="CheckBox-two">
                                        <input type="checkbox" id="cbxDenyDelete" title="禁止删除" name="cbxDenyDelete"   lay-skin="primary" />
                                    </div>
                                </div>
                                <div class="inputBox">
                                    <div class="inputBox-one2 ">
                                        <div class="layui-inline inputWidth marginMiddle">
                                            <p>竣工年代</p>
                                            <span class="required-fields">（必填）</span>
                                            <input type="text" placeholder="" lay-verify="required"  class="batchEditBuildingCompleteYear inputLarge" name="batchEditBuildingCompleteYear" id="batchEditBuildingCompleteYear"  class="layui-input inputWidth" />
                                        </div>
                                    </div>
                                </div>
                                <div class="batchEditBuildingTwoBtn">
                                    <div id="cancelBatchEditBuildingSave" class="cancelAdd">取消</div>
                                    <div id="batchEditBuildingSave"  class="submitAdd" name="batchEditBuildingSave"  lay-submit lay-filter="batchEditBuildingSave" >保存</div>
                                </div>
                            </form>
</script>


<!-- 新增栋座 -->
<script type="text/x-jquery-tmpl" class="addBuildingHtmlTmpl">
                            <form class="layui-form layui-form-pane openForm" action="" >

                                <div class="popHeader">
                                    <div class="addSomeBuild">
                                        <p>批量新增栋座</p>
                                    </div>
                                    <div class="addPic" id="addBuildingHtmlPic">
                                        <p>十</p>
                                    </div>
                                </div>
                                <div class="addBuildingHtmlContent">

                                </div>
                                <div class="twoBtn">
                                    <div id="cancel" class="cancelAdd">取消</div>
                                    <div name="saveAddBuildingHtml" class="submitAdd" id="saveAddBuildingHtml" lay-submit lay-filter="saveAddBuildingHtml">保存</div>
                                </div>
                            </form>



                    </script>
<script type="text/x-jquery-tmpl" id="addBuildingHtmlContentTopTmpl">
                                <div class="contentTop">
                                    <div class="contentTop-one">
                                        <div class="layui-form-item" style="width:680px">
                                            <label class="layui-form-label borderNone">栋座类型</label>
<%--                                            <input type="radio" name="buildingType[{{= id}}{{= data[0].enumItemID}}]" lay-filter="buildingType[{{= id}}]" value="住宅" title="住宅" checked>
                                            <input type="radio" name="buildingType[{{= id}}]" lay-filter="buildingType[{{= id}}]" value="写字楼" title="写字楼">
                                            <input type="radio" name="buildingType[{{= id}}]" lay-filter="buildingType[{{= id}}]" value="商铺" title="商铺">
                                            <input type="radio" name="buildingType[{{= id}}]" lay-filter="buildingType[{{= id}}]" value="车位" title="车位">--%>

                                            {{each(i,buildingType) data}} <input type="radio" name="buildingType[{{= id}}]" {{if i==0}}checked{{/if}} lay-filter="buildingType[{{= id}}]" value="{{= buildingType.enumItemName}}" title="{{= buildingType.enumItemName}}"> {{/each}}
                                            <input type="radio" name="buildingType[{{= id}}]" lay-filter="buildingType[{{= id}}]" value="{{= carportTitle}}" title="{{= carportTitle}}">
                                        </div>

                                        <div class="jianhao">
                                            <p>一</p>
                                        </div>
                                    </div>
                                    <div class="contentTop-two" style="display:none">
                                        <div class="layui-inline" >
                                            <div style="display: flex;"><p>车位名称</p><p class="required-fields">（必填）</p></div>
                                            <input type="text"  name="buildingCarportName[{{= id}}]" lay-verify="requiredclose"   class="layui-input inputWidth" />
                                        </div>
                                    </div>
                                    <div class="contentTop-two">
                                        <div class="layui-inline">
                                            <div style="display: flex;"><p>栋座名称</p><p class="required-fields">（必填）</p></div>
                                            <input type="text"  name="buildingName[{{= id}}]" lay-verify="required"  class="layui-input inputWidth" />
                                        </div>
                                        <div class="layui-inline">
                                            <p>栋座产证名</p>
                                            <input type="text" placeholder="" name="certName[{{= id}}]" class="layui-input inputWidth" />
                                        </div>
                                        <div class="layui-inline">
                                            <div style="display: flex;"><p>起始层</p><p class="required-fields">（必填）</p></div>
                                            <input type="text" name="startFloor[{{= id}}]" lay-verify="number"  class="layui-input inputWidth" />
                                        </div>
                                        <div class="layui-inline">
                                            <div style="display: flex;"><p>总层数</p><p class="required-fields">（必填）</p></div>
                                            <input type="text" name="totalFloors[{{= id}}]" lay-verify="number"   placeholder="" class="layui-input inputWidth" />
                                        </div>
                                    </div>

                                    <div class="contentTop-three">
                                        <div class="layui-inline divAddBuildingStairType">
                                            <div style="display: flex;"><p>楼梯类型</p><p class="required-fields">（必填）</p></div>
                                            <select class="" lay-verify="required" name="selectStairType[{{= id}}]" id="selectStairType[{{= id}}]"   >
                                                <option value="">楼梯类型</option>
                                            </select>
                                        </div>
                                        <div class="layui-inline">
                                            <p>竣工年代</p>
                                            <input type="text" placeholder="" name="completeYear[{{= id}}]" id="completeYear[{{= id}}]"  class="layui-input inputWidth" />
                                        </div>
                                        <div class="layui-inline">
                                            <p>梯户数</p>
                                            <input type="text" placeholder=""  name="elevatorNumber[{{= id}}]"   class="layui-input inputWidth inputSmall" />
                                            <p class="square3">梯</p>
                                        </div>
                                        <div class="layui-inline square3Left">
                                            <p style="visibility:hidden">梯户数</p>
                                            <input type="text" placeholder=""  name="elevatorRoomNumber[{{= id}}]"   class="layui-input inputWidth inputSmall" />
                                            <p class="square3">户</p>
                                        </div>
                                        <div class="layui-inline cbx-addBuilding-jzkz">
                                            <input id="noPublicRent[{{= id}}]" name="noPublicRent[{{= id}}]"  type="checkbox" name="" title="禁止开租" lay-skin="primary">
                                        </div>
                                        <div class="layui-inline cbx-addBuilding-jzks">
                                            <input id="noPublicSale[{{= id}}]" name="noPublicSale[{{= id}}]"  type="checkbox" name="" title="禁止开售" lay-skin="primary">
                                        </div>

                                    </div>

                                    <div class="contentTop-four">
                                        <div class="layui-inline divAddress">
                                            <jsp:include page="${cityShortEname}/building/part1.jsp"/>
                                        </div>
                                        <div class="layui-inline" style="display:none">
                                            <p >划盘用途</p>
                                                <select class="" name="estateBusinessType[{{= id}}]" id="estateBusinessType[{{= id}}]"  >
                                                    <option value="">划盘用途</option>
                                                </select>
                                        </div>
                                        <div class="layui-inline divAddBuildingRoomNoRule">
                                            <div style="display: flex;"><p>房号规则</p><p class="required-fields">（必填）</p></div>
                                                <select class="" name="roomNoRule[{{= id}}]" lay-verify="required"   id="roomNoRule[{{= id}}]" lay-verify=""
                                                        lay-filter="roomNoRule[{{= id}}]">
                                                    <option value="">房号规则</option>
                                                </select>
                                        </div>
                                    </div>
                                </div>



                    </script>
<script type="text/x-jquery-tmpl" class="addBuildingUpdateFloorTmpl">
                            <form class="layui-form layui-form-pane" action="" >

                                    <div class="addBuildingUpdateFloorDiv">
                                        <div class="layui-inline propertyUsageNameDiv">
                                            <p>物业用途</p>
                                        </div>
                                        <div class="layui-inline">
                                            <select class="" name="propertyUsage" lay-verify="required"  id="selectPropertyUsage"  lay-filter="selectPropertyUsage">
                                                    <option value="">物业用途</option>
                                            </select>
                                        </div>
                                    </div>
                                <div class="addBuildingUpdateFloorSubmit">
                                    <div name="submitAddBuilding" id="submitAddBuilding" lay-submit lay-filter="submitAddBuilding">保存</div>
                                </div>
                            </form>
</script>

<%--批量新增栋座--%>
<script type="text/x-jquery-tmpl" class="batchAddBuildingBuildingTypeTmpl">
    {{each(i,buildingType) data}} <input type="radio" name="buildingType" {{if i==0}}checked{{/if}} lay-filter="buildingType" value="{{= buildingType.enumItemID}}" title="{{= buildingType.enumItemName}}"> {{/each}}
</script>


<script type="text/x-jquery-tmpl" class="batchAddBuildingHtmlContentTmpl">
<form class="layui-form layui-form-pane" action="">
    <div class="batchAddBuildingContentTop">
        <div class="contentTop-one">
            <div class="layui-form-item">
                <label class="layui-form-label borderNone">栋座类型</label>
                <div class='flexStyle batchAddBuildingBuildingTypeHtml'>
<%--                    <input type="radio" name="buildingType" lay-filter="buildingType" value="214" title="住宅" checked>
                    <input type="radio" name="buildingType" lay-filter="buildingType" value="212" title="写字楼">
                    <input type="radio" name="buildingType" lay-filter="buildingType" value="261" title="商铺">--%>
                </div>

            </div>
        </div>

        <div class="contentTop-two">
            <div class="layui-inline">
                <div class="flexStyle"><p>栋座序号</p></div>
                <input type="text" name="buildingNamePrefix"   class="layui-input inputWidth" />
            </div>
            <div class="layui-inline">
                <p>&nbsp;</p>
                <input type="text" name="buildingNoFrom" lay-verify="number"  class="layui-input inputWidth" />
            </div>
            <div class="layui-inline">
                <p>&nbsp;</p>
                至
            </div>
            <div class="layui-inline">
                <p>&nbsp;</p>
                <input type="text" name="buildingNoTO" lay-verify="number"  class="layui-input inputWidth" />
            </div>
            <div class="layui-inline batchAddBuildingNamePostfix">
                <p>&nbsp;</p>
                <select class="" name="buildingNamePostfix"   lay-verify="required"  id="buildingNamePostfix"   >
                    <option value="">后缀</option>
                </select>
            </div>
        </div>
        <div class="contentTop-two">
            <div class="layui-inline">
                <div class="flexStyle"><p>起始层</p><p class="required-fields">（必填）</p></div>
                <input type="text" name="startFloor" lay-verify="number"  class="layui-input inputWidth" />
            </div>

            <div class="layui-inline">
                <div class="flexStyle"><p>总层数</p><p class="required-fields">（必填）</p></div>
                <input type="text" name="totalFloors" lay-verify="number"   placeholder="" class="layui-input inputWidth" />
            </div>
            <div class="layui-inline" style="visibility: hidden;">
                <p>&nbsp;</p>
                至
            </div>
            <div class="layui-inline batchAddBuildingRoomNoRule">
                <div style="display: flex;"><p>房号规则</p><p class="required-fields">（必填）</p></div>
                <select class="" name="roomNoRule" lay-verify="required"   id="roomNoRule" lay-verify="" lay-filter="roomNoRule">
                    <option value="">房号规则</option>
                </select>
            </div>

        </div>

        <div class="contentTop-three">
            <div class="layui-inline batchAddBuildingStairType">
                <p>楼梯类型</p>
                <select class="" name="stairType" id="stairType"   >
                    <option value="">楼梯类型</option>
                </select>
            </div>
            <div class="layui-inline">
                <p>竣工年代</p>
                <input type="text" placeholder="" name="completeYear" id="completeYear"  class="layui-input inputWidth" />
            </div>
            <div class="layui-inline">
                <p>&nbsp;&nbsp;&nbsp;&nbsp;</p>
            </div>
            <div class="layui-inline">
                <p>梯户数</p>
                <input type="text" placeholder=""  name="elevatorNumber"   class="layui-input inputWidth inputSmall" />
                <p class="square3">梯</p>
            </div>
            <div class="layui-inline square3Left" >
                <p style="visibility:hidden">梯户数</p>
                <input type="text" placeholder=""  name="elevatorRoomNumber"   class="layui-input inputWidth inputSmall" />
                <p class="square3">户</p>
            </div>
                                        <div class="layui-inline cbx-addBuilding-jzkz">
                                            <input id="noPublicRent" name="noPublicRent"  type="checkbox" name="" title="禁止开租" lay-skin="primary">
                                        </div>
                                        <div class="layui-inline cbx-addBuilding-jzks">
                                            <input id="noPublicSale" name="noPublicSale"  type="checkbox" name="" title="禁止开售" lay-skin="primary">
                                        </div>
        </div>
        <jsp:include page="${cityShortEname}/building/part2.jsp"/>

    </div>
        <div class="batchAddBuildingTwoBtn">
            <div id="cancelBatchAddBuildingHtml" class="cancelAdd">取消</div>
            <div name="saveBatchAddBuildingHtml" class="saveAdd" id="saveBatchAddBuildingHtml" lay-submit lay-filter="saveBatchAddBuildingHtml">保存</div>
        </div>
</form>
</script>

<!-- 编辑栋座非车位 -->
<script type="text/x-jquery-tmpl" class="editRoomBuildingHtml">
                            <form class="layui-form layui-form-pane batchEditForm" action="">
                                <div class="CheckBox">
                                    <div class="CheckBox-one">
                                        <input type="checkbox" id="cbxDenyAdd" title="禁止新增" name="cbxDenyAdd"    lay-skin="primary" />
                                    </div>

                                    <div class="CheckBox-two">
                                        <input type="checkbox" id="cbxDenyDelete" title="禁止删除" name="cbxDenyDelete"   lay-skin="primary" />
                                    </div>
                                </div>
                                <div class="inputBox">
                                    <div class="buildingAdress divRoomNoRule">
                                        <p>房号规则</p>
                                        <span>（必填）</span>
                                            <select class="" name="roomNoRule" lay-verify="required"   id="roomNoRule" lay-verify=""
                                                    lay-filter="roomNoRule">
                                                <option value="">房号规则</option>
                                            </select>
                                    </div>
                                    <div class="inputBox-one">
                                        <div class="layui-inline">
                                            <p>栋座名称</p>
                                            <span>（必填）</span>
                                            <input  type="text" lay-verify="required"  name="buildingName" id="buildingName" placeholder=""   class="layui-input inputSize inputSmallMiddle" />
                                        </div>
                                        <div class="layui-inline">
                                            <p>栋座产证名</p>
                                            <input  type="text" placeholder="" id="certName" name="certName" class="layui-input inputSize inputSmallMiddle" />
                                        </div>
                                    </div>

                                    <div class="inputBox-two">
                                        <div class="layui-inline">
                                            <p>起始层</p>
                                            <span>（必填）</span>
                                            <input  lay-verify="number"   type="text" placeholder="" id="startFloor" name="startFloor" class="layui-input inputSize inputSmallMiddle" />
                                        </div>

                                        <div class="layui-inline">
                                            <p>总层数</p>
                                            <span>（必填）</span>
                                            <input  lay-verify="number"   type="text" placeholder="" id="totalFloors" name="totalFloors" class="layui-input inputSize inputSmallMiddle" />
                                        </div>
                                    </div>
                                    <div class="inputBox-two">
                                        <div class="layui-inline">
                                            <p>梯户数</p>
                                            <input type="text" placeholder=""  name="elevatorNumber" id="elevatorNumber"   class="layui-input inputWidth inputSmall3" />
                                            <div  class="square4">梯</div>
                                        </div>
                                        <div class="layui-inline square4Left" >
                                            <p style="visibility:hidden">梯户数</p>
                                            <input type="text" placeholder=""  name="elevatorRoomNumber" id="elevatorRoomNumber"  class="layui-input inputWidth inputSmall3 batchEditBuildingElevatorRoomNumber" />
                                            <div  class="square4">户</div>
                                        </div>

                                        <div class="layui-inline cbx-editBuilding-jzkz">
                                            <input id="noPublicRent" name="noPublicRent"  type="checkbox" name="" title="禁止开租" lay-skin="primary">
                                        </div>
                                        <div class="layui-inline cbx-editBuilding-jzks">
                                            <input id="noPublicSale" name="noPublicSale"  type="checkbox" name="" title="禁止开售" lay-skin="primary">
                                        </div>
                                    </div>

                                    <div class="inputBox-three">
                                        <div class="layui-inline">
                                            <p>竣工年代</p>
                                            <input   type="text" placeholder="" id="completeYear" name="completeYear" class="layui-input inputSize inputSmallMiddle" />
                                        </div>
                                        <div class="layui-inline bjdz">
                                            <p>栋座类型</p>
                                            <span>（必填）</span>
                                            <select class="" name="buildingType" lay-verify="required"   id="buildingType"
                                                    lay-filter="buildingType">
                                                <option value="">栋座类型</option>
                                            </select>
                                        </div>
                                    </div>

                                    <div class="buildingAdress">
                                        <jsp:include page="${cityShortEname}/building/part3.jsp"/>
                                    </div>
                                </div>
                                <div class="editBuildingTwoBtn">
                                    <div id="cancel" class="cancelAdd">取消</div>
                                    <div id="editEstateFrameBuildingDetail" name="editEstateFrameBuildingDetail" class="submitAdd"  lay-submit lay-filter="editEstateFrameBuildingDetail">保存</div>
                                </div>
                            </form>



                    </script>
<%--编辑栋座车位--%>
<script type="text/x-jquery-tmpl" class="editCarportBuildingHtml">
                            <form class="layui-form layui-form-pane batchEditCarportBuildingForm" action="" >
                                <div class="CheckBox">
                                    <div class="CheckBox-one">
                                        <input type="checkbox" id="cbxDenyAdd" title="禁止新增" name="cbxDenyAdd"    lay-skin="primary" />
                                    </div>

                                    <div class="CheckBox-two">
                                        <input type="checkbox" id="cbxDenyDelete" title="禁止删除" name="cbxDenyDelete"   lay-skin="primary" />
                                    </div>
                                </div>
                                <div class="inputBox">
                                    <div class="inputBox-one">
                                        <div class="layui-inline">
                                            <p>栋座名称</p>
                                            <span>（必填）</span>
                                            <input style="width:340px !important;" type="text" lay-verify="required"  name="buildingName" id="buildingName" placeholder=""   class="layui-input" />
                                        </div>
                                    </div>
                                </div>
                                <div class="editBuildingTwoBtn">
                                    <div id="cancel" class="cancelAdd">取消</div>
                                    <div id="editEstateFrameBuildingDetail" name="editEstateFrameBuildingDetail" class="submitAdd" lay-submit lay-filter="editEstateFrameBuildingDetail">保存</div>
                                </div>
                            </form>



                    </script>


<script type="text/x-jquery-tmpl" id="tdEstateFrameBuildingInfoTmpl" length="12">
                    <tr onclick='changeColor(this)' buildingid="{{= buildingID}}" buildingName="{{= buildingName}}">
                        <td class="checkFirst">
                                    <input type="checkbox" name="cbxChooseEstateFrameBuilding" lay-skin="primary" buildingName="{{= buildingName}}" buildingid="{{= buildingID}}" class="cbxChooseEstateFrameBuilding" " lay-filter="cbxChooseEstateFrameBuilding">
                                    <div class="layui-unselect layui-form-checkbox"   lay-skin="primary">
                                        <i class="layui-icon layui-icon-ok"></i>
                                    </div>

                        </td>
                        <td class="edit editBuilding" buildingTypeName="{{= buildingTypeName}}" buildingid="{{= buildingID}}">{{= buildingName}}</td>
                        <td>{{= certName}}</td>
                        <td>{{= propertyUsage}}</td>
                        <td>{{= buildingTypeName}}</td>
<%--                        <td>{{= estateBusinessType}}</td>--%>
                        <td>{{= startFloor}}</td>
                        <td class="{{if buildingTypeName!="车位"}}edit floorList{{/if}}" buildingid="{{= buildingID}}">{{= totalFloors}}</td>
                        <td>{{= elevatorNumber}}/{{= elevatorRoomNumber}}</td>
                        <%--<td>{{= completeYear}}</td>--%>
                        <td>{{= stairTypeName}}</td>
                        <td>{{= denyAdd}}</td>
                        <td>{{= denyDelete}}</td>
                        <td class="edit"><a testid="11" buildingName="{{= buildingName}}" buildingid="{{= buildingID}}" buildingTypeName="{{= buildingTypeName}}" propertyUsage="{{= propertyUsage}}" href="javascript:void(0);" class="tdRoomNum edit" id="tdRoomNum" >{{= roomNumber}}<img src="/static/img/open.png"></a></td>
                    </tr>



</script>