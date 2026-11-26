import exceptions.AccountException;
import exceptions.AccountNotFoundException;
import exceptions.DuplicateUserIdException;
import exceptions.InvalidInputException;
import exceptions.InvalidPasswordException;
import exceptions.NonZeroBalanceException;
import exceptions.PasswordMismatchException;
import exceptions.WrongPasswordException;
import model.BankAccount;
import model.CheckingAccount;

import java.io.IOException;
import java.util.ArrayList;
import java.util.List;
import java.util.Scanner;

public class ClientInterface {

    private final List<BankAccount> accounts = new ArrayList<>();

    private final Scanner scanner = new Scanner(System.in);

    // Номери рахунків видаються послідовно
    private long nextAccountNumber = 100001;

    private List<String> options = List.of(
            "1 - Create account",
            "2 - Delete account",
            "3 - Make account deposit",
            "4 - Make account withdrawal",
            "5 - Print account info",
            "6 - Exit"
    );

    public void start() throws IOException {

        String option;
        while (true) {
            printMainMenu();
            if (!scanner.hasNext()) {
                return; // кінець введення
            }
            option = scanner.next();

            try {
                switch (parseOption(option)) {
                    case 1:
                        addNewAccount();
                        break;
                    case 2:
                        deleteAccount();
                        break;
                    case 3:
                        deposit();
                        break;
                    case 4:
                        withdraw();
                        break;
                    case 5:
                        printInfo();
                        break;
                    case 6:
                        return;
                    default:
                        System.err.println("Error: Please enter a valid choice (1 thru 6)\n");
                }
            } catch (AccountException e) {
                // Будь-яка помилка, пов'язана з рахунком: повідомляємо і повертаємось у меню
                System.err.println("Error: " + e.getMessage() + "\n");
            }
        }

    }

    private void printMainMenu() throws IOException {
        System.out.println("\n****************");
        System.out.println("Banking system: ");
        System.out.println("****************");
        options.forEach(System.out::println);
        System.out.print("\n>>> Choose your option: ");
    }

    private void addNewAccount() {

        System.out.println("\n****************");
        System.out.println("Creating new account: ");
        System.out.println("****************");

        System.out.print(">>> Enter customer name: ");
        var name = scanner.next();
        System.out.print(">>> Enter user id: ");
        var userId = parseUserId(scanner.next());
        System.out.print(">>> Enter user password: ");
        String password = scanner.next();
        System.out.print(">>> Confirm password: ");
        String confirmPassword = scanner.next();

        if (findAccount(userId) != null) {
            throw new DuplicateUserIdException("Account with user id " + userId + " already exists");
        }
        validatePassword(password);
        if (!password.equals(confirmPassword)) {
            throw new PasswordMismatchException("Password and confirmation do not match");
        }

        BankAccount account = new CheckingAccount(name, nextAccountNumber++, userId, password);
        accounts.add(account);

        System.out.println("\nAccount #" + account.getAccountNumber() + " for " + name + " was created successfully");
    }

    private void deleteAccount() {

        System.out.println("\n****************");
        System.out.println("Deleting account: ");
        System.out.println("****************");

        System.out.print(">>> Enter user id: ");
        var userId = scanner.next();
        System.out.print(">>> Enter user password: ");
        var password = scanner.next();

        BankAccount account = authenticate(userId, password);
        if (account.getAccountBalance() != 0) {
            throw new NonZeroBalanceException(String.format(
                    "Account balance is %.2f. Withdraw all funds before deleting the account",
                    account.getAccountBalance()));
        }
        accounts.remove(account);

        System.out.println("\nAccount of user " + userId + " was deleted successfully");
    }

