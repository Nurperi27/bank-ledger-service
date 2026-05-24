package com.bank.bankledgerservice.controller;

import com.bank.bankledgerservice.dto.request.TransferRequest;
import com.bank.bankledgerservice.dto.response.CategoryAnalyticsResponse;
import com.bank.bankledgerservice.dto.response.ExpenseWithReceiverResponse;
import com.bank.bankledgerservice.dto.response.IncomingTransactionResponse;
import com.bank.bankledgerservice.model.Transaction;
import com.bank.bankledgerservice.repository.JdbcTransactionRepository;
import lombok.RequiredArgsConstructor;
import org.springframework.http.HttpStatus;
import org.springframework.jdbc.core.JdbcTemplate;
import org.springframework.stereotype.Controller;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/api/transactions")
@RequiredArgsConstructor
public class TransactionController {
    private final JdbcTransactionRepository jdbcTransactionRepository;

//    public TransactionController(JdbcTransactionRepository jdbcTransactionRepository) {
//        this.jdbcTransactionRepository = jdbcTransactionRepository;
//    }

    @GetMapping("/expenses")
    public List<ExpenseWithReceiverResponse> getExpenseWithReceiver(@RequestParam Long accountId) {
        return jdbcTransactionRepository.getExpensesWithReceiverNames(accountId);
    }

    @GetMapping("/analytics")
    public List<CategoryAnalyticsResponse> getCategoryAnalytics(@RequestParam Long accountId) {
        return jdbcTransactionRepository.getCategoryAnalytics(accountId);
    }

    @GetMapping("/incoming")
    public List<IncomingTransactionResponse> getIncomingWithRunningTotal(@RequestParam Long accountId) {
        return jdbcTransactionRepository.getIncomingWithRunningTotal(accountId);
    }

    @PostMapping("/transfer")
    @ResponseStatus(HttpStatus.CREATED)
    public void transfer(@RequestBody TransferRequest transferRequest) {
        jdbcTransactionRepository.transfer(transferRequest);
    }
}
