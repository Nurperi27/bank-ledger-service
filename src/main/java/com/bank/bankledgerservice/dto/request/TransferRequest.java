package com.bank.bankledgerservice.dto.request;

import java.math.BigDecimal;
import java.time.LocalDateTime;

//TransferRequest will only be needed if you are doing the endpoint of creating a transfer: POST /api/transactions/transfer
public record TransferRequest(Long senderAccountId, Long receiverAccountId, BigDecimal amount, String category, String description) {}
