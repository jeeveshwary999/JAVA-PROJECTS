class Bank {
    private String accountHolderName;
    private int accountNumber;
    private double balance;

    public Bank(String name, int accNo, double initialBalance) {
        accountHolderName = name;
        accountNumber = accNo;
        balance = initialBalance;
    }

    public void deposit(double amount) {
        if (amount > 0) {
            balance += amount;
            System.out.println("Amount Deposited: " + amount);
        } else {
            System.out.println("Invalid Deposit Amount");
        }
    }
    public void withdraw(double amount) {
        if (amount > 0 && amount <= balance) {
            balance -= amount;
            System.out.println("Amount Withdrawn: " + amount);
        } else {
            System.out.println("Insufficient Balance or Invalid Amount");
        }
    }
    public void displayBalance() {
        System.out.println("Account Holder: " + accountHolderName);
        System.out.println("Account Number: " + accountNumber);
        System.out.println("Current Balance: " + balance);
    }
}
public class BankAccount {
    public static void main(String[] args) {

        // Creating object
        Bank acc1 = new Bank("Prathap", 12345, 5000);

        acc1.displayBalance();

        acc1.deposit(2000);
        acc1.withdraw(1500);

        acc1.displayBalance();
    }
}