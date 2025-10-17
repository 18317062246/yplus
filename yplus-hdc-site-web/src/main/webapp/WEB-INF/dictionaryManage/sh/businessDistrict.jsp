<!DOCTYPE html>
<%@ page language="java" contentType="text/html; charset=UTF-8" pageEncoding="UTF-8" %>
<!-- 字典参数-住宅战区 -->
<div>
    <!-- 各种表单选择框 -->
    <div class="app-main-head">
        <el-button v-show="verifyPermissions['hdc.sys-dictionary.district-type.edit']" type="danger" size="mini" @click="addBusinessDistrictFormVisible">新增</el-button>
    </div>
    <!-- 下方表格 -->
    <div class="app-main-middle">
        <el-table :data="tableBusinessDistrictData" stripe style="width: 100%" size="mini">
            <el-table-column prop="businessDistrictID" label="编号"></el-table-column>
            <el-table-column prop="businessDistrictName" label="城区"></el-table-column>
<%--            <el-table-column prop="longitudes" label="经度"></el-table-column>
            <el-table-column prop="latitudes" label="纬度"></el-table-column>--%>
            <el-table-column prop="sequence" label="显示顺序"></el-table-column>
            <el-table-column prop="updateTime" label="更新时间"></el-table-column>
            <el-table-column fixed="right" label="操作" width="100">
                <template slot-scope="scope">
                    <el-button :disabled=!verifyPermissions['hdc.sys-dictionary.district-type.edit']
                               @click="editBusinessDistrict(scope.row.businessDistrictID)" type="text" size="mini">编辑</el-button>
                    <el-button :disabled=!verifyPermissions['hdc.sys-dictionary.district-type.edit']
                               @click="deleteBusinessDistrict(scope.row.businessDistrictID)" type="text" size="mini">删除</el-button>
                </template>
            </el-table-column>
        </el-table>
        <el-footer style="text-align: center;margin-top: 10px">
            <!-- 分页 -->
            <el-pagination
                    background
                    @size-change="businessDistrictSizeChange"
                    @current-change="businessDistrictCurrentChange"
                    :current-page="currentPage"
                    :page-sizes="[20, 30, 40, 50]"
                    :page-size="pageSize"
                    layout="total, sizes, prev, pager, next, slot"
                    :total="businessDistrictTotal">
                <span class="el-pagination__jump">前往
                            <div class="el-input el-pagination__editor is-in-pagination"><!---->
                                <input type="number" autocomplete="off" min="1" v-model.number="toCurrentPage" @change="toCurrentPageChange" class="el-input__inner">

                            </div>页
                        </span>
                <el-button  size="mini" type="primary" plain  @click=" businessDistrictCurrentChange(toCurrentPage)"  >确定</el-button>
            </el-pagination>
        </el-footer>
    </div>
    <el-dialog @close="$refs['businessDistrictForm'].resetFields()" :close-on-click-modal="false" :title="businessDistrictForm.businessDistrictID?'编辑城区':'新增城区'" :visible.sync="businessDistrictFormVisible">
        <el-form :model="businessDistrictForm" ref="businessDistrictForm" :rules="businessDistrictCheck">
            <el-form-item label="城区名称" :label-width="formLabelWidth" prop="businessDistrictName">
                <el-input v-model="businessDistrictForm.businessDistrictName" class="width_input"></el-input>
            </el-form-item>
<%--            <el-form-item label="房源类型" :label-width="formLabelWidth" prop="districtTypes">
                <el-select  placeholder="请选择"
                            v-model="businessDistrictForm.districtTypes"
                            multiple
                            collapse-tags>
                    <el-option
                            v-for="item in districtTypes"
                            :key="item.itemID"
                            :label="item.itemName"
                            :value="item.itemID">
                    </el-option>
                </el-select>
            </el-form-item>--%>
            <el-form-item label="显示排序" :label-width="formLabelWidth"  prop="sequence">
                <el-select  placeholder="请选择" v-model="businessDistrictForm.sequence">
                    <el-option
                            v-for="item in sequenceOptions"
                            :key="item.value"
                            :label="item.label"
                            :value="item.value">
                    </el-option>
                </el-select>
            </el-form-item>
        </el-form>
        <div slot="footer" style="text-align: center">
            <el-button @click="businessDistrictFormVisible = false">取消</el-button>
            <el-button type="danger" @click="saveOrUpdateBusinessDistrictApi(businessDistrictForm)">确定</el-button>
        </div>
    </el-dialog>
</div>