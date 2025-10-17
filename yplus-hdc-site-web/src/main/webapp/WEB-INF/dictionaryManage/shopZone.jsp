<!DOCTYPE html>
<%@ page language="java" contentType="text/html; charset=UTF-8" pageEncoding="UTF-8" %>
<%@ taglib prefix="c" uri="http://java.sun.com/jsp/jstl/core" %>
<!-- 字典参数-工商铺片区 -->
<div>
    <!-- 各种表单选择框 -->
    <div class="app-main-head">
        <el-button v-show="verifyPermissions['hdc.sys-dictionary.shop-region.edit']"
                   type="danger"
                   size="mini"
                   @click="addShopZoneFormVisible">新增</el-button>
        <div class="head-div">
            <el-select v-model="shopZoneSelectQ" size="mini" class="head-div-select">
                <el-option label="商铺片区" value="gspPq"></el-option>
                <el-option label="商铺战区" value="gspZq"></el-option>
            </el-select>
            <el-input v-model="inputShopZoneContent" placeholder="请输入内容" size="mini" class="head-div-input"></el-input>
            <el-button type="danger" size="mini" @click="shopZoneSearch">搜索</el-button>
        </div>
    </div>
    <!-- 下方表格 -->
    <div class="app-main-middle">
        <el-table :data="tableShopZoneData" stripe style="width: 100%" size="mini">
            <el-table-column prop="shopZoneID" label="编号"></el-table-column>
            <el-table-column prop="shopZoneName" label="商铺片区"></el-table-column>
            <el-table-column prop="shopDistrictName" label="商铺战区"></el-table-column>
            <el-table-column prop="updateTime" label="更新时间"></el-table-column>
            <el-table-column prop="sequence" label="显示顺序"></el-table-column>
            <el-table-column fixed="right" label="操作" width="100">
                <template slot-scope="scope">
                    <el-button :disabled=!verifyPermissions['hdc.sys-dictionary.shop-region.edit']
                               type="text" size="mini" @click="editShopZone(scope.row.shopZoneID)">编辑</el-button>
                    <el-button :disabled=!verifyPermissions['hdc.sys-dictionary.shop-region.edit']
                               @click="deleteShopZone(scope.row.shopZoneID)" type="text" size="mini">删除</el-button>
                </template>
            </el-table-column>
        </el-table>
        <el-footer style="text-align: center;margin-top: 10px">
            <!-- 分页 -->
            <el-pagination
                    background
                    @size-change="shopZoneSizeChange"
                    @current-change="shopZoneCurrentChange"
                    :current-page="shopZoneCurrentPage"
                    :page-sizes="[20, 30, 40, 50]"
                    :page-size="shopZonePageSize"
                    layout="total, sizes, prev, pager, next, slot"
                    :total="shopZoneTotal">
                <span class="el-pagination__jump">前往
                            <div class="el-input el-pagination__editor is-in-pagination"><!---->
                                <input type="number" autocomplete="off" min="1" v-model.number="shopZoneToCurrentPage" @change="shopZoneToCurrentPageChange"   class="el-input__inner">

                            </div>页
                        </span>
                <el-button  size="mini" type="primary" plain  @click=" shopZoneCurrentChange(shopZoneToCurrentPage)"  >确定</el-button>
            </el-pagination>
        </el-footer>
    </div>

    <el-dialog @close="$refs['shopZoneForm'].resetFields()" :close-on-click-modal="false" :title="shopZoneForm.shopZoneID?'编辑商铺片区':'新增商铺片区'" :visible.sync="shopZoneFormVisible">
        <el-form :model="shopZoneForm" ref="shopZoneForm" :rules="shopZoneCheck">
            <el-form-item label="商铺片区" :label-width="formLabelWidth" prop="shopZoneName">
                <el-input v-model="shopZoneForm.shopZoneName" class="width_input"></el-input>
            </el-form-item>
            <el-form-item label="商铺战区" :label-width="formLabelWidth" prop="shopDistrictID">
                <el-select clearable placeholder="商铺战区" v-model="shopZoneForm.shopDistrictID">
                    <el-option v-for="item in shopDistrictOptions"
                               :key="item.shopDistrictID"
                               :label="item.shopDistrictName"
                               :value="item.shopDistrictID"></el-option>
                </el-select>
            </el-form-item>
            <el-form-item label="显示排序" :label-width="formLabelWidth" prop="sequence">
                <el-select  placeholder="请选择" v-model="shopZoneForm.sequence">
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
            <el-button @click="shopZoneFormVisible = false">取消</el-button>
            <el-button type="danger" @click="saveOrUpdateShopZoneApi(shopZoneForm)">确定</el-button>
        </div>
    </el-dialog>

</div>