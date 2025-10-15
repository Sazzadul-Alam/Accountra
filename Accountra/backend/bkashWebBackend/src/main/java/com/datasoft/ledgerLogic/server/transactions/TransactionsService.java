package com.datasoft.ledgerLogic.server.transactions;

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
public class TransactionsService {

    private final JdbcFunctionDao jdbcFunctionDao;
    private final TransactionsDao transactionsDao;

    public ResponseEntity<?> saveDebitTransactions(String statementId, List<Map<String, Object>> debitTransactions) {
        try {
            for (Map<String, Object> transactionData : debitTransactions) {
                transactionsDao.insertTransaction(transactionData);
            }

            return new ResponseEntity<>(HttpStatus.OK);
        } catch (Exception e) {
            log.error("Error saving debit transactions: {}", e.getMessage());
            return new ResponseEntity<>(HttpStatus.INTERNAL_SERVER_ERROR);
        }
    }

    public  ResponseEntity<?> savePercentage(String sbu_id, List<Map<String, Object>> percentageTransactions){
        try {
            for (Map<String, Object> percentageData : percentageTransactions) {
                transactionsDao.insertRevenueSharing(percentageData);
            }

            return new ResponseEntity<>(HttpStatus.OK);

        }catch (Exception e){
            log.error("Error saving debit transactions: {}", e.getMessage());
            return new ResponseEntity<>(HttpStatus.INTERNAL_SERVER_ERROR);
        }
    }

    public ResponseEntity<?> configurations() {
        try {
            List<Map<String, Object>> sbuConfigurations = transactionsDao.getSbuConfigurations();
            List<Map<String, Object>> organizationConfigurations = transactionsDao.getOrganizationConfigurations();
            List<Map<String, Object>> productConfigurations = transactionsDao.getProductConfigurations();
            List<Map<String, Object>> bankConfigurations = transactionsDao.getBankConfigurations();


            Map<String, Object> configurations = new HashMap<>();
            configurations.put("sbuConfigurations", sbuConfigurations);
            configurations.put("organizationConfigurations", organizationConfigurations);
            configurations.put("productConfigurations", productConfigurations);
            configurations.put("bankConfigurations", bankConfigurations);

            return new ResponseEntity<>(configurations, HttpStatus.OK);
        } catch (Exception e) {
            log.error("Error fetching configurations: {}", e.getMessage());
            return new ResponseEntity<>(HttpStatus.INTERNAL_SERVER_ERROR);
        }
    }

    public ResponseEntity<?> getCredit(Long statementId) {
        try {
            Double credit = transactionsDao.getCreditByStatementId(statementId);

            Map<String, Double> creditResponse = new HashMap<>();
            creditResponse.put("credit", credit);

            return new ResponseEntity<>(creditResponse, HttpStatus.OK);
        } catch (Exception e) {
            log.error("Error fetching credit: {}", e.getMessage());
            return new ResponseEntity<>(HttpStatus.INTERNAL_SERVER_ERROR);
        }
    }


    public ResponseEntity<?> getCreditData(Long statementId) {
        try {
            List<Map<String, Object>> creditData = transactionsDao.getCreditData(statementId);
            return new ResponseEntity<>(creditData, HttpStatus.OK);
        } catch (Exception e) {
            log.error("Error fetching credit data: {}", e.getMessage());
            return new ResponseEntity<>(HttpStatus.INTERNAL_SERVER_ERROR);
        }
    }
    public ResponseEntity<?> getPercentageData(Long sbuId) {
        try {
            List<Map<String, Object>> percentageData = transactionsDao.getPercentageData(sbuId);
            return new ResponseEntity<>(percentageData, HttpStatus.OK);
        } catch (Exception e) {
            log.error("Error fetching credit data: {}", e.getMessage());
            return new ResponseEntity<>(HttpStatus.INTERNAL_SERVER_ERROR);
        }
    }
}
