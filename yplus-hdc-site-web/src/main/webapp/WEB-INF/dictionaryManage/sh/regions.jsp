<!DOCTYPE html>
<%@ page language="java" contentType="text/html; charset=UTF-8" pageEncoding="UTF-8" %>
<%@ taglib prefix="c" uri="http://java.sun.com/jsp/jstl/core" %>
<!-- 字典参数-住宅片区 -->
<div>
    <!-- 各种表单选择框 -->
    <div class="app-main-head">
        <el-button v-show="verifyPermissions['hdc.sys-dictionary.region.edit']"
                   type="danger"
                   size="mini"
                   @click="addRegionsFormVisible">新增</el-button>
        <div class="head-div">
            <el-select v-model="regionsSelectQ" size="mini" class="head-div-select">
                <el-option label="片区" value="dlPq"></el-option>
                <el-option label="城区" value="xzq"></el-option>
            </el-select>
            <el-input v-model="inputRegionsContent" placeholder="请输入内容" size="mini" class="head-div-input"></el-input>
            <el-button type="danger" size="mini" @click="regionsSearch">搜索</el-button>
        </div>
    </div>
    <!-- 下方表格 -->
    <div class="app-main-middle">
        <el-table :data="tableRegionsData" stripe style="width: 100%" size="mini">
            <el-table-column prop="zoneID" label="编号"></el-table-column>
            <el-table-column prop="zoneName" label="片区"></el-table-column>
            <el-table-column prop="businessDistrictName" label="城区"></el-table-column>
            <el-table-column prop="departmentName" label="归属部门"></el-table-column>
            <el-table-column prop="updateTime" label="更新时间"></el-table-column>
            <el-table-column prop="sequence" label="显示顺序"></el-table-column>
            <el-table-column fixed="right" label="操作" width="100">
                <template slot-scope="scope">
                    <el-button :disabled=!verifyPermissions['hdc.sys-dictionary.region.edit']
                               type="text" size="mini" @click="editRegions(scope.row.zoneID)">编辑</el-button>
                    <el-button :disabled=!verifyPermissions['hdc.sys-dictionary.region.edit']
                               @click="deleteRegionsApi(scope.row.zoneID)" type="text" size="mini">删除</el-button>
                </template>
            </el-table-column>
        </el-table>
        <el-footer style="text-align: center;margin-top: 10px">
            <!-- 分页 -->
            <el-pagination
                    background
                    @size-change="redionsSizeChange"
                    @current-change="redionsCurrentChange"
                    :current-page="regionsCurrentPage"
                    :page-sizes="[20, 30, 40, 50]"
                    :page-size="regionsPageSize"
                    layout="total, sizes, prev, pager, next, slot"
                    :total="regionsTotal">
                <span class="el-pagination__jump">前往
                            <div class="el-input el-pagination__editor is-in-pagination"><!---->
                                <input type="number" autocomplete="off" min="1" v-model.number="regionsToCurrentPage" @change="regionsToCurrentPageChange"   class="el-input__inner">

                            </div>页
                        </span>
                <el-button  size="mini" type="primary" plain  @click=" redionsCurrentChange(regionsToCurrentPage)"  >确定</el-button>

            </el-pagination>
        </el-footer>
    </div>

    <el-dialog @close="$refs['regionsForm'].resetFields()" :close-on-click-modal="false" :title="regionsForm.zoneID?'编辑片区':'新增片区'" :visible.sync="addFormRegions">
        <el-form :model="regionsForm" ref="regionsForm" :rules="regionsCheck">
            <el-form-item label="片区" :label-width="formLabelWidth" prop="zoneName">
                <el-input v-model="regionsForm.zoneName" class="width_input"></el-input>
            </el-form-item>
            <el-form-item label="城区" :label-width="formLabelWidth" prop="businessDistrictID">
                <el-select clearable placeholder="城区" v-model="regionsForm.businessDistrictID">
                    <el-option v-for="item in districtDistrictOptions"
                               :key="item.businessDistrictID"
                               :label="item.businessDistrictName"
                               :value="item.businessDistrictID">

                    </el-option>
                </el-select>
            </el-form-item>
            <el-form-item label="显示排序" :label-width="formLabelWidth" prop="sequence">
                <el-select  placeholder="请选择" v-model="regionsForm.sequence">
                    <el-option
                            v-for="item in sequenceOptions"
                            :key="item.value"
                            :label="item.label"
                            :value="item.value">
                    </el-option>
                </el-select>
            </el-form-item>
            <el-form-item label="四至坐标集" :label-width="formLabelWidth" >
                <el-input type="textarea"  v-model="regionsForm.mapPoints" :rows="6" class="width_input"></el-input>
            </el-form-item>

        </el-form>
        <div slot="footer" style="text-align: center">
            <el-button @click="addFormRegions = false">取消</el-button>
            <el-button type="danger" @click="saveOrUpdateRegionsApi(regionsForm)">确定</el-button>
        </div>
    </el-dialog>

</div>