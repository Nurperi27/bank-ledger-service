package com.bank.bankledgerservice.dto.response;

import java.math.BigDecimal;

public record CategoryAnalyticsResponse(String category, BigDecimal totalSpent, Long operationsCount) {}
