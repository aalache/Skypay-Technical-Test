package com.skypay.banking.services;

public interface AccountService {
    void deposit(int amount);
    void withdraw(int amount);
    void printStatement();
}
