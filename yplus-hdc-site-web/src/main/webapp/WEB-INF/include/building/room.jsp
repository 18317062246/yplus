<%@ page language="java" contentType="text/html; charset=UTF-8" pageEncoding="UTF-8" %>



<!-- 合并房间或车位 -->
<script type="text/x-jquery-tmpl" class="mergeRoomHtml">
                            <form class="layui-form layui-form-pane transferHtmlForm" action="">
                                <div class="transferTop">
                                    <div class="smallTop">房间号合并</div>
                                    <div class="flexStyle smallTop">
                                         <input type="text" name="mergeRoomInput1" class="mergeRoomInput" readonly  id="mergeRoomInput1"  />
                                         <div class="arrow">→</div>
                                         <input type="text" name="mergeRoomInput2"  class="mergeRoomInput"  readonly  id="mergeRoomInput2"  />
                                    </div>
                                    <div class="smallTop">资料合并</div>
                                    <div class="flexStyle smallTop">
                                        <div><input id="isMergeFollow"  class="cbxmergeRoom" type="checkbox" title="跟进记录" lay-skin="primary"></div>
                                        <div><input id="isMergeContact"  class="cbxmergeRoom" type="checkbox"   title="联系人信息" lay-skin="primary"></div>
                                        <div><input id="isMergeSurvey"  class="cbxmergeRoom" type="checkbox"   title="实勘" lay-skin="primary"></div>
                                        <div><input id="isMergeEntrust"  class="cbxmergeRoom" type="checkbox"  title="委托" lay-skin="primary"></div>
                                        <div><input id="isMergeKey"  class="cbxmergeRoom" type="checkbox"   title="钥匙" lay-skin="primary"></div>
                                        <div><input id="isMergeDeal"  class="cbxmergeRoom" type="checkbox"   title="成交记录" lay-skin="primary"></div>

                                    </div>
<%--                                    <div class="smallTop">归属人</div>
                                    <div class="smallTop">
                                                <select class="" lay-verify="required"  name="selectPropertyChiefName" id="selectPropertyChiefName" lay-filter="selectPropertyChiefName"  >
                                                    <option value="">归属人</option>
                                                </select>
                                    </div>--%>
                                </div>
                                <div  class="transferDown">
                                    <div id="closeBtn" class="cancelAdd">取消</div>
                                    <div id="saveBtn"  class="submitAdd" name="saveBtn"  lay-submit lay-filter="saveBtn" >保存</div>
                                </div>
                            </form>
</script>

<!-- 转移房间或车位 -->
<script type="text/x-jquery-tmpl" class="transferRoomHtml">
                            <form class="layui-form layui-form-pane transferHtmlForm" action="" >
                                <div class="transferTop">
                                    <div class="smallTop">请选择楼盘<span class="required-fields">（必填）</span></div>
                                    <div class="flexStyle smallTop">
                                        <div class="layui-inline selects-div-superlarge">
<%--                                            <select lay-ignore multiple="multiple" placeholder="请选择" class="estateSumo">
                                            </select>--%>
                                        <select lay-ignore class="estateSumo2" id="estateSumo2" name="state" >
                                            <option></option>
                                        </select>
                                        </div>
                                    </div>
                                    <div class="flexStyle smallTop">请选择栋座<span class="required-fields">（必填）</span></div>
                                    <div class="flexStyle smallTop">
                                        <div class="layui-inline selects-div-superlarge">
<%--                                            <select cname="栋座" lay-ignore multiple="multiple" placeholder="请选择" class="buildingSumo">
                                            </select>--%>
                                        <select lay-ignore cname="栋座" class="buildingSumo2" id="buildingSumo2" name="state" >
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



