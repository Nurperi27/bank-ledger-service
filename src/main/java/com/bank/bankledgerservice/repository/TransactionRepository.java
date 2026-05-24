package com.bank.bankledgerservice.repository;

import com.bank.bankledgerservice.dto.request.TransferRequest;
import com.bank.bankledgerservice.dto.response.CategoryAnalyticsResponse;
import com.bank.bankledgerservice.dto.response.ExpenseWithReceiverResponse;
import com.bank.bankledgerservice.dto.response.IncomingTransactionResponse;

import java.util.List;

public interface TransactionRepository {
    //#1
    List<ExpenseWithReceiverResponse> getExpensesWithReceiverNames(Long senderAccountId);
    //#2
    List<CategoryAnalyticsResponse> getCategoryAnalytics(Long senderAccountId);
    //#3
    List<IncomingTransactionResponse> getIncomingWithRunningTotal(Long receiverAccountId);

    //transaction
    void transfer(TransferRequest transferRequest);
}
