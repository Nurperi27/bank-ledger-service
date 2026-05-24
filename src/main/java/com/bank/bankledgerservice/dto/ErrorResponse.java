package com.bank.bankledgerservice.dto;

import lombok.Builder;

@Builder
public record ErrorResponse(int status, String message) {}
