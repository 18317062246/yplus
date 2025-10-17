<!DOCTYPE html>
<%@ page language="java" contentType="text/html; charset=UTF-8" pageEncoding="UTF-8" %>
<%@ taglib prefix="c" uri="http://java.sun.com/jsp/jstl/core" %>
<!-- 字典参数-住宅片区 -->
<div>
    <!-- 各种表单选择框 -->
    <div class="app-main-head">
        <el-button v-show="verifyPermissions['hdc.sys-dictionary.street.edit']"
                   type="danger"
                   size="mini"
                   @click="addStreetFormVisible">新增</el-button>
        <div class="head-div">
            <el-select v-model="streetSelectQ" size="mini" class="head-div-select">
                <el-option label="街道" value="jd"></el-option>
                <el-option label="城区" value="xzq"></el-option>
            </el-select>
            <el-input v-model="inputStreetContent" placeholder="请输入内容" size="mini" class="head-div-input"></el-input>
            <el-button type="danger" size="mini" @click="streetSearch">搜索</el-button>
        </div>
    </div>
    <!-- 下方表格 -->
    <div class="app-main-middle">
        <el-table :data="tableStreetData" stripe style="width: 100%" size="mini">
            <el-table-column prop="streetID" label="编号"></el-table-column>
            <el-table-column prop="streetName" label="街道"></el-table-column>
            <el-table-column prop="businessDistrictName" label="城区"></el-table-column>
            <el-table-column prop="departmentName" label="归属部门"></el-table-column>
            <el-table-column prop="updateTime" label="更新时间"></el-table-column>
            <el-table-column prop="sequence" label="显示顺序"></el-table-column>
            <el-table-column fixed="right" label="操作" width="100">
                <template slot-scope="scope">
                    <el-button :disabled=!verifyPermissions['hdc.sys-dictionary.street.edit']
                               type="text" size="mini" @click="editStreet(scope.row.streetID)">编辑</el-button>
                    <el-button :disabled=!verifyPermissions['hdc.sys-dictionary.street.edit']
                               @click="deleteStreetApi(scope.row.streetID)" type="text" size="mini">删除</el-button>
                </template>
            </el-table-column>
        </el-table>
        <el-footer style="text-align: center;margin-top: 10px">
            <!-- 分页 -->
            <el-pagination
                    background
                    @size-change="streetSizeChange"
                    @current-change="streetCurrentChange"
                    :current-page="streetCurrentPage"
                    :page-sizes="[20, 30, 40, 50]"
                    :page-size="streetPageSize"
                    layout="total, sizes, prev, pager, next, slot"
                    :total="streetTotal">
                <span class="el-pagination__jump">前往
                            <div class="el-input el-pagination__editor is-in-pagination"><!---->
                                <input type="number" autocomplete="off" min="1" v-model.number="streetToCurrentPage" @change="streetToCurrentPageChange"   class="el-input__inner">

                            </div>页
                        </span>
                <el-button  size="mini" type="primary" plain  @click=" streetCurrentChange(streetToCurrentPage)"  >确定</el-button>

            </el-pagination>
        </el-footer>
    </div>

    <el-dialog @close="$refs['streetForm'].resetFields()" :close-on-click-modal="false" :title="regionsForm.streetID?'编辑街道':'新增街道'" :visible.sync="addFormStreet">
        <el-form :model="streetForm" ref="streetForm" :rules="streetCheck">
            <el-form-item label="街道" :label-width="formLabelWidth" prop="streetName">
                <el-input v-model="regionsForm.streetName" class="width_input"></el-input>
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
                <el-select  placeholder="请选择" v-model="streetForm.sequence">
                    <el-option
                            v-for="item in sequenceOptions"
                            :key="item.value"
                            :label="item.label"
                            :value="item.value">
                    </el-option>
                </el-select>
            </el-form-item>
            <el-form-item label="四至坐标集" :label-width="formLabelWidth" >
                <el-input type="textarea"  v-model="streetForm.mapPoints" :rows="6" class="width_input"></el-input>
            </el-form-item>

        </el-form>
        <div slot="footer" style="text-align: center">
            <el-button @click="addFormStreet = false">取消</el-button>
            <el-button type="danger" @click="saveOrUpdateStreetApi(streetForm)">确定</el-button>
        </div>
    </el-dialog>

</div>