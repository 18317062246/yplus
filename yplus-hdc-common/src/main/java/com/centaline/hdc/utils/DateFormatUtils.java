package com.centaline.hdc.utils;

import java.text.ParseException;
import java.text.SimpleDateFormat;
import java.util.Date;

/**
 * 时间帮助类
 */
public class DateFormatUtils {
    private static final String DATA_FORMART = "yyyy-MM-dd HH:mm:ss";

    /**
     * 时间戳转日期
     *
     * @param s 秒
     * @return
     */
    public static Date transForDate(Integer s) {
        if (s == null) {
            s = 0;
        }
        long msl = (long) s;
        SimpleDateFormat sdf = new SimpleDateFormat(DATA_FORMART);
        Date temp = null;
        if (s != null) {
            try {
                String str = sdf.format(msl);
                temp = sdf.parse(str);
            } catch (ParseException e) {
                e.printStackTrace();
            }
        }
        return temp;
    }

    /**
     * 时间戳转日期
     *
     * @param ms 毫秒
     * @return
     */
    public static Date transForDate(Long ms) {
        if (ms == null) {
            ms = 0L;
        }
        long msl = (long) ms * 1000;
        SimpleDateFormat sdf = new SimpleDateFormat(DATA_FORMART);
        Date temp = null;
        if (ms != null) {
            try {
                String str = sdf.format(msl);
                temp = sdf.parse(str);
            } catch (ParseException e) {
                e.printStackTrace();
            }
        }
        return temp;
    }
}
