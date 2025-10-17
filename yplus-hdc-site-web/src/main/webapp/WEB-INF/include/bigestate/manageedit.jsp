<%@ page language="java" contentType="text/html; charset=UTF-8" pageEncoding="UTF-8" %>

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

<script type="text/x-jquery-tmpl" id="estateAddressTmpl">
                                    <div class="layui-inline">
                                        <div class="flexStyle"><p id="lableTop">楼盘地址：</p><p id="lableTop" class="required-fields">（必填）</p></div>
                                        <div class="plusLeft">
                                        <input type="text" name="detailAddress" id="detailAddress" placeholder="" lay-verify="required"
                                                class="detailAddress layui-input block-input"/>
                                        </div>
                                        <div class="plus" onclick="reduceEstateAddress(this);" >-</div>
                                    </div>
</script>

<script type="text/x-jquery-tmpl" class="addDetailAddressHtml">
 <form class="layui-form" action="">
    <input lay-verify="required" name="inputAddDetailAddress" id="name="inputAddDetailAddress""  class="layui-input inputAddDetailAddress" placeholder="请输入需要添加的地址"></input>
    <div class="saveBtnLarge" name="btnAddDetailAddress" id="btnAddDetailAddress" lay-submit lay-filter="btnAddDetailAddress">提交</div>
 </form>

</script>