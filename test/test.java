import java.util.Scanner;

class BankAccount {
    private String adminUserName = "admin";
    private String adminPassword = "password";

    protected int accountNumber;
    protected String accountHolderName;
    private double balance;
    private double interestRate;
    public BankAccount(int accountNumber, String accountHolderName, double balance, double interestRate) {
        this.accountNumber = accountNumber;
        this.accountHolderName = accountHolderName;
        this.balance = balance;
        this.interestRate = interestRate;
    }

    public void deposit(int accountNumber, double amount) {
        if (this.accountNumber != accountNumber) {
            System.out.println("Account number mismatch. Deposit failed.");
            return;
        }
        if (amount <= 0) {
            System.out.println("Deposit amount must be positive.");
            return;
        }
        balance += amount;
        System.out.println("Deposited: " + amount + " | New Balance: " + balance);
    }

    public void withdraw(int accountNumber, double amount) {
        if (this.accountNumber != accountNumber) {
            System.out.println("Account number mismatch. Withdrawal failed.");
            return;
        }
        if (amount <= 0) {
            System.out.println("Withdrawal amount must be positive.");
            return;
        }
        if (balance < amount) {
            System.out.println("Insufficient balance. Withdrawal failed.");
            return;
        }
        balance -= amount;
        System.out.println("Withdrawn: " + amount + " | New Balance: " + balance);
    }

    public void displayAccountDetail() {
        System.out.println("Account Number  : " + accountNumber);
        System.out.println("Account Holder  : " + accountHolderName);
        System.out.println("Balance         : " + balance);
        System.out.println("Interest Rate   : " + interestRate + "%");
    }

    public double getBalance(int accountNumber) {
        if (this.accountNumber != accountNumber) {
            System.out.println("Account number mismatch. Cannot retrieve balance.");
            return -1;
        }
        return balance;
    }

    private boolean verifyAdmin(String username, String password) {
        return this.adminUserName.equals(username) && this.adminPassword.equals(password);
    }

    private void updateAdminCredentials(String currentUsername, String currentPassword,
            String newUsername, String newPassword) {
        if (!verifyAdmin(currentUsername, currentPassword)) {
            System.out.println("Admin verification failed. Cannot update credentials.");
            return;
        }
        this.adminUserName = newUsername;
        this.adminPassword = newPassword;
        System.out.println("Admin credentials updated successfully.");
    }

    private void adminUpdate(String username, String password,
            Double newBalance, Double newInterestRate, String newAccountHolderName) {
        if (!verifyAdmin(username, password)) {
            System.out.println("Admin verification failed. Update denied.");
            return;
        }
        if (newBalance != null) {
            this.balance = newBalance;
            System.out.println("Balance updated to: " + this.balance);
        }
        if (newInterestRate != null) {
            this.interestRate = newInterestRate;
            System.out.println("Interest rate updated to: " + this.interestRate + "%");
        }
        if (newAccountHolderName != null && !newAccountHolderName.isEmpty()) {
            this.accountHolderName = newAccountHolderName;
            System.out.println("Account holder name updated to: " + this.accountHolderName);
        }
    }
    void menuUpdateAdminCredentials(String currentUsername, String currentPassword,
            String newUsername, String newPassword) {
        updateAdminCredentials(currentUsername, currentPassword, newUsername, newPassword);
    }

    void menuAdminUpdate(String username, String password,
            Double newBalance, Double newInterestRate, String newAccountHolderName) {
        adminUpdate(username, password, newBalance, newInterestRate, newAccountHolderName);
    }
}

public class test {
    static Scanner sc = new Scanner(System.in);

