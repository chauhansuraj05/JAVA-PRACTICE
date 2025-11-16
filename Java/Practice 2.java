public class BankAccount {
    
    static double interestRate = 5.0; 

    
    double balance = 1000;

    static void updateInterestRate(double newRate) {
        interestRate = newRate;
    }

    
    void deposit(double amount) {
        balance += amount;
        System.out.println("Deposited: $" + amount);
    }

    void withdraw(double amount) {
        if (balance >= amount) {
            balance -= amount;
            System.out.println("Withdrawn: $" + amount);
        } else {
            System.out.println("Insufficient funds!");
        }
    }

    void displayAccountInfo() {
        System.out.println("Balance: $" + balance + ", Interest Rate: " + interestRate + "%");
    }

    
    public static void main(String[] args) {
       
        BankAccount acc1 = new BankAccount();
        BankAccount acc2 = new BankAccount();

       
        BankAccount.updateInterestRate(6.0);

      
        acc1.deposit(500);
        acc1.withdraw(300);

        acc2.deposit(200);
        acc2.withdraw(1500); 

        
        acc1.displayAccountInfo();
        acc2.displayAccountInfo();
    }
}