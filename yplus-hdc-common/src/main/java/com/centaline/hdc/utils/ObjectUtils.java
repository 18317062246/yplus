package com.centaline.hdc.utils;

import org.apache.commons.lang3.StringUtils;

public class ObjectUtils {

    public static String toString(Object obj) {
        if (obj == null) {
            return null;
        }
        return obj.toString();
    }

    public static Long toLong(Object obj) {
        if (obj == null) {
            return 0L;
        }
        if (obj instanceof Double || obj instanceof Float) {
            return Long.valueOf(StringUtils.substringBefore(obj.toString(), "."));
        }
        if (obj instanceof Number) {
            return Long.valueOf(obj.toString());
        }
        if (obj instanceof String) {
            return Long.valueOf(obj.toString());
        } else {
            return 0L;
        }
    }

    public static Integer toInt(Object obj) {
        return toLong(obj).intValue();
    }

    /*
     * @Author huzq
     * @Description  Integer 类型得数据转换为字符串进行比较  避免为null时  Integer直接equals报错
     * @Date 14:20 2022/9/6
     * @Param [sv--原值, tv--新值]
     * @return java.lang.Boolean
     **/
    public static Boolean comapreInteger(Integer svInteger , Integer tvInteger ){
        // 原值
        String sv = svInteger!=null? svInteger.toString():"";
        // 变更后的值
        String tv = tvInteger!=null? tvInteger.toString():"";
        return sv.equals(tv);
    }
}