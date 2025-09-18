import java.util.Scanner;


class BankAccount {
    private double balance;

    public BankAccount(double initialBal) {
        if (initialBal >= 0) {
            this.balance = initialBal;
        } else {
            this.balance = 0;
            System.out.println("Invalid initial balance. Setting balance to 0.");
        }
    }

    public double getBalance() {
        return balance;
    }

    public boolean withdraw(double amount) {
        if (amount > 0 && amount <= balance) {
            balance -= amount;
            return true;
        } else {
            System.out.println("Insufficient balance or invalid amount.");
            return false;
        }
    }

    public void deposit(double amount) {
        if (amount > 0) {
            balance += amount;
            System.out.println("Deposit successful. You deposited: " + amount);
        } else {
            System.out.println("Invalid deposit amount.");
        }
    }
}


class ATM {
    private BankAccount account;

    public ATM(BankAccount account) {
        this.account = account;
    }

    public void displayMenu() {
        System.out.println("\nATM Menu:");
        System.out.println("1. Withdraw");
        System.out.println("2. Deposit");
        System.out.println("3. Check Balance");
        System.out.println("4. Exit");
        System.out.print("Choose an option: ");
    }

    public void withdraw(double amount) {
        if (account.withdraw(amount)) {
            System.out.println("Withdrawal successful. You withdrew: " + amount);
        }
    }

    public void deposit(double amount) {
        account.deposit(amount);
    }

    public void checkBalance() {
        System.out.println("Your current balance is: " + account.getBalance());
    }

    public boolean isValidOption(int option) {
        return option >= 1 && option <= 4;
    }
}


public class ATMInterface {
    public static void main(String[] args) {
        Scanner scanner = new Scanner(System.in);

        
        BankAccount bankAccount = new BankAccount(1000.0);
        ATM atm = new ATM(bankAccount);

        int option;
        do {
            
            atm.displayMenu();
            option = scanner.nextInt();

            
            if (atm.isValidOption(option)) {
                switch (option) {
                    case 1:
                        System.out.print("Enter amount to withdraw: ");
                        double withdrawAmount = scanner.nextDouble();
                        atm.withdraw(withdrawAmount);
                        break;

                    case 2:
                        System.out.print("Enter amount to deposit: ");
                        double depamt = scanner.nextDouble();
                        atm.deposit(depamt);
                        break;

                    case 3:
                        atm.checkBalance();
                        break;

                    case 4:
                        System.out.println("Thank you for using the ATM. Goodbye!");
                        break;

                    default:
                        System.out.println("Invalid option.");
                }
            } else {
                System.out.println("Invalid menu option. Please try again.");
            }

        } while (option != 4);

        scanner.close();
    }
}
