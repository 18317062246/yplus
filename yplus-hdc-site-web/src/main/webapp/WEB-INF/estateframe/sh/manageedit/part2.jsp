<%@ page language="java" contentType="text/html; charset=UTF-8" pageEncoding="UTF-8" %>
<div class="flexStyle"><p class="lableTop">城区：</p><p class="lableTop required-fields">（必填）</p></div>
<select class="selects" name="webDistrictID" lay-verify="required"   id="webDistrictID"
        lay-filter="webDistrictID">
    <option value="">城区</option>
</select>


<div  >
    <div class="flexStyle"><p class="lableTop">商铺战区：</p><p class="lableTop required-fields">（必填）</p></div>
    <select class="selects" name="shopDistrictID"   id="shopDistrictID"
            lay-filter="shopDistrictID">
        <option value="">商铺战区</option>
    </select>
    <div class="flexStyle"><p class="lableTop">写字楼战区：</p><p class="lableTop required-fields">（必填）</p></div>
    <select class="selects" name="officeDistrictID"   id="officeDistrictID"
            lay-filter="officeDistrictID">
        <option value="">写字楼战区</option>
    </select>
</div>

<div class="flexStyle"><p class="lableTop">街道：</p></div>
<select class="selects" name="streetID"   id="streetID"
        lay-filter="streetID">
    <option value="">街道</option>
</select>