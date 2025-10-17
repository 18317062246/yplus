package com.centaline.hdc.service.utils.CompareUtils;
import cn.hutool.core.collection.CollectionUtil;
import cn.hutool.core.date.DateUtil;
import com.centaline.hdc.entity.constants.Compare;
import com.centaline.hdc.entity.constants.JwtConstants;
import com.centaline.hdc.service.dao.baseInfo.EnumItemDao;
import lombok.extern.slf4j.Slf4j;
import org.apache.commons.collections4.CollectionUtils;
import org.apache.commons.lang3.StringUtils;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Component;

import java.lang.reflect.Field;
import java.math.BigDecimal;
import java.util.*;

/**
 * 使用须知： <br>
 * （1）该工具类主要用于两个同类对象的属性值比较； <br>
 * （2）使用本工具类前，请将对应的类属性上打上 @Compare("xxx") 注解，其中xxx为字段的表达名称；<br>
 * （3）为了比较灵活，只有打了该注解才会进行比较，不打的字段则不会进行比较 <br>
 * （4）比较后，只会返回有变化的字段，无变化的字符则不返回 <br>
 *
 * @author huzq
 * @since 2022/08/23
 */
@Slf4j
@Component
public class CompareUtils<T> {
    @Autowired
    private EnumItemDao enumItemDao;

    private static final String COMMA = "。";
    private static final String BR = "<br/>";

    /**
     * 属性比较
     *
     * @param source 源数据对象
     * @param target 目标数据对象
     * @return 对应属性值的比较变化
     */
    public String compare(T source, T target) {
        return compare(source, target, null);
    }


    /**
     * 属性比较
     *
     * @param source 源数据对象
     * @param target 目标数据对象
     * @param ignoreCompareFields 忽略比较的字段
     * @return 对应属性值的比较变化
     */
    public String compare(T source, T target, List<String> ignoreCompareFields) {
        if (Objects.isNull(source) && Objects.isNull(target)) {
            return "";
        }

        List<String> itemNameList = new ArrayList<>();
        //  字典编码只获取一次，itemNameList传null时不处理 避免重复获取字典编码
        Map<String, CompareNode> sourceMap = this.getFiledValueMap(source,itemNameList);
        Map<String, CompareNode> targetMap = this.getFiledValueMap(target,null);
        Map<String,String> itemMap = new HashMap<>();
        if(CollectionUtil.isNotEmpty(itemNameList)){
            itemMap = enumItemDao.batchGetByName(itemNameList);
        }
        if (sourceMap.isEmpty() && targetMap.isEmpty()) {
            return "";
        }
        // 如果源数据为空，则只显示目标数据，不显示属性变化情况
        if (sourceMap.isEmpty()) {
            return doEmpty(targetMap, ignoreCompareFields);
        }
        // 如果源数据为空，则显示属性变化情况
        String s = doCompare(sourceMap, targetMap, ignoreCompareFields,itemMap);
        if (!s.endsWith(COMMA)) {
            return s;
        }
        return s.substring(0, s.length() - 1);
    }

    private String doEmpty(Map<String, CompareNode> targetMap, List<String> ignoreCompareFields) {
        StringBuilder sb = new StringBuilder();
        Collection<CompareNode> values = targetMap.values();
        int size = values.size();
        int current = 0;
        for (CompareNode node : values) {
            current++;
            Object o = Optional.ofNullable(node.getFieldValue()).orElse("");
            if (Objects.nonNull(ignoreCompareFields) && ignoreCompareFields.contains(node.getFieldKey())) {
                continue;
            }
            if (o.toString().length() > 0) {
                sb.append( node.getFieldName() + "：" + o );
                if (current < size) {
                    sb.append(BR);
                }
            }
        }
        return sb.toString();
    }

