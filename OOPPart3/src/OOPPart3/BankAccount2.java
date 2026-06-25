package OOPPart3;

public class BankAccount2 {

    private double balance;

    public BankAccount2(double balance) {
        this.balance = balance;
    }

    public double getBalance() {
        return balance;
    }

    public void withdraw(double amount) {

        if(amount > balance) {
            System.out.println("Insufficient funds");
        }
        else {
            balance -= amount;
            System.out.println("New balance: " + balance);
        }
    }


    public static void main(String[] args) {

        BankAccount2 details = new BankAccount2(70000);

        try {
            System.out.println("Balance after withdrawal:");
            details.withdraw(80000);
        }

        catch(ArithmeticException e) {
            System.out.println("Insufficient funds");
        }

        finally {
            System.out.println("Execution completed");
        }
    }
}