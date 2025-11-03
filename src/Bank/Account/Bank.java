package Bank.Account;

import java.io.*;
import java.util.ArrayList;
import java.util.List;
import java.util.Scanner;

public class Bank {
    // Stores all bank accounts in file/memory
    public static List<BankAccount> bankAccounts = new ArrayList<>();

    //Creates a new Account for user
    public void createAccount() {
        Scanner input = new Scanner(System.in);//Shortcut for when i wanna write in the console

        System.out.print("Enter Account Holder Name: ");
        String name = input.nextLine();

        System.out.print("Enter Account Type (Savings or Current): ");
        String type = input.nextLine();

        System.out.print("Enter Initial Deposit: ₦");
        double initialDeposit = input.nextDouble();
        input.nextLine();

        //Enter Pin
        System.out.print("Set a 4-digit PIN: ");
        String pin = input.nextLine();

        BankAccount newAccount = new BankAccount(name, type, initialDeposit, pin);
        bankAccounts.add(newAccount);

        System.out.println("Account created successfully!");
        System.out.println("Name: " + name);
        System.out.println("Type: " + type);
        System.out.println("Initial Deposit: ₦" + initialDeposit);
        System.out.println("Account Number: " + newAccount.getAccountNumber());
    }
    // Finds an account by account number
    public void findAccount() {
        Scanner input = new Scanner(System.in);

        System.out.print("Enter Account Number to search: ");
        String accountNumber = input.nextLine();

        boolean found = false;

        for (BankAccount account : bankAccounts) {
            if (account.getAccountNumber().equals(accountNumber)) {
                System.out.println("Account found: " + account);
                found = true;
                break;
            }
        }

        if (!found) {
            System.out.println("Account not found.");
        }
    }
    // Displays the total funds across all accounts
    public void displayTotalFunds() {
        double total = 0;
        for (BankAccount acc : bankAccounts) {
            total += acc.getBalance();
        }
        System.out.println("Total Funds in Bank: ₦" + total);
    }

    // Handles deposits with PIN verification
    public void deposit() {
        Scanner input = new Scanner(System.in);
        System.out.print("Enter your Account Number: ");
        String accountNumber = input.nextLine();

        boolean found = false;
        for (BankAccount account : bankAccounts) {
            if (account.getAccountNumber().equals(accountNumber)) {
                System.out.print("Enter your PIN: ");
                String enterPin = input.nextLine();

                if (!account.getPin().equals(enterPin)) {
                    System.out.println("Incorrect PIN! Transaction canceled.");
                    return;
                }

                System.out.print("Enter amount to deposit: ₦");
                double amount = input.nextDouble();

                if (amount > 0) {
                    account.deposit(amount);
                    System.out.println("₦" + amount + " deposited successfully!");
                    System.out.println("New Balance: ₦" + account.getBalance());
                } else {
                    System.out.println("Invalid deposit amount!");
                }

                found = true;
                break;
            }
        }

        if (!found) {
            System.out.println("Account not found!");
        }
    }

    // Handles withdrawals with PIN verification
    public void withdraw() {
        Scanner input = new Scanner(System.in);
        System.out.print("Enter your Account Number: ");
        String accountNumber = input.nextLine();

        boolean found = false;
        for (BankAccount account : bankAccounts) {
            if (account.getAccountNumber().equals(accountNumber)) {
                System.out.print("Enter your PIN: ");
                String enterPin = input.nextLine();

                if (!account.getPin().equals(enterPin)) {
                    System.out.println("Incorrect PIN! Transaction canceled.");
                    return;
                }

                System.out.print("Enter amount to withdraw: ₦");
                double amount = input.nextDouble();

                if (amount <= 0) {
                    System.out.println("Invalid amount!");
                } else if (amount > account.getBalance()) {
                    System.out.println("Insufficient funds!");
                } else {
                    account.withdraw(amount);
                    System.out.println("₦" + amount + " withdrawn successfully!");
                    System.out.println("New Balance: ₦" + account.getBalance());
                }

                found = true;
                break;
            }
        }

        if (!found) {
            System.out.println("Account not found!");
        }
    }

