package com.bank.bankledgerservice.model;

import lombok.*;
import lombok.experimental.FieldDefaults;

import java.math.BigDecimal;
import java.time.LocalDateTime;

@AllArgsConstructor
@NoArgsConstructor
@Data
@FieldDefaults(level= AccessLevel.PRIVATE)
@ToString
public class Account {
    Long id;
    Long userId;
    String accountNumber;
    BigDecimal balance;
    String currency;
    LocalDateTime createdAt;
}
