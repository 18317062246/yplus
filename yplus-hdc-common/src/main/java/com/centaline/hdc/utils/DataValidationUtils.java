package com.centaline.hdc.utils;

import org.apache.commons.lang3.StringUtils;

import java.util.regex.Matcher;
import java.util.regex.Pattern;

/**
 * 数据验证help类
 * */
public class DataValidationUtils {

    /**
     * 正整数验证
     *
     * @return
     */
    public static Boolean checkInteger(String verification) {
        String patten = "^[0-9]\\d*$";
        // 编译正则表达式
        Pattern pattern = Pattern.compile(patten);
        // 忽略大小写的写法
        // Pattern pat = Pattern.compile(regEx, Pattern.CASE_INSENSITIVE);
        Matcher matcher = pattern.matcher(verification);
        // 字符串是否与正则表达式相匹配
        return matcher.matches();
    }

    public static Boolean isMatch(String input, String reg) {
        if (StringUtils.isEmpty(input) || StringUtils.isEmpty(reg)) {
            return false;
        }
        Pattern pattern = Pattern.compile(reg);
        // 忽略大小写的写法
        // Pattern pat = Pattern.compile(regEx, Pattern.CASE_INSENSITIVE);
        Matcher matcher = pattern.matcher(input);
        // 字符串是否与正则表达式相匹配
        return matcher.matches();
    }
}