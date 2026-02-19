import java.util.concurrent.locks.ReentrantLock;

public class CounterLock {
    private int count =0;

    //Reentrant Lock : a lock that can be locked more than one times by a thread and it has to be unlocked same no of times .

    private ReentrantLock Lock=new ReentrantLock();

    public void inc(){
        try {
            Lock.lock();
            this.count++;
        }finally {
            Lock.unlock();
        }
    }

    public int getCount(){
        try {
            Lock.lock();
            return this.count;
        }
        finally {
            Lock.unlock();
        }
    }
}