    private String doCompare(Map<String, CompareNode> sourceMap, Map<String, CompareNode> targetMap, List<String> ignoreCompareFields,Map<String,String> itemMap) {
        StringBuilder sb = new StringBuilder();
        Set<String> keys = sourceMap.keySet();
        int size = keys.size();
        int current = 0;
        for (String key : keys) {
            current++;
            CompareNode sn = sourceMap.get(key);
            CompareNode tn = targetMap.get(key);
            if (Objects.nonNull(ignoreCompareFields) && ignoreCompareFields.contains(sn.getFieldKey())) {
                continue;
            }
            // 原值
            String sv = Optional.ofNullable(sn.getFieldValue()).orElse("").toString();
            // 变更后的值
            String tv = Optional.ofNullable(tn.getFieldValue()).orElse("").toString();
            // BigDecimal 特殊处理避免输出科学计数法  导致转换字符串后对比结果错误
            if (sn.getFiledType().contains("java.math.BigDecimal")) {
                // 判空+ 避免输出科学计数法
                if (StringUtils.isNotBlank(sv)) {
                    sv = new BigDecimal(sv).stripTrailingZeros().toPlainString();
                }
                if (StringUtils.isNotBlank(tv)) {
                    tv = new BigDecimal(tv).stripTrailingZeros().toPlainString();
                }
            }
            // Boolean类型处理
            if (sn.getFiledType().contains("java.lang.Boolean")) {
                if (sn.getFieldValue() != null) {
                    sv = ((Boolean) sn.getFieldValue()).booleanValue() ? "是" : "否";
                }
                if (tn.getFieldValue() != null) {
                    tv = ((Boolean) tn.getFieldValue()).booleanValue() ? "是" : "否";
                }

            }
            // Date类型处理
            if (sn.getFiledType().contains("java.util.Date")) {
                if (StringUtils.isNotBlank(sv) && StringUtils.isNotBlank(sn.getPattern())) {
                    sv = DateUtil.format((Date) sn.getFieldValue(), JwtConstants.DATE_YEAR_FORMAT);
                }
                if (StringUtils.isNotBlank(tv) && StringUtils.isNotBlank(tn.getPattern())) {
                    tv = DateUtil.format((Date) tn.getFieldValue(), JwtConstants.DATE_YEAR_FORMAT);
                }
            }
            // 只有两者属性值不一致时, 才显示变化情况
            if (!sv.equals(tv) ) {
                // 如果注解中配置了字典名，则需要获取对应得字典值
                if (StringUtils.isNotBlank(sn.getFileEnumName())
                        &&
                        !("".equals(tv) && "0".equals(sv))) {
                    sv = Optional.ofNullable(itemMap.get(sn.getFileEnumName() + sv)).orElse(sv).toString();
                    if ("0".equals(sv)) {
                        sv = "";
                    }
                    tv = Optional.ofNullable(itemMap.get(sn.getFileEnumName() + tv)).orElse(tv).toString();
                    sb.append(String.format("%s：%s → %s", sn.getFieldName(), sv, tv));
                    if (current < size) {
                        sb.append(BR);
                    }
                } else if (!StringUtils.isNotBlank(sn.getFileEnumName())) {
                    sb.append(String.format("%s：%s → %s", sn.getFieldName(), sv, tv));
                    if (current < size) {
                        sb.append(BR);
                    }
                }
            }
        }
        return sb.toString();
    }

    private Map<String, CompareNode> getFiledValueMap(T t,List<String> itemNameList) {
        if (Objects.isNull(t)) {
            return Collections.emptyMap();
        }
        Field[] fields = t.getClass().getDeclaredFields();
        if (Objects.isNull(fields) || fields.length == 0) {
            return Collections.emptyMap();
        }
        Map<String, CompareNode> map = new LinkedHashMap();
        for (Field field : fields) {
            Compare compareAnnotation = field.getAnnotation(Compare.class);
            if (Objects.isNull(compareAnnotation)) {
                continue;
            }
            field.setAccessible(true);
            try {
                String fieldKey = field.getName();
                CompareNode node = new CompareNode();
                node.setFieldKey(fieldKey);
                node.setFieldValue(field.get(t));
                node.setFieldName(compareAnnotation.value());
                String enumName = compareAnnotation.enumName();
                node.setFileEnumName(enumName);
                // 处理注解中的字典编码，后续统一查询
                if(StringUtils.isNotBlank(enumName) && itemNameList !=null){
                    itemNameList.add(enumName);
                }
                String type = field.getGenericType().toString();
                node.setFiledType(type);
                // 时间格式
                String pattern = compareAnnotation.pattern();
                node.setPattern(pattern);
                map.put(field.getName(), node);
            } catch (IllegalArgumentException | IllegalAccessException e) {
                log.error(e.toString());
            }
        }
        return map;
    }

    /*
     * @Author huzq
     * @Description  比较两个List<Integer>集合
     * @Date 16:18 2022/9/27
     * @Param
     * @return
     **/
    public Boolean compareListInteger(List<Integer> newList ,List<Integer> oldList)  {
        newList = Optional.ofNullable(newList).orElse(new ArrayList<>());
        oldList = Optional.ofNullable(oldList).orElse(new ArrayList<>());

        return CollectionUtils.isEqualCollection(newList,oldList);
    }
}
