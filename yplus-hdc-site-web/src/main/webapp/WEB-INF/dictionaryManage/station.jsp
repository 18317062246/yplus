<!DOCTYPE html>
<%@ page language="java" contentType="text/html; charset=UTF-8" pageEncoding="UTF-8" %>
<!-- 字典参数-地铁站点 -->
<div>
    <!-- 各种表单选择框 -->
    <div class="app-main-head">
        <el-button v-show="verifyPermissions['hdc.sys-dictionary.subway-station.edit']" type="danger" size="mini" @click="addStationFormVisible">新增</el-button>
        <el-button v-show="verifyPermissions['hdc.sys-dictionary.subway-station.edit']" type="danger" size="mini" @click="editStation">编辑</el-button>
        <el-button v-show="verifyPermissions['hdc.sys-dictionary.subway-station.edit']" type="danger" size="mini" @click="deleteStation">删除</el-button>
    </div>

    <div class="app-main-middle">
        <el-radio-group v-model="radioStationValue" size="mini" @change="radioStationChange">
            <el-radio label="0">全部</el-radio>
            <el-radio v-for="item in lineOptions" :key="item.lineID" :label="item.lineID">{{item.lineName}}</el-radio>
        </el-radio-group>
    </div>

    <!-- 下方表格 -->
    <div class="app-main-middle">
        <el-table :data="tableStationData" stripe style="width: 100%" size="mini" ref="stationTable">
            <el-table-column prop="stationID" type="selection" width="55" align="center"></el-table-column>
            <el-table-column prop="lineName" label="地铁线路"></el-table-column>
            <el-table-column prop="stationName" label="地铁站点"></el-table-column>
            <el-table-column prop="longitudes" label="经度"></el-table-column>
            <el-table-column prop="latitudes" label="纬度"></el-table-column>
            <el-table-column prop="updateTime" label="更新时间"></el-table-column>
            <el-table-column prop="sequence" label="显示顺序"></el-table-column>
        </el-table>
        <el-footer style="text-align: center;margin-top: 10px">
            <!-- 分页 -->
            <el-pagination
                    background
                    @size-change="stationSizeChange"
                    @current-change="stationCurrentChange"
                    :current-page="stationCurrentPage"
                    :page-sizes="[20, 30, 40, 50]"
                    :page-size="stationPageSize"
                    layout="total, sizes, prev, pager, next, slot"
                    :total="stationTotal">
                <span class="el-pagination__jump">前往
                            <div class="el-input el-pagination__editor is-in-pagination"><!---->
                                <input type="number" autocomplete="off" min="1" v-model.number="stationToCurrentPage" @change="stationToCurrentPageChange"  max="100" class="el-input__inner">

                            </div>页
                        </span>
                <el-button  size="mini" type="primary" plain  @click=" stationCurrentChange(stationToCurrentPage)"  >确定</el-button>
            </el-pagination>
        </el-footer>
    </div>
        <el-dialog @close="$refs['stationForm'].resetFields()" :close-on-click-modal="false" :title="stationForm.stationID?'编辑地铁站点':'新增地铁站点'" :visible.sync="stationFormVisible">
            <el-form :model="stationForm" :rules="stationCheck" ref="stationForm">
                <el-form-item label="站点名称" :label-width="formLabelWidth" prop="stationName">
                    <el-input v-model="stationForm.stationName" class="width_input"></el-input>
                </el-form-item>
                <el-form-item label="地铁线路" :label-width="formLabelWidth" prop="lineID">
                    <el-select clearable placeholder="请选择" v-model="stationForm.lineID">
                        <el-option v-for="item in lineOptions"
                                   :key="item.lineID"
                                   :label="item.lineName"
                                   :value="item.lineID">
                        </el-option>
                    </el-select>
                </el-form-item>
                <el-form-item label="显示排序" :label-width="formLabelWidth" prop="sequence">
                    <el-select  placeholder="请选择" v-model="stationForm.sequence">
                        <el-option
                                v-for="item in sequenceOptions"
                                :key="item.value"
                                :label="item.label"
                                :value="item.value">
                        </el-option>
                    </el-select>
                </el-form-item>
                <el-form-item label="行政区" :label-width="formLabelWidth" prop="districtID">
                    <el-select clearable placeholder="行政区" v-model="stationForm.districtID" @change="getGScopeByDistrictId(stationForm.districtID)">
                        <el-option v-for="item in districtOptions"
                                   :key="item.districtID"
                                   :label="item.districtName"
                                   :value="item.districtID">
                        </el-option>
                    </el-select>
                </el-form-item>
                <el-form-item label="板块" :label-width="formLabelWidth" prop="gscopeID">
                    <el-select clearable placeholder="板块" v-model="stationForm.gscopeID">
                        <el-option v-for="item in gScopeOptions"
                                   :key="item.gscopeID"
                                   :label="item.gscopeName"
                                   :value="item.gscopeID">

                        </el-option>
                    </el-select>
                </el-form-item>
                <el-form-item label="经度" :label-width="formLabelWidth" prop="longitudes" class="longitudes_latitudes">
                    <el-input type="number" v-model="stationForm.longitudes"></el-input>
                </el-form-item>
                <el-form-item label="纬度" :label-width="formLabelWidth" prop="latitudes" class="longitudes_latitudes">
                    <el-input type="number" v-model="stationForm.latitudes"></el-input>
                    <el-link type="primary" target="_blank" href="http://api.map.baidu.com/lbsapi/getpoint/index.html">获取百度坐标</el-link>
                </el-form-item>
            </el-form>
            <div slot="footer" style="text-align: center">
                <el-button @click="stationFormVisible = false">取消</el-button>
                <el-button type="danger" @click="saveOrUpdateStationApi(stationForm)">确定</el-button>
            </div>
        </el-dialog>
</div>