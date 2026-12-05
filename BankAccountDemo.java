class BankAccount {
    private int balance = 1000;

    synchronized void deposit(int amount) {
        balance += amount;
        System.out.println("Deposited: " + amount
                + ", balance: " + balance);
    }

    synchronized void withdraw(int amount) {
        if (balance >= amount) {
            balance -= amount;
            System.out.println("Withdrew: " + amount
                    + ", balance: " + balance);
        } else {
            System.out.println("Not enough balance to withdraw " + amount);
        }
    }

    synchronized int getBalance() {
        return balance;
    }
}

public class BankAccountDemo {
    public static void main(String[] args) throws InterruptedException {
        BankAccount account = new BankAccount();

        Thread depositor = new Thread(() -> account.deposit(500));
        Thread withdrawer = new Thread(() -> account.withdraw(300));

        depositor.start();
        withdrawer.start();

        depositor.join();
        withdrawer.join();

        System.out.println("Final balance: " + account.getBalance());
    }
}
