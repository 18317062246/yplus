<%@ page language="java" contentType="text/html; charset=UTF-8" pageEncoding="UTF-8" %>

<el-select style="margin: 0 10px"
           size="mini"
           clearable
           placeholder="城区"
           v-model="businessDistrictID"
           @change="getZoneByBusinessDistrictId(businessDistrictID)">
    <el-option v-for="item in businessDistrictOptions"
               :key="item.businessDistrictID"
               :label="item.businessDistrictName"
               :value="item.businessDistrictID"></el-option>
</el-select>


<el-select style="margin: 0 10px"
           size="mini"
           clearable
           placeholder="片区"
           v-model="zoneID"
           >
    <el-option v-for="item in zoneOptions"
               :key="item.zoneID"
               :label="item.zoneName"
               :value="item.zoneID"></el-option>
</el-select>
