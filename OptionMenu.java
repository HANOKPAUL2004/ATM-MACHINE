package ATMMachine;

import java.io.IOException;
import java.text.DecimalFormat;
import java.util.HashMap;
import java.util.InputMismatchException;
import java.util.Scanner;

public class OptionMenu extends Account {

    Scanner menuInput = new Scanner(System.in);
    DecimalFormat moneyFormat = new DecimalFormat("'$'###,##0.00");

    HashMap<Integer, Integer> data = new HashMap<Integer, Integer>();

    int selection;

    /* Validate Login information customer number and pin number */
    public void getLogin() throws IOException {
        // preset users
        data.put(9876543, 9876);
        data.put(3456789, 3456);

        System.out.println("Welcome to the ATM Project!");

        boolean authenticated = false;

        while (!authenticated) {
            try {
                System.out.print("Enter Your Customer Number: ");
                int enteredCustomer = menuInput.nextInt();

                System.out.print("Enter Your Pin Number: ");
                int enteredPin = menuInput.nextInt();

                if (data.containsKey(enteredCustomer) && data.get(enteredCustomer) == enteredPin) {
                    // set values in Account
                    setCustomerNumber(enteredCustomer);
                    setPinNumber(enteredPin);
                    System.out.println("\nLogin successful!\n");
                    authenticated = true;
                } else {
                    System.out.println("\nWrong Customer Number or Pin Number.\n");
                }

            } catch (InputMismatchException e) {
                System.out.println("\nInvalid character(s). Only numbers.\n");
                menuInput.nextLine(); // clear invalid input
            }
        }

        // After login, go to account menu
        getAccountType();
    }

    /* Display Account Type Menu with selection */
    public void getAccountType() {
        System.out.println("Select the Account you want to access: ");
        System.out.println("Type 1 - Checking Account");
        System.out.println("Type 2 - Saving Account");
        System.out.println("Type 3 - Exit");
        System.out.print("Choice: ");

        try {
            selection = menuInput.nextInt();
        } catch (InputMismatchException e) {
            System.out.println("\nInvalid Choice\n");
            menuInput.nextLine();
            getAccountType();
            return;
        }

        switch (selection) {
            case 1:
                getChecking();
                break;

            case 2:
                getSaving();
                break;

            case 3:
                System.out.println("Thank You for using this ATM, have a nice day :)");
                break;

            default:
                System.out.println("\nInvalid Choice\n");
                getAccountType();
        }
    }

    /* Display Checking Account Menu with selections */
    public void getChecking() {
        System.out.println("\nChecking Account: ");
        System.out.println("Type 1 - View Balance");
        System.out.println("Type 2 - Withdraw Funds");
        System.out.println("Type 3 - Deposit Funds");
        System.out.println("Type 4 - Exit");
        System.out.print("Choice: ");

        try {
            selection = menuInput.nextInt();
        } catch (InputMismatchException e) {
            System.out.println("\nInvalid Choice\n");
            menuInput.nextLine();
            getChecking();
            return;
        }

        switch (selection) {
            case 1:
                System.out.println("Checking Account Balance: " + moneyFormat.format(getCheckingBalance()));
                getAccountType();
                break;

            case 2:
                getCheckingWithdrawInput();
                getAccountType();
                break;

            case 3:
                getCheckingDepositInput();
                getAccountType();
                break;

            case 4:
                System.out.println("Thank You for using this ATM, have a nice day :)");
                break;

            default:
                System.out.println("\nInvalid Choice\n");
                getChecking();
        }

    }

    /* Display Saving Account Menu with selections */
    public void getSaving() {
        System.out.println("\nSaving Account: ");
        System.out.println("Type 1 - View Balance");
        System.out.println("Type 2 - Withdraw Funds");
        System.out.println("Type 3 - Deposit Funds");
        System.out.println("Type 4 - Exit");
        System.out.print("Choice: ");

        try {
            selection = menuInput.nextInt();
        } catch (InputMismatchException e) {
            System.out.println("\nInvalid Choice\n");
            menuInput.nextLine();
            getSaving();
            return;
        }

        switch (selection) {
            case 1:
                System.out.println("Saving Account Balance: " + moneyFormat.format(getSavingBalance()));
                getAccountType();
                break;

            case 2:
                getSavingWithdrawInput();
                getAccountType();
                break;

            case 3:
                getSavingDepositInput();
                getAccountType();
                break;

            case 4:
                System.out.println("Thank You for using this ATM, have a nice day :)");
                break;

            default:
                System.out.println("\nInvalid Choice\n");
                getSaving();
        }
    }
}
