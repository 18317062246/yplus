package com.centaline.hdc.web.utils;

import java.io.*;
import java.util.Arrays;
import java.util.Map;
import java.util.Set;
import java.util.zip.ZipEntry;
import java.util.zip.ZipOutputStream;

/**
 * 压缩文件工具类
 * @author wbluokang
 */
public class ZipUtils {

    public static void getZipFile(Map<String, byte[]> stringByte, OutputStream outputStream) throws IOException {
        //将文件打包成压缩文件
        ZipOutputStream zipOut = new ZipOutputStream(outputStream);
        Set<Map.Entry<String, byte[]>> dataEntrys = stringByte.entrySet();
        for (Map.Entry<String, byte[]> data : dataEntrys) {
            InputStream bufferIn = new BufferedInputStream(new ByteArrayInputStream(data.getValue()));
            byte[] bs = new byte[102400];
            Arrays.fill(bs, (byte) 0);
            //创建压缩文件内的文件
            zipOut.putNextEntry(new ZipEntry(data.getKey()));
            int len = -1;
            while ((len = bufferIn.read(bs)) > 0) {
                zipOut.write(bs, 0, len);
            }
            bufferIn.close();
        }
        try {
            zipOut.close();
        } catch (IOException e) {
            throw e;
        }
    }

}