package com.study.notifications;

import java.math.BigDecimal;

public record OrderCreated(
    String customer, 
    BigDecimal amount
) {
}