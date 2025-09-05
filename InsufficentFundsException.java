package bankapp;

public class InsufficentFundsException {

    // Custom Exception Class
    static class InsufficentFunds extends Exception {
        private double amount;

        public InsufficentFunds(double amount) {
            super("Insufficient funds: You tried to withdraw ₹" + amount);
            this.amount = amount;
        }

        public double getAmount() {
            return amount;
        }
    }

    // BankAccount Class
    static class BankAccount {
        private double balance;
        private String accountHolder;

        public BankAccount(String accountHolder, double initialBalance) {
            this.accountHolder = accountHolder;
            this.balance = initialBalance;
        }

        public void withdraw(double amount) throws InsufficentFunds {
            if (amount > balance) {
                throw new InsufficentFunds(amount);
            }
            balance -= amount;
            System.out.println("✅ Withdrawal of ₹" + amount + " successful. Remaining balance: ₹" + balance);
        }

        public void deposit(double amount) {
            balance += amount;
            System.out.println("💰 Deposited ₹" + amount + ". New balance: ₹" + balance);
        }

        public double getBalance() {
            return balance;
        }

        public String getAccountHolder() {
            return accountHolder;
        }
    }

    // Main Method
    public static void main(String[] args) {
        BankAccount account = new BankAccount("ARUNKUMAR", 5000.0);

        try {
            account.withdraw(7000.0); // Will trigger exception
        } catch (InsufficentFunds e) {
            System.out.println("⚠️ Exception caught: " + e.getMessage());
            System.out.println("Attempted to withdraw: ₹" + e.getAmount());
        }

        account.deposit(3000.0);

        try {
            account.withdraw(2000.0); // Will succeed
        } catch (InsufficentFunds e) {
            System.out.println("⚠️ Exception caught: " + e.getMessage());
        }
    }
}