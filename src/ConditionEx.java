import java.util.concurrent.locks.Condition;
import java.util.concurrent.locks.ReentrantLock;

public class ConditionEx {
    private ReentrantLock lock = new ReentrantLock();
    private Condition conditionMet = lock.newCondition();
    private String monitorObject;
    private int count=0;

    public void method1() throws InterruptedException {
        lock.lock();
        try {
            while (count == 0) { //for spurious wake ups we dont use if statement.
                conditionMet.await();
            }//wait till condition met

            //resume from here
            //return data
        }finally {
            lock.unlock();
        }
    }

    public void method2() throws InterruptedException {
        lock.lock();
        try {
            //do something
            conditionMet.signal();
        }finally {
            lock.unlock();
        }
    }

    //synchronized version
    public synchronized void method3() throws InterruptedException {
        try{
            monitorObject.wait();
            //wait for monitor notify
        }catch (InterruptedException e){}

        //monitor the waiting threads
        monitorObject.notify();

        //notifall
        monitorObject.notifyAll();
    }
}