    // Transfers funds between two accounts
    public void transfer() {
        Scanner input = new Scanner(System.in);

        System.out.print("Enter your Account Number: ");
        String fromAccountNumber = input.nextLine();

        BankAccount fromAccount = null;
        BankAccount toAccount = null;
        for (BankAccount account : bankAccounts) {
            if (account.getAccountNumber().equals(fromAccountNumber)) {
                fromAccount = account;
                break;
            }
        }

        if (fromAccount == null) {
            System.out.println("Sender account not found!");
            return;
        }

        System.out.print("Enter your PIN: ");
        String enteredPin = input.nextLine();

        if (!fromAccount.getPin().equals(enteredPin)) {
            System.out.println("Incorrect PIN! Transfer canceled.");
            return;
        }

        System.out.print("Enter recipient's Account Number: ");
        String toAccountNumber = input.nextLine();

        for (BankAccount account : bankAccounts) {
            if (account.getAccountNumber().equals(toAccountNumber)) {
                toAccount = account;
                break;
            }
        }

        if (toAccount == null) {
            System.out.println("Recipient account not found!");
            return;
        }

        System.out.print("Enter amount to transfer: ₦");
        double amount = input.nextDouble();

        if (amount <= 0) {
            System.out.println("Invalid transfer amount!");
            return;
        }

        if (amount > fromAccount.getBalance()) {
            System.out.println("Insufficient funds!");
            return;
        }

        fromAccount.withdraw(amount);
        toAccount.deposit(amount);
        fromAccount.addTransaction("Transferred ₦" + amount + " to " + toAccountNumber);
        toAccount.addTransaction("Received ₦" + amount + " from " + fromAccountNumber);

        System.out.println("₦" + amount + " transferred successfully!");
        System.out.println("Your new balance: ₦" + fromAccount.getBalance());
    }

    // Displays account balance by number
    public void checkBalance() {
        Scanner input = new Scanner(System.in);
        System.out.print("Enter your Account Number: ");
        String accountNumber = input.nextLine();

        boolean found = false;
        for (BankAccount account : bankAccounts) {
            if (account.getAccountNumber().equals(accountNumber)) {
                System.out.println("Dear " + account.getAccountName() +
                        ", Your Balance is ₦" + account.getBalance());
                found = true;
                break;
            }
        }

        if (!found) {
            System.out.println("Account not found!");
        }
    }

    // Shows account details
    public void viewAccountDetails() {
        Scanner input = new Scanner(System.in);
        System.out.print("Enter Account Number to search: ");
        String accountNumber = input.nextLine();

        boolean found = false;
        for (BankAccount account : bankAccounts) {
            if (account.getAccountNumber().equals(accountNumber)) {
                System.out.println("Name: " + account.getAccountName());
                System.out.println("Account Number: " + account.getAccountNumber());
                System.out.println("Type: " + account.getAccountType());
                System.out.println("Balance: ₦" + account.getBalance());
                found = true;
                break;
            }
        }

        if (!found) {
            System.out.println("Account not found.");
        }
    }

    // Views transaction history for a specific account
    public void viewTransactionHistory() {
        Scanner input = new Scanner(System.in);
        System.out.print("Enter Account Number: ");
        String accountNumber = input.nextLine();

        for (BankAccount acc : bankAccounts) {
            if (acc.getAccountNumber().equals(accountNumber)) {
                acc.showTransactionHistory();
                return;
            }
        }

        System.out.println("Account not found!");
    }

    // Saves all account information to a text file
    public void saveToFile() {
        try (BufferedWriter writer = new BufferedWriter(new FileWriter("Server.txt"))) {
            for (BankAccount acc : bankAccounts) {
                writer.write(acc.getAccountNumber() + "," +
                        acc.getAccountName() + "," +
                        acc.getAccountType() + "," +
                        acc.getBalance() + "," +
                        acc.getPin());
                for (String record : acc.getTransactionHistory()) {
                    writer.write("|" + record);
                }
                writer.newLine();
            }
            System.out.println("Accounts saved to Server.txt!");
        } catch (IOException e) {
            System.out.println("Error saving accounts: " + e.getMessage());
        }
    }

    // Loads account information from the text file
    public void loadAccounts() {
        try (BufferedReader reader = new BufferedReader(new FileReader("Server.txt"))) {
            bankAccounts.clear();
            String line;

            while ((line = reader.readLine()) != null) {
                String[] mainParts = line.split("\\|");
                String[] accParts = mainParts[0].split(",");

                String accNumber = accParts[0];
                String accName = accParts[1];
                String accType = accParts[2];
                double balance = Double.parseDouble(accParts[3]);
                String pin = accParts[4];

                BankAccount acc = new BankAccount(accName, accType, balance, pin);
                acc.setAccountNumber(accNumber);

                if (mainParts.length > 1) {
                    for (int i = 1; i < mainParts.length; i++) {
                        acc.addTransaction(mainParts[i]);
                    }
                }

                bankAccounts.add(acc);
            }

            System.out.println("Accounts loaded: " + bankAccounts.size());
        } catch (FileNotFoundException e) {
            System.out.println("No saved accounts yet.");
        } catch (IOException e) {
            System.out.println("Error loading accounts: " + e.getMessage());
        }
    }
}
