package Bathroom;

import java.util.concurrent.ExecutorService;
import java.util.concurrent.Executors;

public class Main {

    public static void main(String[] args) {

        BathroomService bathroom = new BathroomService(3);

        Runnable man = () -> {
            try {
                bathroom.useByMen(Thread.currentThread().getName());
            } catch (InterruptedException e) {
                e.printStackTrace();
            }
        };

        Runnable woman = () -> {
            try {
                bathroom.useByWomen(Thread.currentThread().getName());
            } catch (InterruptedException e) {
                e.printStackTrace();
            }
        };

        ExecutorService service= Executors.newFixedThreadPool(6);
        for(int i=0;i<5;i++){
            service.execute(man);
            service.execute(woman);
        }

        service.shutdown();

//        // Create men threads
//        for (int i = 1; i <= 5; i++) {
//            new Thread(man, "Man-" + i).start();
//        }
//
//        // Create women threads
//        for (int i = 1; i <= 5; i++) {
//            new Thread(woman, "Woman-" + i).start();
//        }
    }
}

/*
package Bathroom;

import java.util.concurrent.locks.Condition;
import java.util.concurrent.locks.Lock;
import java.util.concurrent.locks.ReentrantLock;

public class LockBathroomService {

    private final int capacity;
    private int count = 0;
    private String gender = "None";

    private final Lock lock = new ReentrantLock();
    private final Condition menCondition = lock.newCondition();
    private final Condition womenCondition = lock.newCondition();

    public LockBathroomService(int capacity) {
        this.capacity = capacity;
    }

    public void useByMen(String name) throws InterruptedException {
        lock.lock();
        try {
            while (gender.equals("Female") || count == capacity) {
                menCondition.await();
            }

            gender = "Male";
            count++;
            System.out.println(name + " entered. Count=" + count);
        } finally {
            lock.unlock();
        }

        Thread.sleep(1000);

        lock.lock();
        try {
            count--;
            System.out.println(name + " left. Count=" + count);

            if (count == 0) gender = "None";

            womenCondition.signalAll();
            menCondition.signalAll();
        } finally {
            lock.unlock();
        }
    }

    public void useByWomen(String name) throws InterruptedException {
        lock.lock();
        try {
            while (gender.equals("Male") || count == capacity) {
                womenCondition.await();
            }

            gender = "Female";
            count++;
            System.out.println(name + " entered. Count=" + count);
        } finally {
            lock.unlock();
        }

        Thread.sleep(1000);

        lock.lock();
        try {
            count--;
            System.out.println(name + " left. Count=" + count);

            if (count == 0) gender = "None";

            menCondition.signalAll();
            womenCondition.signalAll();
        } finally {
            lock.unlock();
        }
    }
}

 */
