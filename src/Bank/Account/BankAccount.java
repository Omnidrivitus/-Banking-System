package Bank.Account;

import java.io.Serializable;
import java.util.ArrayList;
import java.util.List;
import java.util.Random;



public class BankAccount implements Serializable {// to write objects to File
    private static final long serialVersionUID = 1L;//For Error handling when saving and loading

    //Encapsulated attributes
    private String pin;

    private String accountNumber;
    private String accountType;
    private String accountName;
    private double balance;

    //Stores Transaction History
    private List<String> transactionHistory = new ArrayList<>();

    //Getters
    public String getAccountNumber() {
        return accountNumber;
    }

    public String getAccountType() {
        return accountType;
    }

    public String getAccountName() {
        return accountName;
    }

    public double getBalance() {
        return balance;
    }

    public String getPin() {
        return pin;
    }
    //Setters
    public void setPin(String pin) {
        this.pin = pin;
    }

    public void setAccountNumber(String accountNumber) {
        this.accountNumber = accountNumber;
    }

    public void setAccountType(String accountType) {
        this.accountType = accountType;
    }

    public void setAccountName(String accountName) {
        this.accountName = accountName;
    }

    public void setBalance(double balance) {
        this.balance = balance;
    }
    // Constructors to add a new Account
    public BankAccount(String accountName, String accountType, double balance, String pin) {
        Random random = new Random();
        long number = 1_000_000_000L + random.nextLong(9_000_000_000L);
        this.accountNumber = String.valueOf(number);
        this.accountType = accountType;
        this.accountName = accountName;
        this.balance = balance;
        this.pin = pin;
    }

    //toStrings for Display
    @Override
    public String toString() {
        return "Account Number: " + accountNumber +
                "\nAccount Name: " + accountName +
                "\nAccount Type: " + accountType +
                "\nBalance: ₦" + balance +
                "\nPIN: " + pin;
    }

    // Deposit funds into the account
    public void deposit(double amount) {
        this.balance += amount;
        addTransaction("Deposited ₦" + amount + " | New Balance: ₦" + balance);

    }
    // Withdraw funds from the account with error handling
    public void withdraw(double amount) {
        try {
            if (amount <= balance) {
                this.balance -= amount;
                addTransaction("Withdrew ₦" + amount + " | New Balance: ₦" + balance);
            } else {
                throw new Exception("Insufficient funds!");
            }
        } catch (Exception e) {
            System.out.println(e.getMessage());
        }
    }


    // Adds a transaction record to the history
    public void addTransaction(String detail) {
        transactionHistory.add(detail);
    }

    // Returns the list of transactions
    public List<String> getTransactionHistory() {
        return transactionHistory;
    }

    // Displays all transaction records
    public void showTransactionHistory() {
        if (transactionHistory.isEmpty()) {
            System.out.println("No transactions yet.");
            return;
        }
        System.out.println("Transaction History for " + accountNumber + ":");
        for (String record : transactionHistory) {
            System.out.println("- " + record);
        }
    }




}
