package com.datasoft.ledgerLogic.server.transactions;


import lombok.RequiredArgsConstructor;
import org.springframework.jdbc.core.JdbcTemplate;
import org.springframework.stereotype.Repository;

import java.util.List;
import java.util.Map;

@Repository
@RequiredArgsConstructor
public class TransactionsDaoImpl implements TransactionsDao{

    private final JdbcTemplate jdbcTemplate;

    @Override
    public void insertTransaction(Map<String, Object> transactionData) {
        String sql;

        if (transactionData.containsKey("id")) {
            sql = "UPDATE credit_breakdown SET statement_id=?, organization_id=?, sbu_id=?, product_id=?, " +
                    "invoice_amount=?, vat_received=?, vat_deducted=?, bank_bkash_charge=?, net_received=? " +
                    "WHERE id=?";
            jdbcTemplate.update(sql,
                    transactionData.get("statement_id"),
                    transactionData.get("organization_id"),
                    transactionData.get("sbu_id"),
                    transactionData.get("product_id"),
                    transactionData.get("invoice_amount"),
                    transactionData.get("vat_received"),
                    transactionData.get("vat_deducted"),
                    transactionData.get("bank_bkash_charge"),
                    transactionData.get("net_received"),
                    transactionData.get("id"));
        } else {
            sql = "INSERT INTO credit_breakdown (statement_id, organization_id, sbu_id, product_id, " +
                    "invoice_amount, vat_received, vat_deducted, bank_bkash_charge, net_received) " +
                    "VALUES (?, ?, ?, ?, ?, ?, ?, ?, ?)";
            jdbcTemplate.update(sql,
                    transactionData.get("statement_id"),
                    transactionData.get("organization_id"),
                    transactionData.get("sbu_id"),
                    transactionData.get("product_id"),
                    transactionData.get("invoice_amount"),
                    transactionData.get("vat_received"),
                    transactionData.get("vat_deducted"),
                    transactionData.get("bank_bkash_charge"),
                    transactionData.get("net_received"));
        }
    }


    public List<Map<String, Object>> getSbuConfigurations() {
        String sql = "SELECT id, sbu_name AS 'name' FROM conf_sbu";
        return jdbcTemplate.queryForList(sql);
    }

    public List<Map<String, Object>> getOrganizationConfigurations() {
        String sql = "SELECT id, organization_name AS 'name' FROM conf_organization";
        return jdbcTemplate.queryForList(sql);
    }

    public List<Map<String, Object>> getProductConfigurations() {
        String sql = "SELECT id, project_name AS 'name' FROM conf_product";
        return jdbcTemplate.queryForList(sql);
    }
    public List<Map<String, Object>> getBankConfigurations() {
        String sql = "SELECT id, bank_name AS 'name' FROM conf_bank";
        return jdbcTemplate.queryForList(sql);
    }


    public Double getCreditByStatementId(Long statementId) {
        String sql = "SELECT credit FROM bank_statement WHERE id = ?";
        return jdbcTemplate.queryForObject(sql, new Object[]{statementId}, Double.class);
    }

    public List<Map<String, Object>> getCreditData(Long statementId) {
        String sql = "SELECT * FROM credit_breakdown WHERE statement_id = ?";
        return jdbcTemplate.queryForList(sql, new Object[]{statementId});
    }

    public void insertRevenueSharing(Map<String, Object> percentageData) {
        String sql;

        if (percentageData.containsKey("id")) {
            sql = "UPDATE revenue_sharing SET  sbu_id=?, percentage=?,share_sbu=? WHERE id=?";
            jdbcTemplate.update(sql,
                    percentageData.get("sbu_id"),
                    percentageData.get("percentage"),
                    percentageData.get("share_sbu"),
                    percentageData.get("id"));
        } else {
            sql = "INSERT INTO revenue_sharing (sbu_id, percentage,share_sbu) VALUES (?, ?,?)";
            jdbcTemplate.update(sql,
                    percentageData.get("sbu_id"),
                    percentageData.get("percentage"),
                    percentageData.get("share_sbu"));

        }
    }

    public List<Map<String, Object>> getPercentageData(Long sbuId) {
        String sql = "SELECT * FROM revenue_sharing WHERE sbu_id = ?";
        return jdbcTemplate.queryForList(sql, new Object[]{sbuId});
    }

}


