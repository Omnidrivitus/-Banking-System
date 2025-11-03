package Bank;

import Bank.Account.Bank;

import java.util.Scanner;

public class Main {
    //User friendly Menu
    public static void showMenu() {
        int choice;
        Bank bank = new Bank();// Instantiation of  Bank class
        Scanner input = new Scanner(System.in);//Shortcut for when i wanna write in the console


        bank.loadAccounts();//Loads info of my saved accounts
        do {
            //Main menu Interface
            System.out.println("Welcome to Vitus Bank");
            System.out.println("1. Create Account");
            System.out.println("2. Find Account");
            System.out.println("3. Deposit");
            System.out.println("4. Withdraw");
            System.out.println("5. Transfer");
            System.out.println("6. Check Balance");
            System.out.println("7. View Account Details");
            System.out.println("8. Display Total Funds");
            System.out.println("9. View Transaction History");
            System.out.println("0. Exit");

            //Checks if its an integer or Number
            while (!input.hasNextInt()) {
                System.out.println("Invalid input! Please enter a number.");//Shows up if its not a valid number
                input.next();
                System.out.print("Choose an option: ");
            }

            choice = input.nextInt();//Reads the input int
            input.nextLine();//Doesn't Remove ur input and goes to next line

            //Switch statement to handle ur input
            switch (choice) {
                case 1:
                    // Creates a new account and saves changes
                    bank.createAccount();
                    bank.saveToFile();
                    System.out.println();                                                  //|
                    System.out.println("-----------------------------------------");//Spacing|
                    System.out.println();                                                  //|
                    break;
                case 2:
                    // Reload accounts and search for one
                    bank.loadAccounts();
                    bank.findAccount();
                    System.out.println();                                                  //|
                    System.out.println("-----------------------------------------");//Spacing|
                    System.out.println();                                                  //|
                    break;
                case 3:
                    // Deposits funds into an account
                    bank.deposit();
                    bank.saveToFile();
                    System.out.println();                                                  //|
                    System.out.println("-----------------------------------------");//Spacing|
                    System.out.println();                                                  //|
                    break;

                case 4:
                    // Withdraw funds from an account
                    bank.withdraw();
                    bank.saveToFile();
                    System.out.println();                                                  //|
                    System.out.println("-----------------------------------------");//Spacing|
                    System.out.println();                                                  //|
                    break;

                case 5:
                    // Transfer funds between accounts
                    bank.transfer();
                    bank.saveToFile();
                    System.out.println();                                                  //|
                    System.out.println("-----------------------------------------");//Spacing|
                    System.out.println();                                                  //|
                    break;

                case 6:
                    // Check account balance
                    bank.checkBalance();
                    System.out.println();                                                  //|
                    System.out.println("-----------------------------------------");//Spacing|
                    System.out.println();                                                  //|
                    break;

                case 7:
                    // View full account details not in array form
                    bank.viewAccountDetails();
                    System.out.println();                                                  //|
                    System.out.println("-----------------------------------------");//Spacing|
                    System.out.println();                                                  //|
                    break;

                case 8:
                    // Display total funds across all accounts
                    bank.displayTotalFunds();
                    System.out.println();                                                  //|
                    System.out.println("-----------------------------------------");//Spacing|
                    System.out.println();                                                  //|
                    break;

                case 9:
                    // Show transaction history for a selected account
                    bank.viewTransactionHistory();
                    System.out.println();                                                  //|
                    System.out.println("-----------------------------------------");//Spacing|
                    System.out.println();                                                  //|
                    break;

                case 0:
                    // Exit command and message
                    System.out.println("Thank you for using Vitus Bank.");
                    System.out.println();                                                  //|
                    System.out.println("-----------------------------------------");//Spacing|
                    System.out.println();                                                  //|
                    break;

                default:
                    //error handleing
                    System.out.println("Invalid option. Please try again.");
                    System.out.println();                                                  //|
                    System.out.println("-----------------------------------------");//Spacing|
                    System.out.println();                                                  //|
                    break;
            }

        } while (choice != 0); // Loops till user chooses (0) to Exit
    }

    public static void main(String[] args) {
        showMenu();//Starts ur program
    }

}