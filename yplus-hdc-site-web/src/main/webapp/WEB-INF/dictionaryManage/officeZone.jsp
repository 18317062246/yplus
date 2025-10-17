<!DOCTYPE html>
<%@ page language="java" contentType="text/html; charset=UTF-8" pageEncoding="UTF-8" %>
<%@ taglib prefix="c" uri="http://java.sun.com/jsp/jstl/core" %>
<!-- 字典参数-写字楼片区 -->
<div>
    <!-- 各种表单选择框 -->
    <div class="app-main-head">
        <el-button v-show="verifyPermissions['hdc.sys-dictionary.office-region.edit']"
                   type="danger"
                   size="mini"
                   @click="addOfficeZoneFormVisible">新增</el-button>
        <div class="head-div">
            <el-select v-model="officeZoneSelectQ" size="mini" class="head-div-select">
                <el-option label="写字楼片区" value="xzlPq"></el-option>
                <el-option label="写字楼战区" value="xzlZq"></el-option>
            </el-select>
            <el-input v-model="inputOfficeZoneContent" placeholder="请输入内容" size="mini" class="head-div-input"></el-input>
            <el-button type="danger" size="mini" @click="officeZoneSearch">搜索</el-button>
        </div>
    </div>
    <!-- 下方表格 -->
    <div class="app-main-middle">
        <el-table :data="tableOfficeZoneData" stripe style="width: 100%" size="mini">
            <el-table-column prop="officeZoneID" label="编号"></el-table-column>
            <el-table-column prop="officeZoneName" label="写字楼片区"></el-table-column>
            <el-table-column prop="officeDistrictName" label="写字楼战区"></el-table-column>
            <el-table-column prop="updateTime" label="更新时间"></el-table-column>
            <el-table-column prop="sequence" label="显示顺序"></el-table-column>
            <el-table-column fixed="right" label="操作" width="100">
                <template slot-scope="scope">
                    <el-button :disabled=!verifyPermissions['hdc.sys-dictionary.office-region.edit']
                               type="text" size="mini" @click="editOfficeZone(scope.row.officeZoneID)">编辑</el-button>
                    <el-button :disabled=!verifyPermissions['hdc.sys-dictionary.office-region.edit']
                               @click="deleteOfficeZone(scope.row.officeZoneID)" type="text" size="mini">删除</el-button>
                </template>
            </el-table-column>
        </el-table>
        <el-footer style="text-align: center;margin-top: 10px">
            <!-- 分页 -->
            <el-pagination
                    background
                    @size-change="officeZoneSizeChange"
                    @current-change="officeZoneCurrentChange"
                    :current-page="officeZoneCurrentPage"
                    :page-sizes="[20, 30, 40, 50]"
                    :page-size="officeZonePageSize"
                    layout="total, sizes, prev, pager, next, slot"
                    :total="officeZoneTotal">
                 <span class="el-pagination__jump">前往
                            <div class="el-input el-pagination__editor is-in-pagination"><!---->
                                <input type="number" autocomplete="off" min="1" v-model.number="officeZoneToCurrentPage" @change="officeZoneToCurrentPageChange"  class="el-input__inner">

                            </div>页
                     </span>
                <el-button  size="mini" type="primary" plain  @click=" officeZoneCurrentChange(officeZoneToCurrentPage)"  >确定</el-button>
            </el-pagination>
        </el-footer>
    </div>

    <el-dialog @close="$refs['officeZoneForm'].resetFields()" :close-on-click-modal="false" :title="officeZoneForm.officeZoneID?'编辑写字楼片区':'新增写字楼片区'" :visible.sync="addFormOfficeZone">
        <el-form :model="officeZoneForm" ref="officeZoneForm" :rules="officeZoneCheck">
            <el-form-item label="写字楼片区" :label-width="formLabelWidth" prop="officeZoneName">
                <el-input v-model="officeZoneForm.officeZoneName" class="width_input"></el-input>
            </el-form-item>
            <el-form-item label="写字楼战区" :label-width="formLabelWidth" prop="officeDistrictID">
                <el-select clearable placeholder="写字楼战区" v-model="officeZoneForm.officeDistrictID">
                    <el-option v-for="item in officeDistrictOptions"
                               :key="item.officeDistrictID"
                               :label="item.officeDistrictName"
                               :value="item.officeDistrictID"></el-option>
                </el-select>
            </el-form-item>
            <el-form-item label="显示排序" :label-width="formLabelWidth" prop="sequence">
                <el-select  placeholder="请选择" v-model="officeZoneForm.sequence">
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
            <el-button @click="addFormOfficeZone = false">取消</el-button>
            <el-button type="danger" @click="saveOrUpdateOfficeZoneApi(officeZoneForm)">确定</el-button>
        </div>
    </el-dialog>

</div>