package com.bank.main;

import com.bank.model.Account;
import com.bank.service.BankService;
import com.bank.exception.*;

public class MainApp {

    public static void main(String[] args) {

        Account account = new Account("ACC123", 40000, true);
        BankService service = new BankService();

        try {
            service.withdraw(account, 60000);   // Change value to test different exceptions
        }
        catch (InvalidAmountException |
               ExceedsLimitException |
               InactiveAccountException |
               InsufficientBalanceException e) {

            System.out.println("Transaction Failed: " + e.getMessage());
        }
        finally {
            System.out.println("Transaction Completed.");
        }
    }
}