<!-- 房间列表 -->
<script type="text/x-jquery-tmpl" id="tableListtwoTmpl">
                            <tr class='trRoom'><td colspan='12' class='tdRoom' id='tdRoom'>
                                <div class="tableContent">
                                    <!-- <p>房间信息</p> -->
                                    <div class="main-bottom-btns-two">

                                        <form class="layui-form" action="">
                                            <div id="addRoom" class="addRoom">新增房间</div>
                                        </form>
                                        <a href="/hdc/house/manage/list?buildingid={{= buildingid}}&estateID={{= estateID}}" target="view_window"><div class="divButton-middle">销控列表</div></a>
                                        <div class="transferroom divButton-middle">转移</div>
                                        <div class="mergeroom divButton-middle">合并</div>
                                        <div id="lockRoom" class="divButton-middle">锁定</div>
                                        <div id="unlockRoom"  class="divButton-middle">解锁</div>
                                        <div id="deleteRoom"  class="divButton-middle">删除</div>
                                        <div  buildingid='{{= buildingid}}' id="importRoom"  class="divButton-middle">导入</div>
                                        <div  buildingName='{{= buildingName}}'   buildingid='{{= buildingid}}' id="exportRoom"  class="divButton-middle">导出</div>
                                        <div id="batchEditRoom"  class="divButton-large">批量编辑房间号</div>
                                        <input type="text" name="tableContentInput" id="tableContentInput"  />
                                        <div buildingid={{= buildingid}} id="searchRoom">搜索</div>
                                    </div>
                                </div>
                                <table class="layui-table secondTable" lay-even lay-skin="nob">
                                    <colgroup>
                                        <col width="10">
                                        <col width="130">
                                        <col>
                                    </colgroup>
                                    <thead>
                                    <tr>
                                        <th><input type="checkbox" name="" class="cbxChooseAllRoom" name="cbxChooseAllRoom" lay-skin="primary" lay-filter="cbxChooseAllRoom"></th>
                                        <th>房间号</th>
                                        <th>楼层</th>
                                        <th>建筑面积</th>
                                        <th>房号产证名</th>
                                        <th>房型</th>
                                        <th>锁定</th>
                                        <th>操作</th>
                                    </tr>
                                    </thead>
                                    <tbody id="tdtableListtwoTmpl">

                                    </tbody>
                                </table>
                                <div class="laypageRoom">
                                    <div id="pageRoom">
                                    </div>
                                </div>
                            </td></tr>

                        </script>

<!-- 车位列表 -->
<script type="text/x-jquery-tmpl" id="tableListthreeTmpl">
                            <tr class='trRoom'><td colspan='12' class='tdRoom' id='tdRoom'>
                                <div class="tableContent">
                                    <!-- <p>房间信息</p> -->
                                    <div class="main-bottom-btns-two">
                                        <form class="layui-form" action="">
                                            <div class="addCarport" id="addCarport" name="addCarport">新增车位</div>
                                        </form>
                                        <a href="/hdc/house/manage/list?buildingid={{= buildingid}}&estateID={{= estateID}}" target="view_window"><div class="divButton-middle">销控列表</div></a>
                                        <div  class="transfercarport divButton-middle">转移</div>
                                        <div  class="mergecarport divButton-middle">合并</div>
                                        <div id="lockCarport" class="divButton-middle">锁定</div>
                                        <div id="unlockCarport"  class="divButton-middle">解锁</div>
                                        <div id="deleteCarport"  class="divButton-middle">删除</div>
                                        <div  buildingid='{{= buildingid}}' id="importCarport"  class="divButton-middle">导入</div>
                                        <div  buildingName='{{= buildingName}}'   buildingid='{{= buildingid}}' id="exportCarport"  class="divButton-middle">导出</div>
                                        <div id="batchEditCarport"  class="divButton-large">批量编辑房间号</div>
                                        <input type="text" name="tableContentInputCarport" id="tableContentInputCarport"  />
                                        <div buildingid={{= buildingid}} id="searchCarport">搜索</div>
                                    </div>
                                </div>
                                <table class="layui-table secondTable" lay-even lay-skin="nob">
                                    <colgroup>
                                        <col width="10">
                                        <col width="130">
                                        <col>
                                    </colgroup>
                                    <thead>
                                    <tr>
                                        <th>
                                            <input type="checkbox" name="" class="cbxChooseAllCarport" lay-skin="primary" lay-filter="cbxChooseAllCarport">
                                        </th>
                                        <th>房间号</th>
                                        <th>楼层</th>
                                        <th>建筑面积</th>
                                        <th>房号产证名</th>
                                        <th>房型</th>
                                        <th>锁定</th>
                                        <th>操作</th>
                                    </tr>
                                    </thead>
                                    <tbody id="tdtableListthreeTmpl">
                                    </tbody>
                                </table>
                                <div class="laypageCarport">
                                    <div id="pageCarport">
                                    </div>
                                </div>
                            </td></tr>

                        </script>

