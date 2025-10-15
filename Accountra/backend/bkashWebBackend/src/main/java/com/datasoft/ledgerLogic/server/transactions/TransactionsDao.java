package com.datasoft.ledgerLogic.server.transactions;

import com.datasoft.ledgerLogic.server.commons.model.PagedResponse;

import java.util.List;
import java.util.Map;

public interface TransactionsDao {
    void insertTransaction(Map<String, Object> transactionData);

    List<Map<String, Object>> getSbuConfigurations();

    List<Map<String, Object>> getOrganizationConfigurations();

    List<Map<String, Object>> getProductConfigurations();

    List<Map<String, Object>> getBankConfigurations();
    Double getCreditByStatementId(Long statementId);
    List<Map<String,Object>>getCreditData(Long statementId);
    List<Map<String,Object>> getPercentageData(Long sbuId);

    void insertRevenueSharing (Map<String, Object> percentageData);
}