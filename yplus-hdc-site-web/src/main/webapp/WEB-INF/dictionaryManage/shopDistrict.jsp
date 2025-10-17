<!DOCTYPE html>
<%@ page language="java" contentType="text/html; charset=UTF-8" pageEncoding="UTF-8" %>
<!-- 字典参数-工商铺战区 -->
<div>
    <!-- 各种表单选择框 -->
    <div class="app-main-head">
        <el-button v-show="verifyPermissions['hdc.sys-dictionary.shop-district.edit']"
                   type="danger"
                   size="mini"
                   @click="addShopDistrictFormVisible">新增</el-button>
    </div>
    <!-- 下方表格 -->
    <div class="app-main-middle">
        <el-table :data="tableShopDistrictData" stripe style="width: 100%" size="mini">
            <el-table-column prop="shopDistrictID" label="编号"></el-table-column>
            <el-table-column prop="shopDistrictName" label="商铺战区"></el-table-column>
            <el-table-column prop="sequence" label="显示顺序"></el-table-column>
            <el-table-column prop="updateTime" label="更新时间"></el-table-column>
            <el-table-column fixed="right" label="操作" width="100">
                <template slot-scope="scope">
                    <el-button :disabled=!verifyPermissions['hdc.sys-dictionary.shop-district.edit']
                               @click="editShopDistrict(scope.row.shopDistrictID)" type="text" size="mini">编辑</el-button>
                    <el-button :disabled=!verifyPermissions['hdc.sys-dictionary.shop-district.edit']
                               @click="deleteShopDistrict(scope.row.shopDistrictID)" type="text" size="mini">删除</el-button>
                </template>
            </el-table-column>
        </el-table>
        <el-footer style="text-align: center;margin-top: 10px">
            <!-- 分页 -->
            <el-pagination
                    background
                    @size-change="shopDistrictSizeChange"
                    @current-change="shopDistrictCurrentChange"
                    :current-page="shopDistrictCurrentPage"
                    :page-sizes="[20, 30, 40, 50]"
                    :page-size="shopDistrictPageSize"
                    layout="total, sizes, prev, pager, next, slot"
                    :total="shopDistrictTotal">
                <span class="el-pagination__jump">前往
                            <div class="el-input el-pagination__editor is-in-pagination"><!---->
                                <input type="number" autocomplete="off" min="1" v-model.number="shopDistrictToCurrentPage" @change="shopDistrictToCurrentPageChange" class="el-input__inner">

                            </div>页
                     </span>
                <el-button  size="mini" type="primary" plain  @click=" shopDistrictCurrentChange(shopDistrictToCurrentPage)"  >确定</el-button>
            </el-pagination>
        </el-footer>
    </div>
    <el-dialog @close="$refs['shopDistrictForm'].resetFields()" :close-on-click-modal="false" :title="shopDistrictForm.shopDistrictID?'编辑商铺战区':'新增商铺战区'" :visible.sync="shopDistrictFormVisible">
        <el-form :model="shopDistrictForm" :rules="shopDistrictCheck" ref="shopDistrictForm">
            <el-form-item label="商铺战区名称" label-width="110px" prop="shopDistrictName">
                <el-input v-model="shopDistrictForm.shopDistrictName" class="width_input"></el-input>
            </el-form-item>
            <el-form-item label="显示排序" label-width="110px" prop="sequence">
                <el-select  placeholder="请选择" v-model="shopDistrictForm.sequence">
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
            <el-button @click="shopDistrictFormVisible = false">取消</el-button>
            <el-button type="danger" @click="saveOrUpdateShopDistrictApi(shopDistrictForm)">确定</el-button>
        </div>
    </el-dialog>
</div>