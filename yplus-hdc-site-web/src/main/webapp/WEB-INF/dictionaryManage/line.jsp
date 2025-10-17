<!DOCTYPE html>
<%@ page language="java" contentType="text/html; charset=UTF-8" pageEncoding="UTF-8" %>
<!-- 字典参数-地铁路线 -->
<div>
    <!-- 各种表单选择框 -->
    <div class="app-main-head">
        <el-button v-show="verifyPermissions['hdc.sys-dictionary.geographical-route.edit']" type="danger" size="mini" @click="addLineFormVisible">新增</el-button>
       <%-- <el-button v-show="verifyPermissions['hdc.sys-dictionary.geographical-route.edit']" type="danger" size="mini" @click="editLine">编辑</el-button>
        <el-button v-show="verifyPermissions['hdc.sys-dictionary.geographical-route.edit']" type="danger" size="mini" @click="deleteLine">删除</el-button>
   --%>
    </div>
    <!-- 下方表格 -->
    <div class="app-main-middle">
        <el-table :data="tableLineData" stripe style="width: 100%" size="mini" ref="lineTable">
            <%--<el-table-column prop="lineID" type="selection" width="55" align="center"></el-table-column>--%>
            <el-table-column prop="sequence" label="显示顺序"></el-table-column>
            <el-table-column prop="lineName" label="地铁线路"></el-table-column>
            <el-table-column prop="updateTime" label="更新时间"></el-table-column>

            <el-table-column fixed="right" label="操作" width="100">
                <template slot-scope="scope">
                    <el-button :disabled=!verifyPermissions['hdc.sys-dictionary.geographical-route.edit']
                               type="text" size="mini" @click="editLine(scope.row.lineID)">编辑</el-button>
                    <el-button :disabled=!verifyPermissions['hdc.sys-dictionary.geographical-route.edit']
                               @click="deleteLine(scope.row.lineID)" type="text" size="mini">删除</el-button>
                </template>
            </el-table-column>
        </el-table>

        <el-footer style="text-align: center;margin-top: 10px">
            <!-- 分页 -->
            <el-pagination
                    background
                    @size-change="lineSizeChange"
                    @current-change="lineCurrentChange"
                    :current-page="lineCurrentPage"
                    :page-sizes="[20, 30, 40, 50]"
                    :page-size="linePageSize"
                    layout="total, sizes, prev, pager, next, slot"
                    :total="lineTotal">
                <span class="el-pagination__jump">前往
                            <div class="el-input el-pagination__editor is-in-pagination"><!---->
                                <input type="number" autocomplete="off" min="1" v-model.number="lineToCurrentPage" @change="lineToCurrentPageChange"  max="100" class="el-input__inner">

                            </div>页
                        </span>
                <el-button  size="mini" type="primary" plain  @click=" lineCurrentChange(lineToCurrentPage)"  >确定</el-button>
            </el-pagination>
        </el-footer>
    </div>

    <el-dialog @close="$refs['lineForm'].resetFields()" :close-on-click-modal="false" :title="lineForm.lineID?'编辑地铁线路':'新增地铁线路'" :visible.sync="lineFormVisible">
        <el-form :model="lineForm" :rules="lineCheck" ref="lineForm">
            <el-form-item label="地铁线路" :label-width="formLabelWidth" prop="lineName">
                <el-input v-model="lineForm.lineName" class="width_input"></el-input>
            </el-form-item>
            <el-form-item label="显示排序" :label-width="formLabelWidth" prop="sequence">
                <el-select  placeholder="请选择" v-model="lineForm.sequence">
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
            <el-button @click="lineFormVisible = false">取消</el-button>
            <el-button type="danger" @click="saveOrUpdateLineApi(lineForm)">确定</el-button>
        </div>
    </el-dialog>
</div>