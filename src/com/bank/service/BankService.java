package com.bank.service;

import com.bank.model.Account;
import com.bank.exception.*;

public class BankService {

    public void withdraw(Account account, double amount)
            throws InvalidAmountException,
            ExceedsLimitException,
            InactiveAccountException,
            InsufficientBalanceException {

        validateAmount(amount);
        validateAccountStatus(account);
        validateBalance(account, amount);

        account.setBalance(account.getBalance() - amount);
        System.out.println("Withdrawal Successful!");
        System.out.println("Remaining Balance: ₹" + account.getBalance());
    }

    private void validateAmount(double amount)
            throws InvalidAmountException, ExceedsLimitException {

        if (amount <= 0) {
            throw new InvalidAmountException("Amount must be greater than zero.");
        }

        if (amount > 50000) {
            throw new ExceedsLimitException("Withdrawal amount exceeds ₹50,000 limit.");
        }
    }

    private void validateAccountStatus(Account account)
            throws InactiveAccountException {

        if (!account.isActive()) {
            throw new InactiveAccountException("Account is inactive.");
        }
    }

    private void validateBalance(Account account, double amount)
            throws InsufficientBalanceException {

        if (account.getBalance() < amount) {
            throw new InsufficientBalanceException("Insufficient balance.");
        }
    }
}