
import java.util.ArrayList;

public class BankAccount {

    private double balance;
    private ArrayList<String> transactions;

    public BankAccount(double balance) {
        this.balance = balance;
        transactions = new ArrayList<>();
        transactions.add("Account opened with: Rs." + balance);
    }

    
    public void deposit(double amount) {
        if (amount <= 0) {
            System.out.println("Invalid deposit amount!");
            return;
        }

        balance += amount;
        transactions.add("Deposited: Rs." + amount);
        System.out.println("Deposit successful!");
    }

    
    public void withdraw(double amount)
            throws InsufficientFundsException {

        if (amount <= 0) {
            System.out.println("Invalid withdrawal amount!");
            return;
        }

        if (amount > balance) {
            throw new InsufficientFundsException(
                "Insufficient funds! Withdrawal denied."
            );
        }

        balance -= amount;
        transactions.add("Withdrawn: Rs." + amount);
        System.out.println("Withdrawal successful!");
    }

    
    public void displayBalance() {
        System.out.println("Current Balance: Rs." + balance);
    }

    
    public void displayTransactions() {
        System.out.println("\nTransaction History:");

        for (String transaction : transactions) {
            System.out.println(transaction);
        }
    }
}
