
public class Main {

    public static void main(String[] args) {

        BankAccount account = new BankAccount(5000);

        System.out.println("BANK ACCOUNT SYSTEM");
        System.out.println("-------------------");

        account.displayBalance();

        
        account.deposit(2000);

        
        try {
            account.withdraw(1000);
        }
        catch (InsufficientFundsException e) {
            System.out.println(e.getMessage());
        }

        
        try {
            account.withdraw(10000);
        }
        catch (InsufficientFundsException e) {
            System.out.println(e.getMessage());
        }

        
        account.displayBalance();

       
        account.displayTransactions();
    }
}
