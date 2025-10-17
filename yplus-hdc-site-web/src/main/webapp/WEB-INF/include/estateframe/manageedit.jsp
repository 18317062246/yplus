<%@ page language="java" contentType="text/html; charset=UTF-8" pageEncoding="UTF-8"%>
<script type="text/x-jquery-tmpl" id="estateAliasTmpl">
                                    <div class="layui-inline">
                                        <p id="lableTop">楼盘别名：</p>
                                        <div class="plusLeft">
                                            <input type="text" name="estateAlias"   placeholder=""
                                                   class="estateAlias layui-input block-input"/>
                                        </div>
                                        <div class="plus" onclick="reduceEstateAlias(this)" >-</div>
                                    </div>
</script>



<script type="text/x-jquery-tmpl" id="portConfigurationTmpl">
                                <div class="layui-inline marginRight">
                                    <p>{{= enumItemName}}</p>
                                    <input id="portConfiguration{{= enumItemID}}" value="{{= value}}" name="portConfiguration{{= enumItemID}}" type="text" placeholder="" class="layui-input inputWidth"/>
                                </div>
</script>

<script type="text/x-jquery-tmpl" class="addDetailAddressHtml">
 <form class="layui-form" action="">
    <input lay-verify="required" name="inputAddDetailAddress" id="name="inputAddDetailAddress""  class="layui-input inputAddDetailAddress" placeholder="请输入需要添加的地址"></input>
    <div class="saveBtnLarge" name="btnAddDetailAddress" id="btnAddDetailAddress" lay-submit lay-filter="btnAddDetailAddress">提交</div>
 </form>

</script>


