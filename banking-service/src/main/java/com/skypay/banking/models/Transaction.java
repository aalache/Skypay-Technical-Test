package com.skypay.banking.models;

import lombok.AllArgsConstructor;
import lombok.Getter;

@Getter
@AllArgsConstructor
public final class Transaction  {
    private final String date;
    private final int amount;
    private final int balanceAfter;

}
