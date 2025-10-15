package com.datasoft.ledgerLogic.server.commons;


import com.datasoft.ledgerLogic.server.commons.model.PagedResponse;
import com.datasoft.ledgerLogic.server.commons.model.filter.SearchFilter;
import com.datasoft.ledgerLogic.server.commons.dao.JdbcFunctionDao;
import com.datasoft.ledgerLogic.server.commons.utils.DatabaseUtils;
import lombok.RequiredArgsConstructor;
import lombok.extern.slf4j.Slf4j;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.stereotype.Service;
import org.springframework.web.multipart.MultipartFile;

import javax.servlet.http.HttpServletResponse;
import java.util.List;
import java.util.Map;

@Slf4j
@Service
@RequiredArgsConstructor
public class CommonService {

    private final JdbcFunctionDao jdbcFunctionDao;
    private final ExcelProcessorService excelProcessorService;

    public ResponseEntity<PagedResponse> getList(String source, SearchFilter params){
        String table = DatabaseUtils.getTableName(source);
        return new ResponseEntity<>(jdbcFunctionDao.getList(table, params), HttpStatus.OK);
    }

    public ResponseEntity<?> uploadExcel(String source, MultipartFile file, Integer id){
        try{
            String table = DatabaseUtils.getTableName(source);
            List<Map<String, Object>> list = excelProcessorService.readExcel(file, DatabaseUtils.columnMappings(table));
            jdbcFunctionDao.bulkInsert(table, list, id);
            return new ResponseEntity<>("File uploaded", HttpStatus.OK);
        } catch (Exception e){
            log.error(e.getMessage(), e.getCause());
            return new ResponseEntity<>(e.getMessage(), HttpStatus.BAD_REQUEST);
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

    public ResponseEntity<?> findById(String source, Integer id) {
        String table = DatabaseUtils.getTableName(source);
        return new ResponseEntity<>(jdbcFunctionDao.findById(table, id), HttpStatus.OK);

    }

    public ResponseEntity<?> update(String source,Map<String, Object> dataSource){
        try {
            String table = DatabaseUtils.getTableName(source);
            jdbcFunctionDao.update(table, DatabaseUtils.columnMappings(table), dataSource);
            return new ResponseEntity<>(HttpStatus.OK);

        }catch (Exception e){
            log.error("Error saving debit transactions: {}", e.getMessage());
            return new ResponseEntity<>(HttpStatus.INTERNAL_SERVER_ERROR);
        }
    }
}