<!-- 新增房间 -->
<script type="text/x-jquery-tmpl" class="addRoomHtml">
                            <form class="layui-form layui-form-pane" action="" >
                            <div>
                                <div class="addRoomDiv" >
                                    <div class="layui-form-item">
                                        <input type="radio" name="roomSingle" id="roomSingle" value="roomSingle" lay-filter="roomSingle" title="生成单个" checked>
                                    </div>
                                    <div class="layui-form-item">
                                        <input type="radio" name="roomSingle" id="roomBatch" value="roomBatch" lay-filter="roomSingle" title="批量生成房间">
                                    </div>
                                </div>

                                <div class="contentTop-two">
                                    <div class="inputBox">
                                        <div class="inputBox-one2 " >
                                            <div class="layui-inline inputWidth divSingle">
                                                <p>房间号</p>
                                                <span>（必填）</span>
                                                <input style="" type="text" lay-verify="required" name="roomNo" id="roomNo" placeholder="" class="layui-input inputWidth inputSingleRequiredVerify" />
                                            </div>
                                            <div class="layui-inline inputWidth divSingle">
                                                <p>楼层</p>
                                                <span>（必填）</span>
                                                <input  type="text"  name="floor" id="floor" lay-verify="number" placeholder="" class="layui-input inputWidth inputSingleNumberVerify" />
                                            </div>
                                           <div class="layui-inline inputWidth divBatch" style="display:none">
                                                <p>起始楼层</p>
                                                <span>（必填）</span>
                                                <input type="text"  name="floorFrom"  id="floorFrom" placeholder="" class="layui-input inputWidth inputBatchRequiredVerify2" />
                                            </div>
                                            <div class="layui-inline inputWidth divBatch" style="display:none">
                                                <p>结束楼层</p>
                                                <span>（必填）</span>
                                                <input " type="text"  name="floorTo"  id="floorTo" placeholder="" class="layui-input inputWidth inputBatchRequiredVerify2" />
                                            </div>
                                            <div class="layui-inline inputWidth divBatch" style="display:none">
                                                <p>跳过以下楼层</p>
                                                <div class='skipDiv'>
                                                    <input id="excludeFloorNumber" name="excludeFloorNumber" type="checkbox" name="" title="含4" lay-skin="primary" >
                                                </div>
                                            </div>

                                            <div class="layui-inline inputWidth xzfj divSingle">
                                                <p>朝向</p>
                                                <select class="" name="direction" id="direction" lay-filter="direction"  >
                                                    <option value="">朝向</option>
                                                </select>
                                            </div>

                                        </div>
                                        <div class="inputBox-two divBatch" style="display:none">
                                            <div class="layui-inline inputWidth divBatch" style="display:none">
                                                <p>起始房间号</p>
                                                <span>（必填）</span>
                                                <input  type="text" name="roomNoFrom"  id="roomNoFrom" placeholder="" class="layui-input inputWidth inputBatchRequiredVerify" />
                                            </div>
                                            <div class="layui-inline inputWidth divBatch" style="display:none">
                                                <p>结束房间号</p>
                                                <span>（必填）</span>
                                                <input  type="text" name="roomNoTo"  id="roomNoTo" placeholder="" class="layui-input inputWidth inputBatchRequiredVerify" />
                                            </div>
                                            <div class="layui-inline inputWidth divBatch" style="display:none">
                                                <p>跳过以下房号</p>
                                                <div class='skipDiv'>
                                                    <input id="excludeRoomNumber" name="excludeRoomNumber" type="checkbox" name="" title="含4" lay-skin="primary" >
                                                </div>
                                            </div>
                                        </div>
                                        <div class="inputBox-two">
                                            <div class="layui-inline inputWidth">
                                                <p>建筑面积</p>
                                                <input  type="text" name="buildingArea" id="buildingArea" placeholder="" class="layui-input inputWidth" />
                                            </div>
                                            <div class="layui-inline inputWidth">
                                                <p>实用面积</p>
                                                <input  type="text" name="actualArea" id="actualArea"  placeholder="" class="layui-input inputWidth" />
                                            </div>
                                            <div class="layui-inline inputWidth xzfj divBatch" style="display:none">
                                                <p>朝向</p>
                                                <select class="" name="directionBatch" id="directionBatch" lay-filter="directionBatch"  >
                                                    <option value="">朝向</option>
                                                </select>
                                            </div>
                                            <div class="layui-inline inputWidth divSingle">
                                                <p>房号产证名<span class="tag">(请以英文逗号间隔房号)</span></p>
                                                <div id="houseRightNameHtml">
                                                    <input  type="text" name="houseRightName" id="houseRightName"  placeholder="" class="houseRightName layui-input inputWidth" />
                                                    <div class="roomplus" onclick="plusHouseRightName();" >+</div>
                                                </div>

                                            </div>
                                        </div>
                                        <div class="inputBox-four divSingle">
                                            <div class="layui-inline" id="RoomStyle">
                                                <p class="roomstyle-title" >房型</p>

                                                <input type="text" id="roomNumber" style="" name="roomNumber" placeholder="" class="layui-input roomInputStyle" />
                                                <p class="RoomStyle-p" style="">室</p>

                                                <input type="text" id="hallNumber" style="" name="hallNumber" placeholder="" class="layui-input roomInputStyle"  />
                                                <p class="RoomStyle-p" style="">厅</p>

                                                <input type="text" id="toiletNumber" style="" name="toiletNumber" placeholder="" class="layui-input roomInputStyle"  />
                                                <p class="RoomStyle-p" style="">卫</p>

                                                <input type="text" id="balconyNumber" style="" name="balconyNumber" placeholder="" class="layui-input roomInputStyle" />
                                                <p class="RoomStyle-p" style="">阳台</p>

                                                <input type="text" id="kitchenNumber" style="" name="kitchenNumber" placeholder="" class="layui-input roomInputStyle" />
                                                <p class="RoomStyle-p" style="">厨</p>
                                            </div>
                                        </div>
                                    </div>
                                </div>

                                <div class="addRoomContentTop">
                                    <div class="CheckBox2">
                                        <div class="CheckBox-one">
                                            <input id="isLock" name="isLock" type="checkbox" name="" title="锁定" lay-skin="primary" >
                                        </div>

                                        <div class="CheckBox-two">
                                            <input id="isNewHouse" name="isNewHouse" type="checkbox" name="" title="一手房源" lay-skin="primary" >
                                        </div>

                                        <div class="CheckBox-two">
                                            <input id="noPublicRent" name="noPublicRent"  type="checkbox" name="" title="禁止开租" lay-skin="primary">
                                        </div>

                                        <div class="CheckBox-two">
                                            <input id="noPublicSale" name="noPublicSale"  type="checkbox" name="" title="禁止开售" lay-skin="primary">
                                        </div>

                                        <div class="CheckBox-three divSingle">
                                            <input id="isSpecialRoomNo" name="isSpecialRoomNo" type="checkbox" name="" title="特殊房号" lay-skin="primary" >
                                        </div>

                                        <div class="CheckBox-four divSingle">
                                            <input id="isDuplexHouse" name="isDuplexHouse" type="checkbox" name="" title="是否双拼" lay-skin="primary" lay-filter="isDuplexHouse" >
                                        </div>
                                    </div>
                                </div>
                            </div>
                                <div class="roomBtns">
                                    <div id="roomCancel" class="cancelAdd">取消</div>
                                    <div id="roomSave"  class="submitAdd" name="roomSave"  lay-submit lay-filter="roomSave">保存</div>
                                </div>
                            </form>


                    </script>
