import java.util.concurrent.TimeUnit;
import java.util.concurrent.locks.Lock;
import java.util.concurrent.locks.ReentrantLock;


//public class BankAccount {
//    private int balance = 100;
//
//    public void withdraw(int amount) {
//        System.out.println(Thread.currentThread().getName() + " attempting to withdraw " + amount);
//
//        if (balance >= amount) {
//            System.out.println(Thread.currentThread().getName() + " proceeding with withdrawal ");
//            try {
//                Thread.sleep(3000); // Simulate time taken to process the withdrawal
//            } catch (InterruptedException e) {
//            }
//            balance -= amount;
//            System.out.println(Thread.currentThread().getName() + " completed withdrawal. Remaining balance: " + balance);
//
//        } else {
//            System.out.println(Thread.currentThread().getName() + " insufficient balance ");
//        }
//
//    }
//}


//with extrinsic lock
public class BankAccount {
    private int balance = 100;
    private final Lock lock = new ReentrantLock();

    public void withdraw(int amount) {
        System.out.println(Thread.currentThread().getName() + " attempting to withdraw " + amount);
        try {
//            lock.lock();
            if (lock.tryLock(1000, TimeUnit.MILLISECONDS)) {
                if (balance >= amount) {
                    try {
                        System.out.println(Thread.currentThread().getName() + " proceeding with withdrawal");
                        Thread.sleep(3000); // Simulate time taken to process the withdrawal
                        balance -= amount;
                        System.out.println(Thread.currentThread().getName() + " completed withdrawal. Remaining balance: " + balance);
                    } catch (Exception e) {
                        Thread.currentThread().interrupt();
                    } finally {
                        lock.unlock();
                    }
                } else {
                    System.out.println(Thread.currentThread().getName() + " insufficient balance");
                }
            } else {
                System.out.println(Thread.currentThread().getName() + " could not acquire the lock, will try later");
            }
        } catch (Exception e) {
            Thread.currentThread().interrupt();
        }
    }
}