class Counter {
    int count = 0;
    synchronized void increment() {
        count++;
    }
}
class MyThread extends Thread {
    Counter counter;
    MyThread(Counter counter) {
        this.counter = counter;
    }
    @Override
    public void run() {
        System.out.println("Thread " + Thread.currentThread().threadId() + " is running");
        System.out.println("Thread " + Thread.currentThread().getName() + " is running");
        for (int i = 1; i <= 5; i++) {
            counter.increment();
            System.out.println("Thread " + Thread.currentThread().threadId() + " " + i);
            System.out.println("Thread " + Thread.currentThread().getName() + " " + i);
            try {
                Thread.sleep(500);
            } catch (InterruptedException e) {
                System.out.println("Thread interrupted");
            }
        }
    }
}
public class thread {
    public static void main(String[] args) throws InterruptedException {
        Counter counter = new Counter();
        MyThread t1 = new MyThread(counter);
        MyThread t2 = new MyThread(counter);
        t1.setName("Thread A");
        t2.setName("Thread B");
        t1.start();
        t2.start();
        try {
            t1.join();
            t2.join();
        } catch (InterruptedException e) {
            System.out.println("Main thread interrupted");
        }
        System.out.println("Final Count: " + counter.count);
        System.out.println("Main thread finished");
    }
}