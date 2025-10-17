<%@ page language="java" contentType="text/html; charset=UTF-8" pageEncoding="UTF-8" %>
<el-aside style="width: 64px;background-color: #FFFFFF">
    <div>
        <ul>
            <li class="el-menu-item" v-for="(item, index) in menus" :key="index">
                <template v-if="item.menus && item.menus.length > 0">
                    <el-popover visible-arrow="false" placement="right-start" trigger="hover">
                        <div class="test" style="min-width: 200px;max-width: 250px">
                            <ul>
                                <li :class="{hoverStyle: pickedIndex == index}"
                                    v-for="(m, index) in item.menus"
                                    :key="index"
                                    @click="jumpUrl(item.navigationName, item.domainName, m.menuUrl)"
                                    @mouseenter="hoverEven(index)">
                                    <div class="menuItem">{{m.menuName}}</div>
                                </li>
                            </ul>
                        </div>
                        <div slot="reference">
                            <div class="el-icon-collection" style="font-size: 18px !important" :class="{iconStyle: [...item.navigationName].length ===3}" ></div>
                            <div class="menu-title" :class="{navigationName: [...item.navigationName].length ===3}">{{item.navigationName}}</div>
                        </div>
                    </el-popover>
                </template>
                <template v-else>
                    <div class="el-icon-collection" style="font-size: 18px !important"></div>
                    <el-tooltip class="item" effect="light" :content="item.navigationName" placement="right">
                        <div class="menu-title" @click="jumpUrl(item.navigationName, item.domainName, item.navigationUrl)">{{item.navigationName}}</div>
                    </el-tooltip>
                </template>
            </li>
        </ul>
    </div>
</el-aside>