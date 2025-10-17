package com.centaline.hdc.web.utils;

import java.io.ByteArrayOutputStream;
import java.io.IOException;
import java.io.InputStream;
import java.net.URL;
import java.net.URLConnection;
import java.text.SimpleDateFormat;
import java.util.*;

public class IOUtils {

    public static Map<String, byte[]> getByte(List<String> urlPath) {
        Map<String, byte[]> stringMap = new HashMap<String, byte[]>();
        byte[] data = new byte[102400];
        ByteArrayOutputStream outputStream = null;
        InputStream inputStream = null;
        try {
            for (String string : urlPath) {
                //根据文件访问地址获取输入流
                URL url = new URL(string);
                //打开连接
                URLConnection urlConnection = url.openConnection();
                //输入流
                inputStream = urlConnection.getInputStream();
                outputStream = new ByteArrayOutputStream();
                int index = 0;
                while (-1 != (index = inputStream.read(data,0, data.length))) {
                    outputStream.write(data, 0, index);
                }
                //当前时间字符创
                SimpleDateFormat timeName = new SimpleDateFormat("yyyyMMddhhmmss");
                //UUID
                String uuidName = UUID.randomUUID().toString().replace("-", "");
                stringMap.put(timeName.format(new Date()) + uuidName + ".jpg", outputStream.toByteArray());
            }
            return stringMap;
        } catch (IOException e) {
            e.printStackTrace();
        } finally {
            if (outputStream != null) {
                try {
                    outputStream.close();
                } catch (IOException e) {
                    e.printStackTrace();
                }
            }
            if (inputStream != null) {
                try {
                    inputStream.close();
                } catch (IOException e) {
                    e.printStackTrace();
                }
            }
        }
        return null;
    }
}
