<!DOCTYPE html>
<%@ page language="java" contentType="text/html; charset=UTF-8" pageEncoding="UTF-8" %>
<!-- 字典参数-行政区 -->
<div>
    <!-- 各种表单选择框 -->
    <div class="app-main-head">
        <el-button v-show="verifyPermissions['hdc.sys-dictionary.centa-net-district.edit']"
                   type="danger"
                   size="mini"
                   @click="addDistrictFormVisible">新增</el-button>
    </div>
    <!-- 下方表格 -->
    <div class="app-main-middle">
        <el-table :data="tableData" stripe style="width: 100%" size="mini">
            <el-table-column prop="districtID" label="编号"></el-table-column>
            <el-table-column prop="districtName" label="行政区"></el-table-column>
            <el-table-column prop="sequence" label="显示顺序"></el-table-column>
            <el-table-column prop="showInWeb" label="官网显示" :formatter="showInWebFormat"></el-table-column>
            <el-table-column prop="updateTime" label="更新时间"></el-table-column>
            <el-table-column fixed="right" label="操作" width="100">
                <template slot-scope="scope">
                    <el-button :disabled=!verifyPermissions['hdc.sys-dictionary.centa-net-district.edit']
                               @click="editDistrict(scope.row.districtID)" type="text" size="mini">编辑</el-button>
                    <el-button :disabled=!verifyPermissions['hdc.sys-dictionary.centa-net-district.edit']
                               @click="deleteDistrict(scope.row.districtID)" type="text" size="mini">删除</el-button>
                </template>
            </el-table-column>
        </el-table>
        <el-footer style="text-align: center;margin-top: 10px">
            <!-- 分页 -->
            <el-pagination
                    background
                    @size-change="handleSizeChange"
                    @current-change="handleCurrentChange"
                    :current-page="districtCurrentPage"
                    :page-sizes="[20, 30, 40, 50]"
                    :page-size="districtPageSize"
                    layout="total, sizes, prev, pager, next, slot"
                    :total="districtTotal">
                <span class="el-pagination__jump">前往
                            <div class="el-input el-pagination__editor is-in-pagination"><!---->
                                <input type="number" autocomplete="off" min="1" v-model.number="districtToCurrentPage" @change="districtToCurrentPageChange"   class="el-input__inner">

                            </div>页
                        </span>
                <el-button  size="mini" type="primary" plain  @click=" handleCurrentChange(districtToCurrentPage)"  >确定</el-button>
            </el-pagination>
        </el-footer>
    </div>
    <el-dialog @close="$refs['districtForm'].resetFields()" :close-on-click-modal="false" :title="districtForm.districtID?'编辑行政区':'新增行政区'" :visible.sync="districtFormVisible">
        <el-form :model="districtForm" :rules="districtCheck" ref="districtForm">
            <el-form-item label="行政区名称" label-width="110px" prop="districtName">
                <el-input v-model="districtForm.districtName" class="width_input"></el-input>
            </el-form-item>
            <el-form-item label="行政区经度" label-width="110px" prop="longitudes" class="longitudes_latitudes">
                <el-input type="number" v-model="districtForm.longitudes"></el-input>
            </el-form-item>
            <el-form-item label="行政区纬度" label-width="110px" prop="latitudes" class="longitudes_latitudes">
                <el-input type="number" v-model="districtForm.latitudes"></el-input>
                <el-link type="primary" target="_blank" href="http://api.map.baidu.com/lbsapi/getpoint/index.html">获取百度坐标</el-link>
            </el-form-item>

            <el-form-item label="可选项" label-width="110px">
                <el-checkbox v-model="districtForm.showInWeb">是否官网显示</el-checkbox>
            </el-form-item>
            <el-form-item label="显示排序" label-width="110px" prop="sequence">
                <el-select  placeholder="请选择" v-model="districtForm.sequence">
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
            <el-button @click="districtFormVisible = false">取消</el-button>
            <el-button type="danger" @click="saveOrUpdateDistrictApi(districtForm)">确定</el-button>
        </div>
    </el-dialog>
</div>