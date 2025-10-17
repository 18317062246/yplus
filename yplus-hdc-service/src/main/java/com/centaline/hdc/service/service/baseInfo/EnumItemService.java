package com.centaline.hdc.service.service.baseInfo;

import com.centaline.hdc.entity.dto.request.enumItem.*;
import com.centaline.hdc.service.dao.baseInfo.EnumItemDao;
import com.centaline.hdc.service.utils.AuthUserUtils;
import com.centaline.hdc.entity.dto.ResultCode;
import com.centaline.hdc.entity.enums.FunctionModuleEnum;
import com.centaline.hdc.entity.enums.OperationItemEnum;
import com.centaline.hdc.entity.enums.OpertionTypeEnum;
import com.centaline.hdc.entity.po.criteria.EnumItemCriteria;
import com.centaline.hdc.entity.po.criteria.EnumItemRelationCriteria;
import com.centaline.hdc.entity.po.enumItem.EnumItemPo;
import com.centaline.hdc.entity.po.enumItem.EnumItemRelationPo;
import org.apache.commons.lang3.StringUtils;
import org.springframework.beans.BeanUtils;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;
import org.springframework.util.CollectionUtils;

import javax.annotation.Resource;
import java.util.*;
import java.util.stream.Collectors;

/**
 * 枚举Service
 * */
@Service
public class EnumItemService {
    @Autowired
    private EnumItemDao enumItemDao;
    @Autowired
    private OperationLogService operationLogService;
    @Resource
    private AuthUserUtils authUserUtils;

    /**
     * 批量添加枚举项
     */
    public Boolean batchAddEnumItem(BatchAddEnumItemRequest request) {
        if (request.getList() == null || request.getList().size() == 0) {
            throw new RuntimeException(ResultCode.EnumItemIdListEmpty.getCode().toString());
        }

        //去除重复枚举名、本地名字排重
        Integer distinctId = 0;
        List<String> distinctList = new ArrayList<>();
        for (EnumItemPo po : request.getList()) {
            if (distinctList.contains(po.itemName)) {
                throw new RuntimeException(ResultCode.EnumItemExists.getCode().toString());
            } else {
                distinctId = po.getEnumID();
                distinctList.add(po.itemName);
            }
        }
        //数据库名字排重
        List<String> checkName = enumItemDao.batchGetByNameAndEnum(distinctId, distinctList);
        if (checkName.size() > 0) {
            String msg = StringUtils.join(checkName, "、");
            Throwable throwable = new Throwable(msg + ResultCode.EnumItemExists.getMessage());
            throw new RuntimeException(ResultCode.EnumItemExists.getCode().toString(), throwable);
        }


        Boolean result = enumItemDao.batchInsert(request.getList());
        List<String> operationContentList = new ArrayList<>();
        for (EnumItemPo po : request.getList()) {
            operationContentList.add(String.format("%s新增：%s", po.getEnumDescription(), po.getItemName()));
        }
        operationLogService.batchInsert(FunctionModuleEnum.DictionaryParam, OperationItemEnum.EstateBasicInfo,
                OpertionTypeEnum.Add, operationContentList);
        return true;
    }

    /**
     * 批量修改、删除枚举项
     */
    public Boolean batchDeleteAndUpdateEnumItem(BatchDeleteAndUpdateEnumItemRequest request) {
        if (CollectionUtils.isEmpty(request.getEnumItemList()) && CollectionUtils.isEmpty(request.getItemIdList())) {
            throw new RuntimeException(ResultCode.EnumItemIdListEmpty.getCode().toString());
        }

        if (!CollectionUtils.isEmpty(request.getEnumItemList())) {
            Set<String> distinctUpdateNameList = new HashSet<>();
            //去重枚举项名后的列表、本地名字排重
            for (EnumItemPo po : request.getEnumItemList()) {
                if (!distinctUpdateNameList.contains(po.getItemName())) {
                    distinctUpdateNameList.add(po.getItemName());
                }
            }
            if (request.getEnumItemList()==null || request.getEnumItemList().size() != distinctUpdateNameList.size()) {
                throw new RuntimeException(ResultCode.EnumItemExists.getCode().toString());
            }
        }
        EnumItemCriteria criteria = new EnumItemCriteria();
        criteria.setEnumId(request.getEnumID());
        List<EnumItemPo> enumList = enumItemDao.searchByCriteria(criteria);

        List<Integer> distinctDeleteIdList = request.getItemIdList().stream().distinct().collect(
                Collectors.toList()
        );
        Boolean result = enumItemDao.batchDeleteAndUpdate(request.getEnumItemList(), distinctDeleteIdList);

        List<String> operationContentList = new ArrayList<>();
        //删除的日志
        for (EnumItemPo po : enumList) {
            if (distinctDeleteIdList.contains(po.getItemID())) {
                operationContentList.add(String.format("删除：%s-%s", po.getEnumDescription(), po.getItemName()));
            }
        }
        if (operationContentList.size() > 0) {
            operationLogService.batchInsert(FunctionModuleEnum.DictionaryParam, OperationItemEnum.EstateBasicInfo, OpertionTypeEnum.Delete, operationContentList);
        }
        //修改的日志
        operationContentList = new ArrayList<>();
        for (EnumItemPo po : enumList) {
            for (EnumItemPo update : request.getEnumItemList()
            ) {
                if (update.getItemID().equals(po.getItemID())) {
                    operationContentList.add(String.format("%s：%s→%s", po.getEnumDescription(), po.getItemName(), update.getItemName()));
                }
            }
        }
        if (operationContentList.size() > 0) {
            operationLogService.batchInsert(FunctionModuleEnum.DictionaryParam, OperationItemEnum.EstateBasicInfo, OpertionTypeEnum.Change, operationContentList);
        }
        return true;
    }

    /**
     * 枚举项搜索
     */
    public List<EnumItemPo> searchEnumItem(SearchEnumItemRequest request) {
        EnumItemCriteria criteria = new EnumItemCriteria();
        BeanUtils.copyProperties(request, criteria);
        List<EnumItemPo> result = enumItemDao.searchByCriteria(criteria);
        return result;
    }

    /**
     * 检查枚举项名字是否存在
     */
    public Boolean checkEnumItemName(CheckEnumItemNameRequest request) {
        Integer district = enumItemDao.getByEumItemAndEnum(request.getEnumId(), request.getEnumItemId(), request.getEnumItemName());
        return district > 0;
    }

    /**
     * 枚举项关联关系搜索
     */
    public List<EnumItemRelationPo> searchEnumItemRelationByCriteria(SearchEnumItemRelationByCriteriaRequest request) {
        EnumItemRelationCriteria criteria = new EnumItemRelationCriteria();
        BeanUtils.copyProperties(request, criteria);
        return enumItemDao.searchEnumItemRelationByCriteria(criteria);
    }

    /**
     * 枚举项关联关系修改
     */
    public Integer updateEnumItemRelationList(UpdateEnumItemRelationListRequest request) {
        if (request.getRelationIdList() == null || request.getRelationIdList().size() == 0) {
            throw new RuntimeException(ResultCode.EnumItemIdListEmpty.getCode().toString());
        }
        return enumItemDao.updateEnumItemRelationList(request.getId(), request.getRelationIdList());
    }


    /**
     * 根据ItemId搜索下级枚举项
     */
    public List<EnumItemPo> searchRelationByItemID(SearchEnumItemRequest request) {
        EnumItemCriteria criteria = new EnumItemCriteria();
        BeanUtils.copyProperties(request, criteria);
        List<EnumItemPo> result = enumItemDao.searchRelationByItemID(criteria);
        return result;
    }
}
