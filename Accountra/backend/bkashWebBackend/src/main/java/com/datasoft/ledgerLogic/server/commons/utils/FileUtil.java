package com.datasoft.ledgerLogic.server.commons.utils;

import com.datasoft.ledgerLogic.server.commons.exception.ParseException;
import lombok.extern.slf4j.Slf4j;
import org.apache.poi.ss.usermodel.*;
import org.apache.poi.xssf.usermodel.XSSFWorkbook;
import org.springframework.web.multipart.MultipartFile;
import org.w3c.dom.Document;
import org.xml.sax.SAXException;

import javax.xml.parsers.DocumentBuilderFactory;
import javax.xml.parsers.ParserConfigurationException;
import java.io.File;
import java.io.FileOutputStream;
import java.io.IOException;
import java.io.InputStream;
import java.nio.file.Files;
import java.util.*;
import java.util.concurrent.atomic.AtomicInteger;

import static com.datasoft.ledgerLogic.server.commons.utils.Utils.generateLog;

@Slf4j
public class FileUtil {

    public static String convertCellToString(Cell cell) {
        String cellValue = "";
        if (CellType.STRING.equals(cell.getCellType())) {
            cellValue = cell.getStringCellValue();
        } else if (CellType.NUMERIC.equals(cell.getCellType())) {
            cellValue = "0" + cell.getNumericCellValue();
        } else if (CellType.BLANK.equals(cell.getCellType())) {
            cellValue = "";
        } else if (CellType._NONE.equals(cell.getCellType())) {
            cellValue = "";
        } else if (CellType.ERROR.equals(cell.getCellType())) {
            cellValue = "";
        } else if (CellType.BOOLEAN.equals(cell.getCellType())) {
            cellValue = "";
        }
        return cellValue;
    }

    public static File writeInputStreamToFile(InputStream is, int bufferSize) throws IOException {
        File f = Files.createTempFile("tmp-", ".xlsx").toFile();
        try (FileOutputStream fos = new FileOutputStream(f)) {
            int read;
            byte[] bytes = new byte[bufferSize];
            while ((read = is.read(bytes)) != -1) {
                fos.write(bytes, 0, read);
            }
            return f;
        } finally {
            is.close();
        }
    }

    public static Document document(InputStream is) {
        try {
            return DocumentBuilderFactory.newInstance().newDocumentBuilder().parse(is);
        } catch (SAXException | IOException | ParserConfigurationException e) {
            generateLog(Constant.FAIL, e.getMessage());
            throw new ParseException(e);
        }
    }

    public static List<Map<String, Object>> getEmployeeTypeNotMatchList(MultipartFile file, String employeeType) {
        List<Map<String, Object>> list = new ArrayList<>();
        Workbook workbook = null;
        try {
            workbook = new XSSFWorkbook(file.getInputStream());
            AtomicInteger atomicInteger = new AtomicInteger(1);
            workbook.getSheetAt(0).forEach(row -> {
                if (row.getRowNum() > 0) {
                    Map<String, Object> bkashEmployee = new HashMap<>();
                    if (!employeeType.trim().equalsIgnoreCase("all") && !row.getCell(9).getStringCellValue().trim().equalsIgnoreCase(employeeType.trim())) {
                        bkashEmployee.put("slNo", atomicInteger.getAndIncrement());
                        bkashEmployee.put("bkashId", row.getCell(0).getStringCellValue());
                        bkashEmployee.put("employeeName", row.getCell(1).getStringCellValue());
                        list.add(bkashEmployee);
                    }
                }
            });
        } catch (Exception ignored) {
        } finally {
            assert workbook != null;
            try {
                workbook.close();
            } catch (IOException e) {
                e.printStackTrace();
            }
        }
        return list;
    }



}
