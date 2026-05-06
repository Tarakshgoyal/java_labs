class Account {
    private int balance;
    public Account(int initialBalance) {
        this.balance = initialBalance;
    }
    public synchronized void deposit(int amount) {
        balance += amount;
        System.out.println(Thread.currentThread().getName() +
                " deposite " + amount + ", Balance: " + balance);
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
            account.withdraw(1000);
            try {
                Thread.sleep(300);
            } catch (InterruptedException e) {
                System.out.println(getName() + " interrupt");
            }
        }
    }
}
public class test {
    public static void main(String[] args) throws InterruptedException {
        Account acc = new Account(1000);
        DepositThread t1 = new DepositThread(acc, "Deposit-Thread");
        WithdrawThread t2 = new WithdrawThread(acc, "Withdraw-Thread");
        t1.start();
        t2.start();
        t1.join();
        t2.join();
        System.out.println("Final Balance: " + acc.getBalance());//remove the thread part include the following data members (String adminUserName(default name), string adminpassword(default password)) int accountnumber must only accessed by subclass, accountholdername must only accessed by subclass, double balance only method of this class can access it, provide a constructor to initialize all required data member, implement deposit(int accountnumber,double amount),implement withdraw(int accountnumber,double amount), implement displayaccountdetail(), public getter method getbalance(accountnumber) , private admin-verification system (string username, int password), private method to update default admin username and password must only after valid admin verification, private method that allow direct update of balance , interestrate and accountholdername by admin only after successfull verification
    }
}