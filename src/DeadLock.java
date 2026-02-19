import java.util.concurrent.locks.Lock;
import java.util.concurrent.locks.ReentrantLock;

public class DeadLock {
    public static void main(String[] args) {

        ReentrantLock lock1 = new ReentrantLock();
        ReentrantLock lock2 = new ReentrantLock();
        Thread t1 = new Thread(()->{
            System.out.println("t1 locking lock1");
            lock1.lock();
            try {
                Thread.sleep(3000);
            }catch (InterruptedException e){}
            System.out.println("t1 locking lock2");
            lock2.lock();

            System.out.println("t1 unlocking lock1");
            lock1.unlock();
            lock2.unlock();
        });
        Thread t2 = new Thread(()->{
            System.out.println("t2 locking lock2");
            lock2.lock();
            try {
                Thread.sleep(3000);
            }catch (InterruptedException e){}
            System.out.println("t2 locking lock1");
            lock1.lock();

            System.out.println("t2 unlocking lock1");
            lock2.unlock();
            lock1.unlock();
        });
        t1.start();
        t2.start();

    }
}
