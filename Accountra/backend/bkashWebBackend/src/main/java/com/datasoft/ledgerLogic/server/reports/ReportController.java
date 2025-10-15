package com.datasoft.ledgerLogic.server.reports;


import com.datasoft.ledgerLogic.server.commons.model.PagedResponse;
import com.datasoft.ledgerLogic.server.commons.model.filter.SearchFilter;
import lombok.RequiredArgsConstructor;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;
import org.springframework.web.multipart.MultipartFile;

import javax.servlet.http.HttpServletResponse;
import java.util.List;
import java.util.Map;

@RestController
@RequestMapping("/report")
@RequiredArgsConstructor
public class ReportController {
    private final ReportService reportService;
    @GetMapping("/getReport")
    public ResponseEntity<?> getReportData() {
        return reportService.getReportData();
    }
    @GetMapping("/configurations")
    public ResponseEntity<?> configurations() {
        return reportService.configurations();
    }

    @GetMapping("/config")
    public ResponseEntity<List<Map<String, Object>>> config(@RequestParam String source) {
        return reportService.config(source);
    }
    @PostMapping("/{source}/download-table")
    public void downloadTable(@PathVariable String source, @RequestBody SearchFilter searchFilter, HttpServletResponse response) {
        reportService.downloadTable(source, searchFilter, response);
    }
}