<script type="text/x-jquery-tmpl" id="houseRightNameTmpl">
                    <div class="houseRightNameTmplContent">
                        <input style="margin-top: -20px !important;" type="text" name="houseRightName" id="houseRightName"  placeholder="" class="houseRightName layui-input inputWidth" />
                        <div class="roomplus" onclick="reduceHouseRightName(this);" >-</div>
                    </div>
</script>

<!-- 新增车位 -->
<script type="text/x-jquery-tmpl" class="addCarportHtml">
                            <form class="layui-form layui-form-pane addCarportForm" action=""  >
                                <div class="addCarportContentTop">
                                    <div class="layui-form-item">
                                        <input type="radio" name="radioCarport" lay-filter="radioCarport" value="roomSingle" title="生成单个" checked>
                                    </div>
                                    <div class="layui-form-item">
                                        <input type="radio" name="radioCarport" lay-filter="radioCarport" value="roomBatch" title="批量生成车位">
                                    </div>
                                </div>
                                <div class="inputBox">
                                    <div class="inputBox-one2 ">
                                        <div class="layui-inline inputWidth divBatch" style="display:none">
                                            <p>前缀</p>
                                            <span></span>
                                            <input   type="text" name="namePrefix" id="namePrefix" placeholder="" class="layui-input inputWidth addCarportInputWidth1" />
                                        </div>
                                        <div class="layui-inline inputWidth divBatch" style="display:none">
                                            <p>起始车位号</p>
                                            <span>（必填）</span>
                                            <input   type="text" name="roomNoFrom" id="roomNoFrom" placeholder="" class="layui-input inputWidth inputBatchRequiredVerify addCarportInputWidth2" />
                                        </div>
                                        <div class="layui-inline inputWidth divBatch" style="display:none">
                                            <p>结束车位号</p>
                                            <span>（必填）</span>
                                            <input   type="text" name="roomNoTo" id="roomNoTo" placeholder="" class="layui-input inputWidth inputBatchRequiredVerify addCarportInputWidth2" />
                                        </div>
                                        <div class="layui-inline inputWidth divSingle " >
                                            <p>车位号</p>
                                            <span>（必填）</span>
                                            <input   lay-verify="required" name="roomNo" id="roomNo" type="text" placeholder="" class="layui-input inputWidth inputSingleRequiredVerify addCarportInputWidth3" />
                                        </div>
                                        <div class="layui-inline inputWidth">
                                            <p>楼层</p>
                                            <span>（必填）</span>
                                            <input   lay-verify="number" name="floor" id="floor"  type="text" placeholder="" class="layui-input inputWidth addCarportInputWidth3" />
                                        </div>
                                        <div class="layui-inline inputWidth divSingle">
                                            <p>车位产证名</p>
                                            <span>（必填）</span>
                                            <input   lay-verify="required" name="houseRightName" id="houseRightName" type="text" placeholder="" class="layui-input inputWidth inputSingleRequiredVerify addCarportInputWidth3" />
                                        </div>
                                    </div>
                                </div>
                                <div class="addCarportTwoBtn">
                                    <div id="carportCancel" class="cancelAdd">取消</div>
                                    <div id="carportSave"  class="submitAdd" name="carportSave"  lay-submit lay-filter="carportSave" >保存</div>
                                </div>
                            </form>


                    </script>




