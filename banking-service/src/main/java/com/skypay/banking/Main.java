package com.skypay.banking;

import java.text.SimpleDateFormat;
import java.util.Date;

import com.skypay.banking.helpers.DateProvider;
import com.skypay.banking.models.Account;

public class Main {
    public static void main(String[] args) {
        
        // Custom DateProvider that returns predefined dates for each transaction
        DateProvider dateProvider = new DateProvider(){
            private int callCount = 0 ;
            private final String[] dates = {
                "10/01/2012", // First deposit
                "13/01/2012", // Second deposit
                "14/01/2012"  // Withdrawal
            };

            @Override
            public String today() {
                if(callCount < dates.length){
                    return dates[callCount++];
                }
                return new SimpleDateFormat("dd/MM/yyyy").format(new Date());
            }
        };

        // create account
        Account account = new Account(dateProvider);

        // perform transactions
        account.deposit(1000);
        account.deposit(2000);
        account.withdraw(500);

        account.printStatement();
    }
}