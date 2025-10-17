<%@ page language="java" contentType="text/html; charset=UTF-8" pageEncoding="UTF-8" %>


<%--展示户型图--%>
<script type="text/x-jquery-tmpl" class="layoutPicViewHtml">
    <img id="imgPicView" src="">
</script>

<%--上传户型图--%>
<script type="text/x-jquery-tmpl" class="layoutPicUploadHtml">
    <form class="layui-form layui-form-pane layoutPicUploadHtmlForm" action="" >
        <div >
            <div id="layoutPicUploadBuildingName"></div>
            <div id="uploadPic" >上传图片</div>
        </div>
        <div class="divPic">
            <img class="layui-upload-img" id="imgPic"/>
        </div>
        <div class="layoutPicUploadDiv">
            <input id="roomNumber" lay-verify="required" cname="室" name="roomNumber" type="text" placeholder="" class="layui-input inputWidthSmall"/>
            <p class="square">室</p>
            <input id="hallNumber" name="hallNumber" type="text" placeholder="" class="layui-input inputWidthSmall"/>
            <p class="square">厅</p>
            <input id="toiletNumber" name="toiletNumber" type="text" placeholder="" class="layui-input inputWidthSmall"/>
            <p class="square">卫</p>
            <input id="balconyNumber" name="balconyNumber" type="text" placeholder="" class="layui-input inputWidthSmall"/>
            <p class="square">阳台</p>
        </div>
        <input id="houseTypeName" name="houseTypeName" cname="户型名称" lay-verify="required" type="text" placeholder="户型名称" class="layui-input inputWidthLarge"/>
        <input id="shareArea" name="shareArea" type="text" placeholder="分摊面积" class="layui-input inputWidthLarge"/>
        <input id="buildingArea" name="buildingArea" type="text" placeholder="建筑面积" class="layui-input inputWidthLarge"/>
        <input id="actualArea" name="actualArea" type="text" placeholder="实用面积" class="layui-input inputWidthLarge"/>
        <div class="picUploadSubmitDiv">
             <div  id="btnlayoutPicUploadClose" name="btnlayoutPicUploadClose" class="cancelAdd" >取 消 </div>
             <div class="submitAdd" lay-submit_ext=""  lay-submit name="btnlayoutPicUploadEdit" id="btnlayoutPicUploadEdit" lay-filter="btnlayoutPicUploadEdit" >提 交 </div>
        </div>
    </form>

</script>

<!-- 户型图关联 -->
<script type="text/x-jquery-tmpl" class="layoutPicHtml" >
            <form class="layui-form layui-form-pane bindimageForm" action="" >
                <div class="selectBox">
                    <div class="layui-form-item">
                        <label class="layui-form-label borderNone">户型类别</label>
                        <div class="layui-input-block selectHousemodeltypeDiv" >
                            <select name="selectHousemodeltype" id="selectHousemodeltype" lay-verify="required" lay-filter="selectHousemodeltype">
                            </select>
                        </div>
                    </div>
                    <div class="layui-form-item selectRoomTypePackage">
                        <label class="layui-form-label borderNone">房型</label>
                        <div class="layui-input-block selectRoomTypeDiv">
                            <select name="selectRoomType" id="selectRoomType" lay-verify="required"  lay-filter="selectRoomType">
                                        <option value="-1">全部</option>
                                        <option value="1">一室</option>
                                        <option value="2">二室</option>
                                        <option value="3">三室</option>
                                        <option value="4">四室</option>
                                        <option value="5">五室</option>
                                        <option value="6">六室</option>
                                        <option value="7">七室</option>
                                        <option value="8">八室</option>
                            </select>
                        </div>
                    </div>
                    <div class="selectBoxBtns">
                        <div id="selectSearch">查询</div>
                        <div id="selectUpload">上传户型图</div>
                    </div>
                </div>

                <div class="layoutSelectImg">
                    <div class="layoutImg-top" id="layoutImg-top">
                    </div>


                    <div class="clearStyle"></div>
                    <div class="layoutBtns">
                        <div id="layoutPicCancel" class="cancelAdd">取消</div>
                        <div class="submitAdd" id="layoutPicSave" name="layoutPicSave"   lay-submit lay-filter="layoutPicSave">保存</div>
                    </div>

                </div>
            </form>
        </script>

