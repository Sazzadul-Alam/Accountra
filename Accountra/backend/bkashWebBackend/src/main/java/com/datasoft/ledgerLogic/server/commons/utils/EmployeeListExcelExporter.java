package com.datasoft.ledgerLogic.server.commons.utils;

import org.apache.poi.ss.usermodel.CellStyle;
import org.apache.poi.ss.usermodel.HorizontalAlignment;
import org.apache.poi.ss.util.CellRangeAddress;
import org.apache.poi.xssf.usermodel.*;

import javax.servlet.ServletOutputStream;
import javax.servlet.http.HttpServletResponse;
import java.io.IOException;
import java.text.SimpleDateFormat;
import java.util.Date;
import java.util.List;
import java.util.Locale;
import java.util.Map;

public class EmployeeListExcelExporter {

    private final XSSFWorkbook workbook;
    private XSSFSheet sheet;
    private List<Map<String, Object>> employeeList;

    public EmployeeListExcelExporter(List<Map<String, Object>> employeeList) {
        this.employeeList = employeeList;
        workbook = new XSSFWorkbook();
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

    private void writeHeaderLine() {
        sheet = workbook.createSheet("Employee Lists");

        XSSFRow row = sheet.createRow(0);
        CellStyle style = workbook.createCellStyle();
        XSSFFont font = workbook.createFont();
        font.setBold(true);
        font.setFontHeight(20);
        style.setFont(font);
        style.setAlignment(HorizontalAlignment.CENTER);
        createCell(row, 0, "Employee Information", style);
        sheet.addMergedRegion(new CellRangeAddress(0, 0, 0, 14));
        font.setFontHeightInPoints((short) (10));

        row = sheet.createRow(1);
        font.setBold(true);
        font.setFontHeight(16);
        style.setFont(font);
        createCell(row, 0, "Employee ID", style);
        createCell(row, 1, "Employee Name", style);
        createCell(row, 2, "Employee Status", style);
        createCell(row, 3, "Gender", style);
        createCell(row, 4, "Designation", style);
        createCell(row, 5, "Division", style);
        createCell(row, 6, "Department", style);
        createCell(row, 7, "Email", style);
        createCell(row, 8, "Contact No.", style);
        createCell(row, 9, "Date of Joining", style);
        createCell(row, 10, "Employee Branch", style);
        createCell(row, 11, "Employee Type", style);
        createCell(row, 12, "Employee Supervisor Name", style);
        createCell(row, 13, "Employee Supervisor Email", style);
        createCell(row, 14, "Employee Supervisor Contact", style);
    }

    private void writeDataLines() {
        int rowCount = 2;

        CellStyle style = workbook.createCellStyle();
        XSSFFont font = workbook.createFont();
        font.setFontHeight(14);
        style.setFont(font);

        SimpleDateFormat simpleDateFormat = new SimpleDateFormat("dd-MM-yyyy", Locale.US);

        for (Map<String, Object> employeeList: employeeList) {
            XSSFRow row = sheet.createRow(rowCount++);
            int columnCount = 0;
            createCell(row, columnCount++, employeeList.get("employeeId"), style);
            createCell(row, columnCount++, employeeList.get("employeeName"), style);
            createCell(row, columnCount++, employeeList.get("employeeStatus").equals("Active") ? "Active" : "Resigned", style);
            createCell(row, columnCount++, employeeList.get("gender"), style);
            createCell(row, columnCount++, employeeList.get("designation"), style);
            createCell(row, columnCount++, employeeList.get("division"), style);
            createCell(row, columnCount++, employeeList.get("department"), style);
            createCell(row, columnCount++, employeeList.get("email"), style);
            createCell(row, columnCount++, employeeList.get("contactNumber"), style);
            if (employeeList.get("joiningDate") != null) {
                createCell(row, columnCount++, simpleDateFormat.format((Date) employeeList.get("joiningDate")), style);
            } else {
                createCell(row, columnCount++, "No data available", style);
            }
            createCell(row, columnCount++, employeeList.get("traineeRegion"), style);
            createCell(row, columnCount++, employeeList.get("employeeType"), style);
            createCell(row, columnCount++, employeeList.get("supervisorsName"), style);
            createCell(row, columnCount++, employeeList.get("supervisorsEmail"), style);
            createCell(row, columnCount++, employeeList.get("supervisorsContactNumber"), style);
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

