class Account {
    private int balance;
    public Account(int initialBalance) {
        this.balance = initialBalance;
    }
    public synchronized void deposit(int amount) {
        balance += amount;
        System.out.println(Thread.currentThread().getName() +
                " deposited " + amount + ", Balance: " + balance);
    }
    public synchronized void withdraw(int amount) {
        if (balance >= amount) {
            balance -= amount;
            System.out.println(Thread.currentThread().getName() +
                    " withdrew " + amount + ", Balance: " + balance);
        } else {
            System.out.println(Thread.currentThread().getName() +
                    " tried to withdraw " + amount + " but insufficient balance!");
        }
    }
    public synchronized int getBalance() {
        return balance;
    }
}
class DepositThread extends Thread {
    Account account;
    DepositThread(Account account, String name) {
        this.account = account;
        setName(name);
    }
    @Override
    public void run() {
        for (int i = 1; i <= 3; i++) {
            account.deposit(500);

            try {
                Thread.sleep(300);
            } catch (InterruptedException e) {
                System.out.println(getName() + " interrupted");
            }
        }
    }
}
class WithdrawThread extends Thread {
    Account account;
    WithdrawThread(Account account, String name) {
        this.account = account;
        setName(name);
    }
    @Override
    public void run() {
        for (int i = 1; i <= 3; i++) {
            account.withdraw(400);
            try {
                Thread.sleep(300);
            } catch (InterruptedException e) {
                System.out.println(getName() + " interrupted");
            }
        }
    }
}
public class thread_sync {
    public static void main(String[] args) throws InterruptedException {
        Account acc = new Account(1000);
        DepositThread t1 = new DepositThread(acc, "Deposit-Thread");
        WithdrawThread t2 = new WithdrawThread(acc, "Withdraw-Thread");
        t1.start();
        t2.start();
        t1.join();
        t2.join();
        System.out.println("Final Balance: " + acc.getBalance());
    }
}