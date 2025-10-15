package com.datasoft.ledgerLogic.server.reports;

import com.datasoft.ledgerLogic.server.commons.ExcelProcessorService;
import com.datasoft.ledgerLogic.server.commons.dao.JdbcFunctionDao;
import com.datasoft.ledgerLogic.server.commons.model.PagedResponse;
import com.datasoft.ledgerLogic.server.commons.model.filter.SearchFilter;
import com.datasoft.ledgerLogic.server.commons.utils.DatabaseUtils;
import lombok.RequiredArgsConstructor;
import lombok.extern.slf4j.Slf4j;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.stereotype.Service;

import javax.servlet.http.HttpServletResponse;
import java.util.HashMap;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.Map;

@Slf4j
@Service
@RequiredArgsConstructor
public class ReportService {
    private final ExcelProcessorService excelProcessorService;
    private final ReportDao reportDao;
    private final JdbcFunctionDao jdbcFunctionDao;

    public ResponseEntity<?> getReportData() {
        try {
            List<Map<String, Object>> reportData = reportDao.getReportData();
            return new ResponseEntity<>(reportData, HttpStatus.OK);
        } catch (Exception e) {
            log.error("Error fetching credit data: {}", e.getMessage());
            return new ResponseEntity<>(HttpStatus.INTERNAL_SERVER_ERROR);
        }
    }

    public ResponseEntity<?> configurations() {
        try {
            List<Map<String, Object>> sbuConfigurations = reportDao.getSbuConfigurations();
            List<Map<String, Object>> headConfigurations = reportDao.getHeadConfigurations();
            List<Map<String, Object>> productConfigurations = reportDao.getProductConfigurations();
            Map<String, Object> configurations = new HashMap<>();
            configurations.put("sbuConfigurations", sbuConfigurations);
            configurations.put("headConfigurations", headConfigurations);
            configurations.put("productConfigurations", productConfigurations);
            return new ResponseEntity<>(configurations, HttpStatus.OK);

        } catch (Exception e) {
            log.error("Error fetching configurations: {}", e.getMessage());
            return new ResponseEntity<>(HttpStatus.INTERNAL_SERVER_ERROR);
        }
    }

    public void downloadTable(String source, SearchFilter params, HttpServletResponse response){
        String table = DatabaseUtils.getTableName(source);
        excelProcessorService.writeExcel(
                jdbcFunctionDao.getList(table, params).getContent(),
                DatabaseUtils.columnMappings(table),
                response
        );
    }

    public ResponseEntity<List<Map<String, Object>>> config(String source){
        try{
            return new ResponseEntity<>(reportDao.getConfig(source), HttpStatus.OK);
        }catch (Exception e){
            log.error("Error fetching configurations: {}", e.getMessage());
            return new ResponseEntity<>(HttpStatus.INTERNAL_SERVER_ERROR);
        }

    }
}
