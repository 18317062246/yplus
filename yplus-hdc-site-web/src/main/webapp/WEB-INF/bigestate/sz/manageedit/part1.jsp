<%@ page language="java" contentType="text/html; charset=UTF-8" pageEncoding="UTF-8" %>
<div class="layui-inline urbanRow">
    <div class="flexStyle widthLeft" >
        <p id="lableTop" >住宅战区：</p><p id="lableTop" class="required-fields">（必填）</p>
    </div>
    <select class="selects" name="webDistrictID" id="webDistrictID" lay-verify="required"
            lay-filter="webDistrictID">
        <option value="">住宅战区</option>
    </select>
    <div class="flexStyle widthRight" >
        <p id="lableTop-two" >住宅片区：</p><p id="lableTop" class="required-fields">（必填）</p>
    </div>
    <select class="selects" name="zoneID" id="zoneID" lay-verify="required"
            lay-filter="zoneID">
        <option value="">住宅片区</option>
    </select>
</div>
<div class="layui-inline urbanRow">
    <div class="flexStyle widthLeft" >
        <p id="lableTop" >商铺战区：</p><p id="lableTop" class="required-fields">（必填）</p>
    </div>
    <select class="selects" name="shopDistrictID" id="shopDistrictID" lay-verify="required"
            lay-filter="shopDistrictID">
        <option value="">商铺战区</option>
    </select>
    <div class="flexStyle widthRight" >
        <p id="lableTop-two" >商铺片区：</p><p id="lableTop" class="required-fields">（必填）</p>
    </div>
    <select class="selects" name="shopZoneID" id="shopZoneID" lay-verify="required"
            lay-filter="shopZoneID">
        <option value="">商铺片区</option>
    </select>
</div>
<div class="layui-inline urbanRow">
    <div class="flexStyle widthLeft" >
        <p id="lableTop" >写字楼战区：</p><p id="lableTop" class="required-fields">（必填）</p>
    </div>
    <select class="selects" name="officeDistrictID" id="officeDistrictID" lay-verify="required"
            lay-filter="officeDistrictID">
        <option value="">写字楼战区</option>
    </select>
    <div class="flexStyle widthRight" >
        <p id="lableTop-two" >写字楼片区：</p><p id="lableTop" class="required-fields">（必填）</p>
    </div>
    <select class="selects" name="officeZoneID" id="officeZoneID" lay-verify="required"
            lay-filter="officeZoneID">
        <option value="">写字楼片区</option>
    </select>
</div>