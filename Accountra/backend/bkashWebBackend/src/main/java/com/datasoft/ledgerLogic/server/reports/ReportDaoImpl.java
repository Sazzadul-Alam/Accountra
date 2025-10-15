package com.datasoft.ledgerLogic.server.reports;

import com.datasoft.ledgerLogic.server.commons.model.PagedResponse;
import com.datasoft.ledgerLogic.server.commons.utils.DatabaseUtils;
import lombok.RequiredArgsConstructor;
import org.springframework.beans.factory.annotation.Value;
import org.springframework.jdbc.core.JdbcTemplate;
import org.springframework.jdbc.core.namedparam.MapSqlParameterSource;
import org.springframework.jdbc.core.simple.SimpleJdbcCall;
import org.springframework.stereotype.Repository;

import java.util.*;

@Repository
@RequiredArgsConstructor
public class ReportDaoImpl implements ReportDao {
    private final JdbcTemplate jdbcTemplate;
    @Value("${DB_NAME}")
    private String dbName;
    @Override
    public List<Map<String, Object>> getReportData(){
        List<Map<String, Object>> reportData = new ArrayList<>();
        Map<String, Object> sbu1Data = new HashMap<>();
        sbu1Data.put("SBU Name", "SBU1");
        sbu1Data.put("Sbu Director", "Director1");
        sbu1Data.put("Category", "Category1");
        reportData.add(sbu1Data);

        Map<String, Object> sbu2Data = new HashMap<>();
        sbu2Data.put("SBU Name", "SBU2");
        sbu2Data.put("Sbu Director", "Director2");
        sbu2Data.put("Category", "Category2");
        reportData.add(sbu2Data);

        return reportData;
    }
    public List<Map<String, Object>> getProductConfigurations() {
        String sql = "SELECT id, project_name AS 'name' FROM conf_product";
        return jdbcTemplate.queryForList(sql);
    }
    public List<Map<String, Object>> getHeadConfigurations() {
        String sql = "SELECT id, cost_head AS 'name' FROM conf_cost_head";
        return jdbcTemplate.queryForList(sql);
    }
    public List<Map<String, Object>> getSbuConfigurations() {
        String sql = "SELECT id, sbu_name AS 'name' FROM conf_sbu";
        return jdbcTemplate.queryForList(sql);
    }
    public List<Map<String,Object>> getConfig(String ptype) {
        Map<String, Object> inParam = new LinkedHashMap<>();
        inParam.put("ptype", ptype);

        Map<String, Object> procedureResult = getProcedureResult(DatabaseUtils.sp_get_config, inParam);

        Map<String, Object> totalData = new HashMap<>();
        String dataPosition = (String) procedureResult.get("dataPosition");
        String[] resultSet = dataPosition.split(",");

        for (int i = 0; i < resultSet.length; i++) {
            List<Map<String, Object>> data = (List<Map<String, Object>>) procedureResult.get("#result-set-" + (i + 1));
            totalData.put(resultSet[i], data);
        }

        return (List<Map<String, Object>>) totalData.get(ptype);
    }

    public Map<String, Object> getProcedureResult(String procedureName, Map<String, Object> inParam) {
        SimpleJdbcCall jdbcCall = new SimpleJdbcCall(jdbcTemplate).withProcedureName(procedureName).withCatalogName(dbName);
        MapSqlParameterSource mapSqlParameterSource = new MapSqlParameterSource(inParam);
        return jdbcCall.execute(mapSqlParameterSource);
    }
}