<script type="text/x-jquery-tmpl" id="tdtableListtwoTmplTmpl" length="8">
                    <tr>
                        <td><input type="checkbox" {{= checked}}   roomNo="{{= roomNo}}" roomCode="{{= roomCode}}" name="" class="cbxChooseRoom" lay-skin="primary" lay-filter="cbxChooseRoom"></td>
                        <td>{{= roomNo}}</td>
                        <td>{{= floor}}</td>
                        <td>{{= buildingArea}}</td>
                        <td>{{= houseRightName}}</td>
                        <td>{{= houseType}}</td>
                        <td>{{= isLock}}</td>
                        <td class="nowarp">
                             <div roomCode="{{= roomCode}}" class="tableEdit edit" id="editRoom">编辑</div>
                            <div roomCode="{{= roomCode}}" class="tableEdit edit" id="roomDelete">删除</div>
                        </td>
                    </tr>


</script>

<script type="text/x-jquery-tmpl" id="tdtableListthreeTmplTmpl" length="8">
                    <tr>
                        <td><input type="checkbox" {{= checked}} roomNo="{{= roomNo}}" roomCode="{{= roomCode}}" name="" class="cbxChooseCarport" lay-skin="primary" lay-filter="cbxChooseCarport"></td>
                        <td>{{= roomNo}}</td>
                        <td>{{= floor}}</td>
                        <td>{{= buildingArea}}</td>
                        <td>{{= houseRightName}}</td>
                        <td>{{= houseType}}</td>
                        <td>{{= isLock}}</td>
                        <td class="nowarp">
                            <div roomCode="{{= roomCode}}" class="tableEdit edit" id="editCarport">编辑</div>
                            <div roomCode="{{= roomCode}}" class="tableEdit edit" id="carportDelete">删除</div>
                        </td>
                    </tr>


</script>


<script type="text/x-jquery-tmpl" class="batchEditRoomHtml">
                            <form class="layui-form layui-form-pane batchEditRoomForm" action="" >
                                <div class="batchEditRoomDiv">

                                            <table  class="layui-table" id="batchEditRoomTable">
                                                <thead><tr>
                                                    <th class='roomNo'>房间号</th>
                                                    <th class='houseRightName'>房号产证名</th>
                                                    <th class='roomNo'>修改后房间号</th>
                                                    <th class='houseRightName'>修改后房号产证名</th>
                                                </tr></thead>
                                                <tbody id="batchEditRoomTableBody">
                                                </tbody>

                                            </table>

                                </div>
                                <div  class="transferDown">
                                    <div id="closeBtn" class="cancelAdd" lay-filter="closeBtn">重置</div>
                                    <div id="saveBtn"  class="submitAdd" name="saveBtn"  lay-submit lay-filter="saveBtn" >保存</div>
                                </div>
                            </form>
</script>

<script type="text/x-jquery-tmpl" id="batchEditRoomTableBodyTmpl" length="4">
                <tr>
                    <td class='roomNo' roomCode="{{= roomCode}}">{{= roomNo}}</td>
                    <td class='houseRightName'>{{= houseRightName}}</td>
                    <td class='roomNo'><input type="text" value='' class="batchEditRoomTableBodyText"   /></td>
                    <td class='houseRightName'><input type="text" value='' class="batchEditRoomTableBodyText"   /></td>
                </tr>
</script>