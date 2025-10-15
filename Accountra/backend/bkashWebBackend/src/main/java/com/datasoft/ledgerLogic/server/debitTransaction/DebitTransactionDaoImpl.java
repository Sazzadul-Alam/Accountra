package com.datasoft.ledgerLogic.server.debitTransaction;

import lombok.RequiredArgsConstructor;
import org.springframework.jdbc.core.JdbcTemplate;
import org.springframework.stereotype.Repository;

import java.util.List;
import java.util.Map;

@Repository
@RequiredArgsConstructor
public class DebitTransactionDaoImpl implements DebitTransactionDao{
    private final JdbcTemplate jdbcTemplate;
    @Override
    public Double getDebitByStatementId(Long statementId) {
        String sql = "SELECT debit FROM bank_statement WHERE id = ?";
        return jdbcTemplate.queryForObject(sql, new Object[]{statementId}, Double.class);
    }
    public void insertDebitTransaction(Map<String, Object> transactionData) {
        String sql;

        if (transactionData.containsKey("id")) {
            sql = "UPDATE debit_breakdown SET statement_id=?, sbu_id=?, sub_sbu=?, expense_type=?, " +
                    "expense_head=?, description=? " +
                    "WHERE id=?";
            jdbcTemplate.update(sql,
                    transactionData.get("statement_id"),
                    transactionData.get("sbu_id"),
                    transactionData.get("sub_sbu"),
                    transactionData.get("expense_type"),
                    transactionData.get("expense_head"),
                    transactionData.get("description"),
                    transactionData.get("id"));
        } else {
            sql = "INSERT INTO debit_breakdown (statement_id,sbu_id, sub_sbu,expense_type, " +
                    "expense_head, description) " +
                    "VALUES (?, ?, ?, ?, ?, ?)";
            jdbcTemplate.update(sql,
                    transactionData.get("statement_id"),
                    transactionData.get("sbu_id"),
                    transactionData.get("sub_sbu"),
                    transactionData.get("expense_type"),
                    transactionData.get("expense_head"),
                    transactionData.get("description"));
        }
    }

    public List<Map<String, Object>> getDebitData(Long statementId) {
        String sql = "SELECT * FROM debit_breakdown WHERE statement_id = ?";
        return jdbcTemplate.queryForList(sql, new Object[]{statementId});
    }
}
