package com.bank.bankledgerservice.model;

import lombok.*;
import lombok.experimental.FieldDefaults;

import java.math.BigDecimal;
import java.time.LocalDateTime;

@AllArgsConstructor
@NoArgsConstructor
@Data
@FieldDefaults(level = AccessLevel.PRIVATE)
@ToString
public class Transaction {
    Long id;
    Long senderAccountId;
    Long receiverAccountId;
    BigDecimal amount;
    String category;
    String description;
    LocalDateTime transactionDate;
}
