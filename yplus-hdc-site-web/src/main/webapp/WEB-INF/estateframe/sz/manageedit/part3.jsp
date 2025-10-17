<%@ page language="java" contentType="text/html; charset=UTF-8" pageEncoding="UTF-8" %>
<div class="flexStyle"><p class="lableTop">住宅片区：</p><p class="lableTop required-fields">（必填）</p></div>
<select class="selects" name="zoneID" id="zoneID" lay-verify="required"    lay-filter="zoneID">
    <option value="">住宅片区</option>
</select>
<div class="flexStyle"><p class="lableTop">商铺片区：</p><p class="lableTop required-fields">（必填）</p></div>
<select class="selects" name="shopZoneID" id="shopZoneID"   lay-verify="required"  lay-filter="shopZoneID">
    <option value="">商铺片区</option>
</select>
<div class="flexStyle"><p class="lableTop">写字楼片区：</p><p class="lableTop required-fields">（必填）</p></div>
<select class="selects" name="officeZoneID" id="officeZoneID"  lay-verify="required"   lay-filter="officeZoneID">
    <option value="">写字楼片区</option>
</select>