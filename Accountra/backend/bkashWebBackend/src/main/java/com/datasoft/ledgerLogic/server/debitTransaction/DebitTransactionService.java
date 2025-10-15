package com.datasoft.ledgerLogic.server.debitTransaction;

import com.datasoft.ledgerLogic.server.commons.dao.JdbcFunctionDao;
import lombok.RequiredArgsConstructor;
import lombok.extern.slf4j.Slf4j;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.stereotype.Service;

import java.util.HashMap;
import java.util.List;
import java.util.Map;

@Slf4j
@Service
@RequiredArgsConstructor
public class DebitTransactionService {
    private final JdbcFunctionDao jdbcFunctionDao;
    private final DebitTransactionDao debitTransactionDao;
    public ResponseEntity<?> getDebit(Long statementId) {
        try {
            Double debit = debitTransactionDao.getDebitByStatementId(statementId);

            Map<String, Double> debitResponse = new HashMap<>();
            debitResponse.put("debit", debit);

            return new ResponseEntity<>(debitResponse, HttpStatus.OK);
        } catch (Exception e) {
            log.error("Error fetching credit: {}", e.getMessage());
            return new ResponseEntity<>(HttpStatus.INTERNAL_SERVER_ERROR);
        }
    }
    public ResponseEntity<?> saveDebitTransactions(String statementId, List<Map<String, Object>> debitTransactions) {
        try {
            for (Map<String, Object> transactionData : debitTransactions) {
                debitTransactionDao.insertDebitTransaction(transactionData);
            }

            return new ResponseEntity<>(HttpStatus.OK);
        } catch (Exception e) {
            log.error("Error saving debit transactions: {}", e.getMessage());
            return new ResponseEntity<>(HttpStatus.INTERNAL_SERVER_ERROR);
        }
    }
    public ResponseEntity<?> getDebitData(Long statementId) {
        try {
            List<Map<String, Object>> debitData = debitTransactionDao.getDebitData(statementId);
            return new ResponseEntity<>(debitData, HttpStatus.OK);
        } catch (Exception e) {
            log.error("Error fetching debit data: {}", e.getMessage());
            return new ResponseEntity<>(HttpStatus.INTERNAL_SERVER_ERROR);
        }
    }
}
