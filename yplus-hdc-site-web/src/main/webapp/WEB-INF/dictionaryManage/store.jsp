<!DOCTYPE html>
<%@ page language="java" contentType="text/html; charset=UTF-8" pageEncoding="UTF-8" %>
<!-- 字典参数-门店 -->
<div>
    <!-- 各种表单选择框 -->
    <div class="app-main-head">
        <el-button type="danger" size="mini" @click="addStoreFormVisible()">新增门店</el-button>
        <div class="head-div">
            <el-select v-model="storeSelectQ" size="mini" class="head-div-select">
                <el-option label="门店" value="md"></el-option>
                <el-option label="板块" value="bk"></el-option>
                <el-option label="行政区" value="xzq"></el-option>
            </el-select>
            <el-input v-model="inputStoreContent" placeholder="请输入内容" size="mini" class="head-div-input"></el-input>
            <el-button type="danger" size="mini" @click="storeSearch">搜索</el-button>
        </div>
    </div>
    <!-- 下方表格 -->
    <div class="app-main-middle">
        <el-table :data="tableStoreData" stripe style="width: 100%" size="mini">
            <el-table-column prop="storeName" label="门店">
                <template slot-scope="scope">
                    <el-button type="text" size="mini" @click="seeStoreDetail(scope.row.storeID)">{{scope.row.storeName}}</el-button>
                </template>
            </el-table-column>
            <el-table-column prop="districtName" label="所属行政区"></el-table-column>
            <el-table-column prop="gscopeName" label="板块"></el-table-column>
            <el-table-column prop="storeAddress" label="地址"></el-table-column>
            <el-table-column prop="storeTEL" label="电话"></el-table-column>
            <el-table-column prop="updateTime" label="更新时间"></el-table-column>
            <el-table-column fixed="right" label="操作" width="100">
                <template slot-scope="scope">
                    <el-button type="text" size="mini" @click="editStore(scope.row.storeID)">编辑</el-button>
                    <el-button @click="deleteStore(scope.row.storeID)" type="text" size="mini">删除</el-button>
                </template>
            </el-table-column>
        </el-table>
        <el-footer style="text-align: center;margin-top: 10px">
            <!-- 分页 -->
            <el-pagination
                    background
                    @size-change="storeSizeChange"
                    @current-change="storeCurrentChange"
                    :current-page="currentPage"
                    :page-sizes="[20, 30, 40, 50]"
                    :page-size="pageSize"
                    layout="total, sizes, prev, pager, next, jumper"
                    :total="storeTotal">
            </el-pagination>
        </el-footer>
    </div>
    <el-dialog @close="$refs['storeForm'].resetFields()" :close-on-click-modal="false" :title="storeForm.storeID?'编辑门店':'新增门店'" :visible.sync="storeFormVisible">
        <el-form :model="storeForm" :rules="storeCheck" ref="storeForm">
            <el-row type="flex">
                <el-col>
                    <el-form-item label="门店名称" :label-width="formLabelWidth" prop="storeName">
                        <el-input v-model="storeForm.storeName" class="width_input"></el-input>
                    </el-form-item>
                </el-col>
                <el-col>
                    <el-form-item label="门店电话" :label-width="formLabelWidth">
                        <el-input v-model="storeForm.storeTEL" style="width: 200px"></el-input>
                    </el-form-item>
                </el-col>
            </el-row>
            <el-row type="flex">
                <el-col>
                    <el-form-item label="行政区" :label-width="formLabelWidth" prop="districtID">
                        <el-select clearable placeholder="行政区" v-model="storeForm.districtID" style="width: 200px"
                                   @change="getGScopeByDistrictId(storeForm.districtID)">
                            <el-option v-for="item in districtOptions" :key="item.districtID" :label="item.districtName" :value="item.districtID"></el-option>
                        </el-select>
                    </el-form-item>
                </el-col>
                <el-col>
                    <el-form-item label="板块" :label-width="formLabelWidth" prop="gscopeID">
                        <el-select clearable placeholder="请选择" v-model="storeForm.gscopeID" style="width: 200px">
                            <el-option v-for="item in gScopeOptions" :key="item.gscopeID" :label="item.gscopeName" :value="item.gscopeID"></el-option>
                        </el-select>
                    </el-form-item>
                </el-col>
            </el-row>
            <el-row type="flex">
                <el-col>
                    <el-form-item label="经度" :label-width="formLabelWidth" prop="longitudes">
                        <el-input type="number" v-model="storeForm.longitudes" style="width: 200px"></el-input>
                    </el-form-item>
                </el-col>
                <el-col>
                    <el-form-item label="纬度" :label-width="formLabelWidth" prop="latitudes">
                        <el-input type="number" v-model="storeForm.latitudes" style="width: 200px"></el-input>
                        <el-link type="primary" target="_blank" href="http://api.map.baidu.com/lbsapi/getpoint/index.html">获取百度坐标</el-link>
                    </el-form-item>
                </el-col>
            </el-row>

            <el-row type="flex">
                <el-col>
                    <el-form-item label="主营小区" :label-width="formLabelWidth">
                        <el-select
                                v-model="storeForm.estateIds"
                                multiple
                                collapse-tags
                                filterable
                                remote
                                reserve-keyword
                                placeholder="请输入主营小区"
                                :remote-method="remoteEstateMethod"
                                :loading="loading" style="width: 300px">
                            <el-option
                                    v-for="estate in estateOptions"
                                    :key="estate.estateID"
                                    :label="estate.estateName"
                                    :value="estate.estateID">
                            </el-option>
                        </el-select>
                    </el-form-item>
                </el-col>
            </el-row>

            <el-row>
                <el-col>
                    <el-form-item label="运营状态" :label-width="formLabelWidth">
                        <el-select v-model="storeForm.status" clearable placeholder="请选择" style="width: 200px">
                            <el-option v-for="item in storeStatus" :key="item.value" :label="item.label" :value="item.value"></el-option>
                        </el-select>
                    </el-form-item>
                </el-col>
                <el-col v-if="${keyBoxState}">
                    <el-form-item label="钥匙箱状态" :label-width="formLabelWidth">
                        <el-select v-model="storeForm.centaBoxSwitch" clearable placeholder="请选择" style="width: 200px">
                            <el-option v-for="item in centaBoxSwitchOptions" :key="item.value" :label="item.label" :value="item.value"></el-option>
                        </el-select>
                    </el-form-item>
                </el-col>

            </el-row>

            <el-row type="flex">
                <el-col>
                    <el-form-item label="门店地址" :label-width="formLabelWidth" prop="storeAddress">
                        <el-input v-model="storeForm.storeAddress"></el-input>
                    </el-form-item>
                </el-col>
            </el-row>

            <el-row type="flex">
                <el-col>
                    <el-form-item label="门店简介" :label-width="formLabelWidth">
                        <el-input type="textarea" placeholder="请输入内容" v-model="storeForm.storeInfo" maxlength="500" show-word-limit></el-input>
                    </el-form-item>
                </el-col>
            </el-row>

            <el-row type="flex">
                <el-col>
                    <el-form-item label="门店荣誉" :label-width="formLabelWidth">
                        <el-input type="textarea" placeholder="请输入内容" v-model="storeForm.storeHonor" maxlength="500" show-word-limit></el-input>
                    </el-form-item>
                </el-col>
            </el-row>
        </el-form>
        <div slot="footer" style="text-align: center">
            <el-button @click="storeFormVisible = false">取消</el-button>
            <el-button type="danger" @click="saveOrUpdateStoreApi(storeForm)">确定</el-button>
        </div>
    </el-dialog>
    <el-dialog :close-on-click-modal="false" title="查看门店详情" :visible.sync="seeStoreDetailVisible">
        <el-descriptions :column="2" size="mini" border>
            <el-descriptions-item>
                <template slot="label">门店名称</template>
                {{storeForm.storeName}}
            </el-descriptions-item>
            <el-descriptions-item>
                <template slot="label">门店电话</template>
                {{storeForm.storeTEL}}
            </el-descriptions-item>
            <el-descriptions-item>
                <template slot="label">行政区</template>
                {{storeForm.districtName}}
            </el-descriptions-item>
            <el-descriptions-item>
                <template slot="label">板块</template>
                {{storeForm.gscopeName}}
            </el-descriptions-item>
            <el-descriptions-item>
                <template slot="label">经度</template>
                {{storeForm.longitudes}}
            </el-descriptions-item>
            <el-descriptions-item>
                <template slot="label">纬度</template>
                {{storeForm.latitudes}}
            </el-descriptions-item>
            <el-descriptions-item>
                <template slot="label">运营状态</template>
                {{storeForm.statusString}}
            </el-descriptions-item>
            <el-descriptions-item v-if="${keyBoxState}">
                <template slot="label">钥匙箱状态</template>
                {{storeForm.centaBoxSwitchString}}
            </el-descriptions-item>
            <el-descriptions-item>
                <template slot="label">主营小区</template>
                {{storeForm.houseListString}}
            </el-descriptions-item>
            <el-descriptions-item>
                <template slot="label">门店简介</template>
                {{storeForm.storeInfo}}
            </el-descriptions-item>
            <el-descriptions-item>
                <template slot="label">门店荣誉</template>
                {{storeForm.storeHonor}}
            </el-descriptions-item>
            <el-descriptions-item>
                <template slot="label">门店地址</template>
                {{storeForm.storeAddress}}
            </el-descriptions-item>
        </el-descriptions>
    </el-dialog>

</div>