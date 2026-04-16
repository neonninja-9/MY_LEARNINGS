package oop;

public class EncapsulationDemo {
    private static class BankAccount {
        private String accountHolder;
        private double balance;

        BankAccount(String accountHolder, double balance) {
            this.accountHolder = accountHolder;
            this.balance = balance;
        }

        public String getAccountHolder() {
            return accountHolder;
        }

        public double getBalance() {
            return balance;
        }

        public void deposit(double amount) {
            if (amount > 0) {
                balance += amount;
            }
        }

        public void withdraw(double amount) {
            if (amount > 0 && amount <= balance) {
                balance -= amount;
            }
        }
    }

    public static void main(String[] args) {
        BankAccount account = new BankAccount("Nisha", 5000);
        account.deposit(1500);
        account.withdraw(1000);

        System.out.println(account.getAccountHolder() + " balance: " + account.getBalance());
    }
}
