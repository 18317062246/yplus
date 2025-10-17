<!DOCTYPE html>
<%@ page language="java" contentType="text/html; charset=UTF-8" pageEncoding="UTF-8" %>
<%@ taglib prefix="c" uri="http://java.sun.com/jsp/jstl/core" %>
<!-- 字典参数-板块 -->
<div>
    <!-- 各种表单选择框 -->
    <div class="app-main-head">
        <el-button v-show="verifyPermissions['hdc.sys-dictionary.geographical-plate.edit']" type="danger" size="mini" @click="addBlockFormVisible">新增</el-button>
        <div class="head-div">
            <el-select v-model="blockSelectQ" size="mini" class="head-div-select">
                <el-option label="板块" value="bk"></el-option>
                <el-option label="行政区" value="xzq"></el-option>
            </el-select>
            <el-input v-model="inputBlockContent" placeholder="请输入内容" size="mini" class="head-div-input"></el-input>
            <el-button type="danger" size="mini" @click="blockSearch">搜索</el-button>
        </div>
    </div>
    <!-- 下方表格 -->
    <div class="app-main-middle">
        <el-table :data="tableBlockData" stripe style="width: 100%" size="mini">
            <el-table-column prop="gscopeID" label="编号"></el-table-column>
            <el-table-column prop="gscopeName" label="板块名称">
                <template slot-scope="tableBlockData">
                    <el-button type="text" size="mini" @click="editBlock(tableBlockData.row.gscopeID, 1)">{{tableBlockData.row.gscopeName}}</el-button>
                </template>
            </el-table-column>
            <el-table-column prop="districtName" label="行政区"></el-table-column>
            <el-table-column prop="sequence" label="显示顺序"></el-table-column>
            <el-table-column prop="showInWeb" label="官网显示" :formatter="showInWebFormat"></el-table-column>
            <el-table-column prop="updateTime" label="更新时间"></el-table-column>
            <el-table-column fixed="right" label="操作" width="100">
                <template slot-scope="scope">
                    <el-button :disabled=!verifyPermissions['hdc.sys-dictionary.geographical-plate.edit']
                               type="text" size="mini" @click="editBlock(scope.row.gscopeID, 0)">编辑</el-button>
                    <el-button :disabled=!verifyPermissions['hdc.sys-dictionary.geographical-plate.edit']
                               @click="deleteBlock(scope.row.gscopeID)" type="text" size="mini">删除</el-button>
                </template>
            </el-table-column>
        </el-table>
        <el-footer style="text-align: center;margin-top: 10px">
            <!-- 分页 -->
            <el-pagination
                    background
                    @size-change="blockSizeChange"
                    @current-change="blockCurrentChange"
                    :current-page="blockCurrentPage"
                    :page-sizes="[20, 30, 40, 50]"
                    :page-size="blockPageSize"
                    layout="total, sizes, prev, pager, next, slot"
                    :total="blockTotal">
                <span class="el-pagination__jump">前往
                            <div class="el-input el-pagination__editor is-in-pagination"><!---->
                                <input type="number" autocomplete="off" min="1" v-model.number="blockToCurrentPage"  @change="blockToCurrentPageChange" class="el-input__inner">

                            </div>页
                        </span>
                <el-button  size="mini" type="primary" plain  @click=" blockCurrentChange(blockToCurrentPage)"  >确定</el-button>
            </el-pagination>
        </el-footer>
    </div>

    <el-dialog :close-on-click-modal="false" title="查看板块详情" :visible.sync="blockDetail">
        <el-form :model="blockForm">
            <el-descriptions :column="2" size="mini" border>
                <el-descriptions-item>
                    <template slot="label">板块</template>
                    {{blockForm.gscopeName}}
                </el-descriptions-item>
                <el-descriptions-item>
                    <template slot="label">行政区</template>
                    {{blockForm.districtName}}
                </el-descriptions-item>
                <el-descriptions-item>
                    <template slot="label">经度</template>
                    {{blockForm.longitudes}}
                </el-descriptions-item>
                <el-descriptions-item>
                    <template slot="label">纬度</template>
                    {{blockForm.latitudes}}
                </el-descriptions-item>
                <el-descriptions-item>
                    <template slot="label">是否官网显示</template>
                    {{blockForm.showInWebString}}
                </el-descriptions-item>
            </el-descriptions>
            <el-descriptions :column="1" size="mini" border>
                <el-descriptions-item>
                    <template slot="label">地图围栏坐标</template>
                    <el-input type="textarea" v-model="blockForm.mapPoints" disabled></el-input>
                </el-descriptions-item>
            </el-descriptions>
        </el-form>
    </el-dialog>

    <el-dialog @close="$refs['blockForm'].resetFields()" :close-on-click-modal="false" :title="blockForm.gscopeID?'编辑板块':'新增板块'" :visible.sync="blockFormVisible">
        <el-form :model="blockForm" ref="blockForm" :rules="blockCheck">
            <el-form-item label="板块名称" :label-width="formLabelWidth" prop="gscopeName">
                <el-input v-model="blockForm.gscopeName" class="width_input"></el-input>
            </el-form-item>
            <el-form-item label="行政区名称" :label-width="formLabelWidth" prop="districtID">
                <el-select clearable placeholder="行政区" v-model="blockForm.districtID">
                    <el-option v-for="item in districtOptions" :key="item.districtID" :label="item.districtName" :value="item.districtID"></el-option>
                </el-select>
            </el-form-item>
            <el-form-item label="板块经度" :label-width="formLabelWidth" prop="longitudes" class="longitudes_latitudes">
                <el-input type="number" v-model="blockForm.longitudes"></el-input>
            </el-form-item>
            <el-form-item label="板块纬度" :label-width="formLabelWidth" prop="latitudes" class="longitudes_latitudes">
                <el-input type="number" v-model="blockForm.latitudes"></el-input>
                <el-link type="primary" target="_blank" href="http://api.map.baidu.com/lbsapi/getpoint/index.html">获取百度坐标</el-link>
            </el-form-item>
            <el-form-item label="可选项" :label-width="formLabelWidth">
                <el-checkbox v-model="blockForm.showInWeb">是否官网显示</el-checkbox>
            </el-form-item>
            <el-form-item label="显示排序" :label-width="formLabelWidth" prop="sequence">
                <el-select placeholder="请选择" v-model="blockForm.sequence" >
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
            <el-button @click="blockFormVisible = false">取消</el-button>
            <el-button type="danger" @click="saveOrUpdateBlockApi(blockForm)">确定</el-button>
        </div>
    </el-dialog>
</div>