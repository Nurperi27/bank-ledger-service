package com.bank.bankledgerservice.dto.response;

import java.math.BigDecimal;
import java.time.LocalDateTime;

public record ExpenseWithReceiverResponse(Long id, BigDecimal amount, String category, String receiverName, LocalDateTime transactionDate) {}
