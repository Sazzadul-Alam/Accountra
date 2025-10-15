package com.datasoft.ledgerLogic.server.debitTransaction;

import java.util.List;
import java.util.Map;

public interface DebitTransactionDao {
    void insertDebitTransaction(Map<String, Object> transactionData);
    Double getDebitByStatementId(Long statementId);
    List<Map<String,Object>>getDebitData(Long statementId);
}
