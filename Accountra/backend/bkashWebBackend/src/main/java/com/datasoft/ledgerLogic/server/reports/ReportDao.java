package com.datasoft.ledgerLogic.server.reports;

import com.datasoft.ledgerLogic.server.commons.model.PagedResponse;

import java.util.List;
import java.util.Map;

public interface ReportDao {
    List<Map<String, Object>> getReportData();
    List<Map<String, Object>> getSbuConfigurations();
    List<Map<String, Object>> getHeadConfigurations();
    List<Map<String, Object>> getProductConfigurations();
    List<Map<String,Object>> getConfig(String source);

}
