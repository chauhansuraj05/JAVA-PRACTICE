

public class BankAccount {
    
    private static double interestRate = 5.0; 

  
    private double balance;
    private final int accountId; 
    private static int nextId = 1;


    private static final DecimalFormat df = new DecimalFormat("0.00");

  
    public BankAccount() {
        this.balance = 1000.0;
        this.accountId = nextId++;
    }

    // Static method to update interest rate for all accounts
    public static void updateInterestRate(double newRate) {
        if (newRate < 0) {
            System.out.println("Interest rate cannot be negative.");
            return;
        }
        interestRate = newRate;
        System.out.println("Updated interest rate to " + interestRate + "% for all accounts.\n");
    }

    // Non-static method: deposit amount
    public void deposit(double amount) {
        if (amount <= 0) {
            System.out.println("Deposit amount must be positive.");
            return;
        }
        balance += amount;
        System.out.println("Account #" + accountId + ": Deposited $" + df.format(amount) + ". New balance = $" + df.format(balance));
    }

    // Non-static method: withdraw amount if sufficient funds
    public void withdraw(double amount) {
        if (amount <= 0) {
            System.out.println("Withdrawal amount must be positive.");
            return;
        }
        if (amount > balance) {
            System.out.println("Account #" + accountId + ": Insufficient funds!");
            return;
        }
        balance -= amount;
        System.out.println("Account #" + accountId + ": Withdrew $" + df.format(amount) + ". New balance = $" + df.format(balance));
    }

    // Non-static method: display account info (balance + current interest rate)
    public void displayAccountInfo() {
        System.out.println("---- Account #" + accountId + " details ----");
        System.out.println("Balance: $" + df.format(balance));
        System.out.println("Current interest rate (for all accounts): " + df.format(interestRate) + "%\n");
    }

    // Extra helper: apply simple interest for one year (not requested but useful)
    public void applyAnnualInterest() {
        double interest = balance * (interestRate / 100.0);
        balance += interest;
        System.out.println("Account #" + accountId + ": Applied annual interest $" + df.format(interest) + ". New balance = $" + df.format(balance));
    }

    // Main method demonstrating usage
    public static void main(String[] args) {
        System.out.println("Creating two bank accounts (acc1 and acc2). Each starts with $1000.");
        BankAccount acc1 = new BankAccount();
        BankAccount acc2 = new BankAccount();

        acc1.displayAccountInfo();
        acc2.displayAccountInfo();

        // Update interest rate using static method
        updateInterestRate(6.5); // change to 6.5%

        // Perform deposit and withdrawal operations on both accounts
        acc1.deposit(500);    // acc1: +500
        acc1.withdraw(200);   // acc1: -200

        acc2.deposit(1000);   // acc2: +1000
        acc2.withdraw(2500);  // acc2: try to withdraw more than balance -> Insufficient funds

        // Apply annual interest to show the effect of static interest rate
        System.out.println();
        acc1.applyAnnualInterest();
        acc2.applyAnnualInterest();

        // Display the account details after transactions
        System.out.println();
        acc1.displayAccountInfo();
        acc2.displayAccountInfo();
    }
}
