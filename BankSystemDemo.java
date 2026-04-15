abstract class BankAccount {
    private static int totalAccounts = 0;

    protected String accountHolder;
    protected int accountNumber;
    protected double balance;

    public BankAccount(String accountHolder, int accountNumber, double balance) {
        this.accountHolder = accountHolder;
        this.accountNumber = accountNumber;
        this.balance = balance;
        totalAccounts++;
    }

    public String getAccountHolder() {
        return accountHolder;
    }

    public int getAccountNumber() {
        return accountNumber;
    }

    public double getBalance() {
        return balance;
    }

    public void deposit(double amount) {
        if (amount > 0) {
            balance += amount;
            System.out.println(amount + " deposited into account " + accountNumber);
        } else {
            System.out.println("Invalid deposit amount.");
        }
    }

    public void withdraw(double amount) {
        if (amount <= 0) {
            System.out.println("Invalid withdrawal amount.");
        } else if (amount > balance) {
            System.out.println("Insufficient balance in account " + accountNumber);
        } else {
            balance -= amount;
            System.out.println(amount + " withdrawn from account " + accountNumber);
        }
    }

    public abstract void calculateInterest();

    public void displayAccountInfo() {
        System.out.println("Account Holder : " + accountHolder);
        System.out.println("Account Number : " + accountNumber);
        System.out.println("Balance        : " + balance);
    }

    public static int getTotalAccounts() {
        return totalAccounts;
    }
}

class SavingsAccount extends BankAccount {
    private double interestRate;

    public SavingsAccount(String accountHolder, int accountNumber, double balance, double interestRate) {
        super(accountHolder, accountNumber, balance);
        this.interestRate = interestRate;
    }

    @Override
    public void calculateInterest() {
        double interest = balance * interestRate / 100;
        balance += interest;
        System.out.println("Savings interest added: " + interest);
    }

    @Override
    public void displayAccountInfo() {
        System.out.println("=== Savings Account ===");
        super.displayAccountInfo();
        System.out.println("Interest Rate  : " + interestRate + "%");
    }
}

class CurrentAccount extends BankAccount {
    private double overdraftLimit;

    public CurrentAccount(String accountHolder, int accountNumber, double balance, double overdraftLimit) {
        super(accountHolder, accountNumber, balance);
        this.overdraftLimit = overdraftLimit;
    }

    @Override
    public void withdraw(double amount) {
        if (amount <= 0) {
            System.out.println("Invalid withdrawal amount.");
        } else if (amount > balance + overdraftLimit) {
            System.out.println("Withdrawal exceeds overdraft limit for account " + accountNumber);
        } else {
            balance -= amount;
            System.out.println(amount + " withdrawn from current account " + accountNumber);
        }
    }

    @Override
    public void calculateInterest() {
        System.out.println("Current account usually has no interest.");
    }

    @Override
    public void displayAccountInfo() {
        System.out.println("=== Current Account ===");
        super.displayAccountInfo();
        System.out.println("Overdraft Limit: " + overdraftLimit);
    }
}

public class BankSystemDemo {
    public static void main(String[] args) {
        SavingsAccount acc1 = new SavingsAccount("Jan", 1001, 5000, 4.5);
        CurrentAccount acc2 = new CurrentAccount("Mira", 1002, 3000, 1000);

        System.out.println("\nInitial Account Details:\n");
        acc1.displayAccountInfo();
        System.out.println();
        acc2.displayAccountInfo();

        System.out.println("\n--- Transactions ---\n");

        acc1.deposit(1000);
        acc1.withdraw(2000);
        acc1.calculateInterest();

        System.out.println();

        acc2.deposit(500);
        acc2.withdraw(4000);
        acc2.calculateInterest();

        System.out.println("\nUpdated Account Details:\n");
        acc1.displayAccountInfo();
        System.out.println();
        acc2.displayAccountInfo();

        System.out.println("\n--- Polymorphism Demo ---\n");
        BankAccount[] accounts = {
            acc1,
            acc2,
            new SavingsAccount("Arun", 1003, 7000, 3.0)
        };

        for (BankAccount account : accounts) {
            account.displayAccountInfo();
            account.calculateInterest();
            System.out.println();
        }

        System.out.println("Total Accounts Created: " + BankAccount.getTotalAccounts());
    }
}