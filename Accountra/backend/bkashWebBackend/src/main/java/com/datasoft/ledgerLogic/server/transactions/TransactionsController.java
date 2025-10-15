package com.datasoft.ledgerLogic.server.transactions;


import lombok.RequiredArgsConstructor;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;
import org.springframework.web.multipart.MultipartFile;

import java.util.List;
import java.util.Map;

@RestController
@RequestMapping("/transactions")
@RequiredArgsConstructor
public class TransactionsController {

    private final TransactionsService transactionsService;

    @GetMapping("/configurations")
    public ResponseEntity<?> configurations() {
        return transactionsService.configurations();
    }

    @GetMapping("/getCredit/{statementId}")
    public ResponseEntity<?> getCredit(@PathVariable long statementId) {
        return transactionsService.getCredit(statementId);
    }
    @GetMapping("/getCreditData/{statementId}")
    public ResponseEntity<?> getCreditData(@PathVariable long statementId) {
        return transactionsService.getCreditData(statementId);
    }

    @PostMapping("/debit/{statementId}/save")
    public ResponseEntity<?> saveDebitTransactions(@PathVariable String statementId, @RequestBody List<Map<String, Object>> debitTransactions) {
        return transactionsService.saveDebitTransactions(statementId, debitTransactions);
    }
    @PostMapping("/percentage/{sbu_id}/save")
    public ResponseEntity<?> savePercentage(@PathVariable String sbu_id, @RequestBody List<Map<String, Object>> percentageTransactions) {
        return transactionsService.savePercentage(sbu_id, percentageTransactions);
    }
    @GetMapping("/getPercentageData/{sbuId}")
    public ResponseEntity<?> getPercentageData(@PathVariable long sbuId) {
        return transactionsService.getPercentageData(sbuId);
    }

}
