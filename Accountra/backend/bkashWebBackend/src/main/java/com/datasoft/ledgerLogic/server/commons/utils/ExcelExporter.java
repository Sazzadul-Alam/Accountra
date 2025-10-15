package com.datasoft.ledgerLogic.server.commons.utils;

import org.apache.poi.ss.usermodel.*;
import org.apache.poi.ss.util.CellRangeAddress;
import org.apache.poi.xssf.usermodel.*;

import javax.servlet.ServletOutputStream;
import javax.servlet.http.HttpServletResponse;
import java.io.IOException;
import java.util.Arrays;
import java.util.List;
import java.util.Map;
import java.util.stream.Collectors;

public class ExcelExporter {

    private final XSSFWorkbook workbook;
    private XSSFSheet sheet;
    private List<Map<String, Object>> list;
    private String headerSet;
    private String title;

    public ExcelExporter(List<Map<String, Object>> dataList, String headerSet, String title) {

        workbook = new XSSFWorkbook();
        this.list = dataList;
        this.headerSet = headerSet;
        this.title = title;
    }

    private void createCell(XSSFRow row, int columnCount, Object value, CellStyle style) {

        sheet.autoSizeColumn(columnCount);
        XSSFCell cell = row.createCell(columnCount);
        if (value instanceof Long) {
            cell.setCellValue((Long) value);
        } else if (value instanceof Integer) {
            cell.setCellValue((Integer) value);
        } else if (value instanceof Boolean) {
            cell.setCellValue((Boolean) value);
        } else {
            cell.setCellValue((String) value);
        }
        cell.setCellStyle(style);
    }

    String getCamelcase(String text) {
        String result = "";
        String[] tokens = text.split(" ");
        int tokensLen = tokens.length;
        for (int i = 0; i < tokensLen; i++) {
            String token = tokens[i];
            if (i == 0) result = token.toLowerCase();
            else
                result += token.substring(0, 1).toUpperCase() + token.substring(1).toLowerCase();
        }
        return result;
    }

    private void writeHeaderLine() {

        sheet = workbook.createSheet("Training Requisition Lists");
        XSSFRow row = sheet.createRow(0);
        CellStyle style = workbook.createCellStyle();
        XSSFFont font = workbook.createFont();
        font.setBold(true);
        font.setFontHeight(20);
        style.setFont(font);
        style.setAlignment(HorizontalAlignment.CENTER);
        createCell(row, 0, title, style);
        sheet.addMergedRegion(new CellRangeAddress(0, 0, 0, 14));
        font.setFontHeightInPoints((short) (10));
        List<String> headers = Arrays.asList(headerSet.split(","));
        row = sheet.createRow(1);
        font.setBold(true);
        font.setFontHeight(16);
        style.setFont(font);
        int i = 0;
        for (String rowIterator : headers) {
            createCell(row, i, rowIterator, style);
            i++;
        }
    }

    private void writeDataLines() {
        int rowCount = 2;
        CellStyle style = workbook.createCellStyle();
        XSSFFont font = workbook.createFont();
        font.setFontHeight(14);
        style.setFont(font);
        List<String> headers = Arrays.asList(headerSet.split(","));
        List<String> keys = headers.stream().map(this::getCamelcase).collect(Collectors.toList());

        for (Map<String, Object> data: list) {
            XSSFRow row = sheet.createRow(rowCount++);
            int columnCount = 0;
            for (String rowIterator : keys) {
                createCell(row, columnCount++, data.get(rowIterator), style);
            }
        }
    }

    public void export(HttpServletResponse httpServletResponse) throws IOException {
        writeHeaderLine();
        writeDataLines();
        ServletOutputStream outputStream = httpServletResponse.getOutputStream();
        workbook.write(outputStream);
        workbook.close();
        outputStream.close();
    }
}