    public static void main(String[] args) {
        System.out.println("=== Bank Account Setup ===");
        System.out.print("Enter Account Number   : ");
        int accNo = sc.nextInt();
        sc.nextLine();
        System.out.print("Enter Account Holder Name : ");
        String name = sc.nextLine();
        System.out.print("Enter Initial Balance  : ");
        double balance = sc.nextDouble();
        System.out.print("Enter Interest Rate (%) : ");
        double rate = sc.nextDouble();
        sc.nextLine();

        BankAccount acc = new BankAccount(accNo, name, balance, rate);

        int choice;
        do {
            System.out.println("\n========== MENU ==========");
            System.out.println("1. Deposit");
            System.out.println("2. Withdraw");
            System.out.println("3. Display Account Details");
            System.out.println("4. Get Balance");
            System.out.println("5. Admin Panel");
            System.out.println("0. Exit");
            System.out.println("==========================");
            System.out.print("Enter choice: ");
            choice = sc.nextInt();
            sc.nextLine();

            switch (choice) {
                case 1:
                    System.out.print("Enter account number: ");
                    int depAccNo = sc.nextInt();
                    System.out.print("Enter deposit amount: ");
                    double depAmt = sc.nextDouble();
                    sc.nextLine();
                    acc.deposit(depAccNo, depAmt);
                    break;

                case 2:
                    System.out.print("Enter account number: ");
                    int witAccNo = sc.nextInt();
                    System.out.print("Enter withdrawal amount: ");
                    double witAmt = sc.nextDouble();
                    sc.nextLine();
                    acc.withdraw(witAccNo, witAmt);
                    break;

                case 3:
                    acc.displayAccountDetail();
                    break;

                case 4:
                    System.out.print("Enter account number: ");
                    int balAccNo = sc.nextInt();
                    sc.nextLine();
                    double bal = acc.getBalance(balAccNo);
                    if (bal != -1)
                        System.out.println("Current Balance: " + bal);
                    break;

                case 5:
                    adminPanel(acc);
                    break;

                case 0:
                    System.out.println("Exiting. Goodbye!");
                    break;

                default:
                    System.out.println("Invalid choice. Try again.");
            }
        } while (choice != 0);

        sc.close();
    }

    static void adminPanel(BankAccount acc) {
        System.out.print("\nEnter Admin Username : ");
        String username = sc.nextLine();
        System.out.print("Enter Admin Password : ");
        String password = sc.nextLine();

        int choice;
        do {
            System.out.println("\n------- ADMIN PANEL -------");
            System.out.println("1. Update Balance");
            System.out.println("2. Update Interest Rate");
            System.out.println("3. Update Account Holder Name");
            System.out.println("4. Update All (Balance, Rate, Name)");
            System.out.println("5. Change Admin Credentials");
            System.out.println("0. Back to Main Menu");
            System.out.println("---------------------------");
            System.out.print("Enter choice: ");
            choice = sc.nextInt();
            sc.nextLine();

            switch (choice) {
                case 1:
                    System.out.print("Enter new balance: ");
                    double newBal = sc.nextDouble();
                    sc.nextLine();
                    acc.menuAdminUpdate(username, password, newBal, null, null);
                    break;

                case 2:
                    System.out.print("Enter new interest rate (%): ");
                    double newRate = sc.nextDouble();
                    sc.nextLine();
                    acc.menuAdminUpdate(username, password, null, newRate, null);
                    break;

                case 3:
                    System.out.print("Enter new account holder name: ");
                    String newName = sc.nextLine();
                    acc.menuAdminUpdate(username, password, null, null, newName);
                    break;

                case 4:
                    System.out.print("Enter new balance: ");
                    double b = sc.nextDouble();
                    System.out.print("Enter new interest rate (%): ");
                    double r = sc.nextDouble();
                    sc.nextLine();
                    System.out.print("Enter new account holder name: ");
                    String n = sc.nextLine();
                    acc.menuAdminUpdate(username, password, b, r, n);
                    break;

                case 5:
                    System.out.print("Enter new admin username: ");
                    String newUser = sc.nextLine();
                    System.out.print("Enter new admin password: ");
                    String newPass = sc.nextLine();
                    acc.menuUpdateAdminCredentials(username, password, newUser, newPass);
                    username = newUser;
                    password = newPass;
                    break;

                case 0:
                    System.out.println("Returning to main menu.");
                    break;

                default:
                    System.out.println("Invalid choice. Try again.");
            }
        } while (choice != 0);
    }
}
