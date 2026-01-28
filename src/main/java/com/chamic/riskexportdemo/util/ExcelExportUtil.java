package com.chamic.riskexportdemo.util;

import com.alibaba.excel.EasyExcel;

import jakarta.servlet.http.HttpServletResponse;
import java.io.IOException;
import java.net.URLEncoder;
import java.nio.charset.StandardCharsets;
import java.util.List;

public class ExcelExportUtil {

    private ExcelExportUtil() {}

    /** 统一设置 response：xlsx 下载 + 文件名编码 */
    private static void prepareResponse(HttpServletResponse response, String filename) throws IOException {
        String encoded = URLEncoder.encode(filename, StandardCharsets.UTF_8).replace("+", "%20");
        response.reset();
        response.setCharacterEncoding(StandardCharsets.UTF_8.name());
        response.setContentType("application/vnd.openxmlformats-officedocument.spreadsheetml.sheet");
        response.setHeader("Content-Disposition", "attachment; filename*=UTF-8''" + encoded);
    }

    /**
     * 写 xlsx：动态表头 + 数据行
     * headers: ["姓名","年龄"...]
     * rows:    [[..],[..]...]
     */
    public static void writeWithHead(HttpServletResponse response,
                                     String filename,
                                     String sheetName,
                                     List<String> headers,
                                     List<List<Object>> rows) throws IOException {

        prepareResponse(response, filename);

        // EasyExcel 动态表头需要 List<List<String>>
        List<List<String>> head = headers.stream().map(List::of).toList();

        EasyExcel.write(response.getOutputStream())
                .autoCloseStream(false)
                .head(head)
                .sheet(sheetName)
                .doWrite(rows);
    }

    /**
     * 写 xlsx：不写 head（适合一个 sheet 多区块，你自己控制每一行）
     * rows: [[...],[...]]
     */
    public static void writeNoHead(HttpServletResponse response,
                                   String filename,
                                   String sheetName,
                                   List<List<Object>> rows) throws IOException {

        prepareResponse(response, filename);

        EasyExcel.write(response.getOutputStream())
                .autoCloseStream(false)
                .needHead(false)
                .sheet(sheetName)
                .doWrite(rows);
    }

    /**
     * 写 xlsx：实体类导出（model 字段需加 @ExcelProperty("列名")）
     */
    public static <T> void writeModel(HttpServletResponse response,
                                      String filename,
                                      String sheetName,
                                      Class<T> clazz,
                                      List<T> data) throws IOException {

        prepareResponse(response, filename);

        EasyExcel.write(response.getOutputStream(), clazz)
                .autoCloseStream(false)
                .sheet(sheetName)
                .doWrite(data);
    }
}
