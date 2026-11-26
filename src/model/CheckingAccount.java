package model;

import exceptions.DailyLimitExceededException;
import exceptions.InsufficientFundsException;
import exceptions.InvalidAmountException;

import java.time.LocalDate;

/**
 * Поточний рахунок з денним лімітом на зняття коштів.
 */
public class CheckingAccount extends BankAccount {

    private double dailyWithdrawalLimit = 300;

    // Скільки вже знято за поточний день (для перевірки денного ліміту)
    private double withdrawnToday = 0;
    private LocalDate withdrawalDay = LocalDate.now();

    public CheckingAccount(String customerName, Long accountNumber, Long userId, String userPassword) {
        super(customerName, accountNumber, userId, userPassword);
    }

    @Override
    public void deposit(double amount) {
        if (amount <= 0) {
            throw new InvalidAmountException("Deposit amount must be greater than 0, entered: " + amount);
        }
        setAccountBalance(getAccountBalance() + amount);
    }

    @Override
    public void withdraw(double amount) {
        if (amount <= 0) {
            throw new InvalidAmountException("Withdrawal amount must be greater than 0, entered: " + amount);
        }

        // З настанням нового дня лічильник знятих коштів обнуляється
        if (!withdrawalDay.equals(LocalDate.now())) {
            withdrawalDay = LocalDate.now();
            withdrawnToday = 0;
        }

        if (withdrawnToday + amount > dailyWithdrawalLimit) {
            throw new DailyLimitExceededException(String.format(
                    "Daily withdrawal limit %.2f exceeded: already withdrawn today %.2f, still available %.2f",
                    dailyWithdrawalLimit, withdrawnToday, dailyWithdrawalLimit - withdrawnToday));
        }
        if (amount > getAccountBalance()) {
            throw new InsufficientFundsException(String.format(
                    "Insufficient funds: balance %.2f, requested %.2f", getAccountBalance(), amount));
        }

        setAccountBalance(getAccountBalance() - amount);
        withdrawnToday += amount;
    }

    public double getDailyWithdrawalLimit() {
        return dailyWithdrawalLimit;
    }

    public void setDailyWithdrawalLimit(double dailyWithdrawalLimit) {
        if (dailyWithdrawalLimit < 0) {
            throw new InvalidAmountException("Daily withdrawal limit cannot be negative");
        }
        this.dailyWithdrawalLimit = dailyWithdrawalLimit;
    }
}
