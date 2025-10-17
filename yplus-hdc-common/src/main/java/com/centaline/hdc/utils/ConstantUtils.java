package com.centaline.hdc.utils;

/*
* 常用常量
* */
public class ConstantUtils {
    public final static String WEB_TOKEN = "hdcwebtoken";
    public final static String A_TOKEN = "token";
    //token传递不过去
    public final static String ADUBBO_TOKEN = "dubbotoken";
    public final static String CITYID = "cityId";
    //时间差天数
    public final static long N_D = 1000 * 24 * 60 * 60;

    //dubbo 服务分组
    public final static String DUBBO_HDC = "hdc";
    public final static String SECURITY_CENTER = "securitycenter";
    public final static String PROPERTY = "property";



    public final static int BUSINESS_ZONE_NOT_DELETE = 0x00000005;
    public final static String BUSINESS_ZONE_NOT_DELETEMSG = "要删除的地理片区中还有对应{0}，无法删除";
}