<!-- 批量编辑 -->
<script type="text/x-jquery-tmpl" class="batchEditHtml" >
            <form action="" class="layui-form layui-form-pane batchEditForm"  screen-scroll-box="">
                <table border="0" cellspacing="0" cellpadding="0" class="tb_addSchool">
                    <tr>
                        <td>

                            <div class="layui-form-item">
                                <label class="layui-form-label flexStyle" >建筑面积<p class="required-fields">（必填）</p></label>
                                <div class="layui-input-block">
                                    <input type="text" id="buildingArea" name="buildingArea" maxlength="10" value="" lay-verify="number" placeholder="请输入面积(m²)..." autocomplete="off" class="layui-input">
                                </div>
                            </div>
                        </td>
                        <td>
                            <div class="layui-form-item">
                                <label class="layui-form-label flexStyle" >实用面积<p class="required-fields">（必填）</p></label>
                                <div class="layui-input-block">
                                    <input type="text" id="actualArea" name="actualArea" maxlength="10" value="" lay-verify="number" placeholder="请输入面积(m²)..." autocomplete="off" class="layui-input">
                                </div>
                            </div>
                        </td>
                    </tr>
                    <tr>

                    </tr>
                </table>
                <div class="batchEditSubmitDiv" >
                    <button id="btnClose" class="cancelAdd"  >取 消 </button>
                    <button class="submitAdd" lay-submit_ext=""  lay-submit name="batchedit" id="batchedit" lay-filter="batchedit" >提 交 </button>
                </div>
            </form>
        </script>
<script id="tmplImage" type="text/x-jquery-tmpl">

                        <div class="layoutCard-one tmplImageDiv"  houseTypeImgID="{{= houseTypeImgID}}" id="layoutCard-one">
                            <div class="layoutCardImg">
                                <div class="imgDiv"><img  src="{{= imageUrl}}"></div>
                                <p class="layoutFont">房型：{{= roomNumber}}</p>
                            </div>
                            <img path="{{= imageUrl}}" class="imgBig" src="/static/img/look.png"/>
                        </div>

</script>


<script id="tmpl1" type="text/x-jquery-tmpl">
    <tr>
        <td class="checkFirst"><input type="checkbox" lay-skin="primary" name="rowCheckRoom" lay-filter="rowCheckRoom"/></td>
    　　 <td>{{= floor}}</td>
    　　 {{tmpl($data) '#tmpl2'}}
    </tr>
</script>
<script id="tmpl2" type="type/x-jquery-tmpl">

    {{each(i,room) rooms}} <td><input column="{{= room.column}}" roomCode="{{= room.roomCode}}" class="cellCheckRoom" name="cellCheckRoom" type="checkbox" lay-skin="primary" lay-filter="cellCheckRoom"/><span class="roomSpan"> {{if room.isJump==true}}<a href="{{= room.jumpUrl}}" class="jump">{{= room.roomNo}}</a>{{else}}{{= room.roomNo}}{{/if}} </span><span class="roomSpan">{{= room.buildingArea}}m²</span>{{if room.isHouseTypeImgLinked==true}}<span roomCode="{{= room.roomCode}}" class="edit viewImage ">查看户型图</span>{{else}}<span  class="edit viewImage " style="visibility: hidden;">查看户型图</span>{{/if}}</td>  {{/each}}
</script>


<script id="tmpl3" type="text/x-jquery-tmpl">
    <tr>
        <th class="checkFirst"><input type="checkbox" lay-skin="primary" name="allCheckRoom" lay-filter="allCheckRoom"/></th>
        <th>楼层</th>
    　　 {{tmpl($data) '#tmpl4'}}
    </tr>
</script>
<script id="tmpl4" type="type/x-jquery-tmpl">

    {{each(i,room) rooms}} <th><input column="{{= room.column}}" roomCode="{{= room.roomCode}}" type="checkbox" lay-skin="primary" name="columnCheckRoom" lay-filter="columnCheckRoom"/><span class="roomSpan">房号</span><span class="roomSpan">面积</span><span  class="edit viewImage " style="visibility: hidden;">查看户型图</span></th>  {{/each}}
</script>