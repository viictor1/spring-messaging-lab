package com.study.notifications;

import java.math.BigDecimal;
import java.util.UUID;

public record OrderCreated(
    UUID id,
    String customer, 
    BigDecimal amount
) {
}