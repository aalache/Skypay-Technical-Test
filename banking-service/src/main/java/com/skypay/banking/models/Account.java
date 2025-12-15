package com.skypay.banking.models;

import java.util.ArrayList;
import java.util.Collection;
import java.util.Collections;
import java.util.List;

import com.skypay.banking.helpers.DateProvider;
import com.skypay.banking.services.AccountService;


public class Account implements AccountService {

    private int balance = 0;
    private final List<Transaction> transactions = new ArrayList<>();
    private final DateProvider dateProvider ;

    public Account(DateProvider dateProvider){
        if (dateProvider == null) {
            throw new IllegalArgumentException("DateProvider cannot be null");
        }
        this.dateProvider = dateProvider;
    }

    @Override
    public void deposit(int amount) {
        validateAmount(amount);
        recordTransaction(amount);
    }

    @Override
    public void withdraw(int amount) {
        validateAmount(amount);
        if(amount > balance){
            throw new IllegalArgumentException("Insufficient balance");
        }
        recordTransaction(-amount);
    }

    @Override
    public void printStatement() {
        System.out.println(" DATE | AMOUNT | BALANCE ");
        List<Transaction> sortedTransactions = new ArrayList<>(this.transactions);
        Collections.reverse(sortedTransactions);
        sortedTransactions.forEach(this::printTransactionLine);
    }


    // =============== Private Methodes (helpers) ==============

    private void recordTransaction(int amount){
        this.balance += amount;
        transactions.add(
            new Transaction(dateProvider.today(), amount, this.balance)
        );
    }

    private void validateAmount(int amount){
        if(amount <= 0){
            throw new IllegalArgumentException("Amount must be positive !!");
        }
    }

    private void printTransactionLine(Transaction t){
        System.out.println(
            t.getDate() + " | " + 
            t.getAmount() + " | " + 
            t.getBalanceAfter()
        );
    }
    
}
