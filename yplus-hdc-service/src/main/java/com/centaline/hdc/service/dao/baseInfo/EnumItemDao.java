package com.centaline.hdc.service.dao.baseInfo;

import cn.hutool.core.collection.CollectionUtil;
import com.baomidou.dynamic.datasource.annotation.DS;
import com.centaline.hdc.entity.po.baseInfo.AuthorizedUserPo;
import com.centaline.hdc.entity.po.enumItem.ORMEnumItemIDPo;
import com.centaline.hdc.service.impl.IBaseDao;
import com.centaline.hdc.service.utils.AuthUserUtils;
import com.centaline.hdc.entity.constants.HDCEnumConstants;
import com.centaline.hdc.entity.dto.ResultCode;
import com.centaline.hdc.entity.po.criteria.EnumItemCriteria;
import com.centaline.hdc.entity.po.criteria.EnumItemRelationCriteria;
import com.centaline.hdc.entity.po.enumItem.EnumItemPo;
import com.centaline.hdc.entity.po.enumItem.EnumItemRelationPo;
import com.centaline.hdc.service.mapper.EnumItemMapper;
import lombok.extern.slf4j.Slf4j;
import org.springframework.cache.annotation.Cacheable;
import org.springframework.stereotype.Component;
import org.springframework.util.CollectionUtils;

import javax.annotation.Resource;
import java.util.Date;
import java.util.HashMap;
import java.util.List;
import java.util.Map;

@Slf4j
@Component
@DS("hdc")
public class EnumItemDao implements IBaseDao<EnumItemPo, Integer> {
    @Resource
    private EnumItemMapper enumItemMapper;
    @Resource
    private AuthUserUtils authUserUtils;

    /**
     * 获取所有枚举类
     */

    /**
     * 获取所有枚举类
     */
    @Cacheable(value = "getAllOptionEnumItemCache")
    public HashMap<String, Integer> getAllOptionEnumItemCache() {
        EnumItemCriteria search = new EnumItemCriteria();
        HashMap<String, Integer> result = new HashMap<String, Integer>();
        search.setIsShow(false);
        List<EnumItemPo> resultList = enumItemMapper.searchByCriteria(search);
        if (resultList != null && !CollectionUtils.isEmpty(resultList)) {
            for (EnumItemPo item : resultList) {
                if (item.getEnumName().equals(HDCEnumConstants.FUNCTION_MODULE) ||
                        item.getEnumName().equals(HDCEnumConstants.OPERTION_ITEM) ||
                        item.getEnumName().equals(HDCEnumConstants.OPERTION_TYPE)) {

                    result.put(item.getEnumName() + item.getItemNo(), item.getItemID());
                }
            }
        }
        return result;
    }

    @Override
    public EnumItemPo insert(EnumItemPo t) {
        t.setUpdateTime(new Date());
        AuthorizedUserPo authorizedUserPo= authUserUtils.getCurrentUserInfo();
        t.setUserNo(authorizedUserPo.getUserNo());
        t.setUserName(authorizedUserPo.getUserName());
        t.setCreateTime(new Date());
        Integer result = enumItemMapper.insert(t);
        return result > 0 ? t : null;
    }

    @Override
    public Integer markForDelete(Integer id) {
        return enumItemMapper.markForDelete(id);
    }

    @Override
    public Integer updateById(EnumItemPo t) {
        t.setUpdateTime(new Date());
        AuthorizedUserPo authorizedUserPo= authUserUtils.getCurrentUserInfo();
        t.setUserNo(authorizedUserPo.getUserNo());
        t.setUserName(authorizedUserPo.getUserName());
        return enumItemMapper.updateById(t);
    }

    @Override
    public EnumItemPo getById(Integer id) {
        return enumItemMapper.getById(id);
    }