    private void deposit() {

        System.out.println("\n****************");
        System.out.println("Making a deposit: ");
        System.out.println("****************");

        System.out.print(">>> Enter user id: ");
        var userId = scanner.next();
        System.out.print(">>> Enter user password: ");
        var password = scanner.next();
        System.out.print(">>> Enter amount: ");
        var amount = scanner.next();

        BankAccount account = authenticate(userId, password);
        account.deposit(parseAmount(amount));

        System.out.printf("%nDeposit successful. Current balance: %.2f%n", account.getAccountBalance());
    }

    private void withdraw() {

        System.out.println("\n****************");
        System.out.println("Making a withdrawal: ");
        System.out.println("****************");

        System.out.print(">>> Enter user id: ");
        var userId = scanner.next();
        System.out.print(">>> Enter user password: ");
        var password = scanner.next();
        System.out.print(">>> Enter amount: ");
        var amount = scanner.next();

        BankAccount account = authenticate(userId, password);
        account.withdraw(parseAmount(amount));

        System.out.printf("%nWithdrawal successful. Current balance: %.2f%n", account.getAccountBalance());
    }

    private void printInfo() {

        System.out.println("\n****************");
        System.out.println("Printing account info: ");
        System.out.println("****************");

        System.out.print(">>> Enter user id: ");
        var userId = scanner.next();
        System.out.print(">>> Enter user password: ");
        var password = scanner.next();

        BankAccount account = authenticate(userId, password);

        System.out.println("\nAccount info: ");

        System.out.println(" - account number: " + account.getAccountNumber());
        System.out.println(" - customer name: " + account.getCustomerName());
        System.out.printf(" - account balance: %.2f%n", account.getAccountBalance());
        System.out.println(" - account type: Checking");
        if (account instanceof CheckingAccount checking) {
            System.out.printf(" - account daily withdrawal limit: %.2f%n", checking.getDailyWithdrawalLimit());
        }

        System.out.print("\nPress Enter to return to main menu...");

        // Залишок рядка після введення пароля, потім чекаємо натискання Enter
        scanner.nextLine();
        if (scanner.hasNextLine()) {
            scanner.nextLine();
        }
    }

    // ---------------- Допоміжні методи ----------------

    private int parseOption(String option) {
        try {
            return Integer.parseInt(option);
        } catch (NumberFormatException e) {
            return -1; // некоректний пункт меню обробляється в default
        }
    }

    private Long parseUserId(String input) {
        try {
            long id = Long.parseLong(input);
            if (id <= 0) {
                throw new InvalidInputException("User id must be a positive number, got: " + input);
            }
            return id;
        } catch (NumberFormatException e) {
            throw new InvalidInputException("User id must be a number, got: " + input);
        }
    }

    private double parseAmount(String input) {
        try {
            return Double.parseDouble(input.replace(',', '.'));
        } catch (NumberFormatException e) {
            throw new InvalidInputException("Amount must be a number, got: " + input);
        }
    }

    // Пароль: щонайменше 8 символів і хоча б одна цифра
    private void validatePassword(String password) {
        if (password.length() < 8) {
            throw new InvalidPasswordException("Password must be at least 8 characters long");
        }
        boolean hasDigit = false;
        for (char c : password.toCharArray()) {
            if (Character.isDigit(c)) {
                hasDigit = true;
                break;
            }
        }
        if (!hasDigit) {
            throw new InvalidPasswordException("Password must contain at least one digit");
        }
    }

    private BankAccount findAccount(Long userId) {
        for (BankAccount account : accounts) {
            if (account.getUserId().equals(userId)) {
                return account;
            }
        }
        return null;
    }

    // Пошук рахунку та перевірка пароля - потрібні для всіх операцій, крім створення
    private BankAccount authenticate(String userIdInput, String password) {
        Long userId = parseUserId(userIdInput);
        BankAccount account = findAccount(userId);
        if (account == null) {
            throw new AccountNotFoundException("Account with user id " + userId + " not found");
        }
        if (!account.getUserPassword().equals(password)) {
            throw new WrongPasswordException("Wrong password for user id " + userId);
        }
        return account;
    }

}
