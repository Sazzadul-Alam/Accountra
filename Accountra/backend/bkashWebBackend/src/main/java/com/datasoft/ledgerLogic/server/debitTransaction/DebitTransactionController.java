package com.datasoft.ledgerLogic.server.debitTransaction;

import lombok.RequiredArgsConstructor;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.List;
import java.util.Map;


@RestController
@RequestMapping("/debitTransactions")
@RequiredArgsConstructor
public class DebitTransactionController {
    private final DebitTransactionService debitTransactionService;
    @GetMapping("/getDebit/{statementId}")
    public ResponseEntity<?> getDebit(@PathVariable long statementId) {
        return debitTransactionService.getDebit(statementId);
    }
    @PostMapping("/debit/{statementId}/save")
    public ResponseEntity<?> saveDebitTransactions(@PathVariable String statementId, @RequestBody List<Map<String, Object>> debitTransactions) {
        return debitTransactionService.saveDebitTransactions(statementId, debitTransactions);
    }

    @GetMapping("/getDebitData/{statementId}")
    public ResponseEntity<?> getDebitData(@PathVariable long statementId) {
        return debitTransactionService.getDebitData(statementId);
    }
}