    /**
     * 获取多个
     */
    public List<EnumItemPo> getByIds(List<Integer> ids) {
        return enumItemMapper.getByIds(ids);
    }
    /**
     * 批量插入
     */
    public Boolean batchInsert(List<EnumItemPo> enumItemList) {
        if (CollectionUtils.isEmpty(enumItemList)) {
            return false;
        }
        AuthorizedUserPo authorizedUserPo= authUserUtils.getCurrentUserInfo();
        for (EnumItemPo item : enumItemList) {
            item.setUserName(authorizedUserPo.getUserName());
            item.setUserNo(authorizedUserPo.getUserNo());
            item.setUpdateTime(new Date());
            enumItemMapper.insert(item);
        }
        return true;
    }

    /**
     * 搜索枚举项
     */
    public List<EnumItemPo> searchByCriteria(EnumItemCriteria search) {
        List<EnumItemPo> resultList = enumItemMapper.searchByCriteria(search);
        return resultList;
    }

    /**
     * 批量更新和删除
     */
    public Boolean batchDeleteAndUpdate(List<EnumItemPo> updateEnumItemList, List<Integer> deleteIds) {

        try {
            if (!CollectionUtils.isEmpty(deleteIds)) {
                enumItemMapper.batchDelete(deleteIds);
            }
            AuthorizedUserPo authorizedUserPo= authUserUtils.getCurrentUserInfo();
            if (!CollectionUtils.isEmpty(updateEnumItemList)) {
                for (EnumItemPo item : updateEnumItemList) {
                    item.setUpdateTime(new Date());
                    item.setUserNo(authorizedUserPo.getUserNo());
                    item.setUserName(authorizedUserPo.getUserName());
                    enumItemMapper.updateById(item);
                }
            }
        } catch (Exception ex) {
            log.error("batchDeleteAndUpdate" + ex);
            throw new RuntimeException(ResultCode.BusinessZoneNotFound.getCode().toString());
        }
        return true;
    }

    /**
     * 批量检查重复
     */
    public List<String> batchGetByNameAndEnum(Integer enumId, List<String> itemNameList){
        return  enumItemMapper.batchGetByNameAndEnum(enumId,itemNameList);
    }

    /**
     * 根据枚举id、枚举项名查找枚举项总数
     */
    public int getByEumItemAndEnum( int enumId, int enumItemId, String enumItemName)
    {
        return  enumItemMapper.getByEumItemAndEnum(enumId,enumItemId,enumItemName);
    }
    /**
     * 枚举项关联关系
     */
    public List<EnumItemRelationPo> searchEnumItemRelationByCriteria(EnumItemRelationCriteria criteria)
    {
        return  enumItemMapper.searchEnumItemRelationByCriteria(criteria);
    }

    /**
     * 枚举项关联关系修改
     */
    public int updateEnumItemRelationList(Integer id, List<Integer> relationIdList)
    {
        return enumItemMapper.updateEnumItemRelationList(id,relationIdList);
    }
    
    
    /*
     * @Author huzq
     * @Description  根据enumName批量查询
     * @Date 10:56 2022/8/24
     * @Param [itemNameList]
     * @return java.util.Map<java.lang.String,java.lang.String>
     **/
    public Map<String,String> batchGetByName(List<String> enumNameList){
        List<EnumItemPo> enumItemPos = enumItemMapper.batchGetByName(enumNameList);
        Map<String,String> enumMap= new HashMap<>();
        if(CollectionUtil.isNotEmpty(enumItemPos)){
            for (EnumItemPo enumItemPo : enumItemPos) {
                enumMap.put(enumItemPo.getEnumName()+enumItemPo.getItemID(),enumItemPo.getItemName());
            }
        }
        return enumMap;
    }

    /**
     * 根据ItemId搜索下级枚举项
     */
    public List<EnumItemPo> searchRelationByItemID(EnumItemCriteria search) {
        List<EnumItemPo> resultList  = enumItemMapper.searchRelationByItemID(search);
        return resultList;
    }

    /**
     * APlusItemID 获取 Itemid
     */
    public ORMEnumItemIDPo  getOrmEnumItemId(String aplusItemId){
        return enumItemMapper.getOrmEnumItemId(aplusItemId);
    }
}