import java.util.*;
import java.util.concurrent.locks.*;

public class MYBlockingQueue<T> {

    private final Queue<T> queue;
    private final int capacity;

    private final ReentrantLock lock;
    private final Condition notFull;
    private final Condition notEmpty;

    public MYBlockingQueue(int capacity) {
        this.capacity = capacity;
        this.queue = new LinkedList<>();
        this.lock = new ReentrantLock();
        this.notFull = lock.newCondition();
        this.notEmpty = lock.newCondition();
    }

    public void put(T item) throws InterruptedException {
        lock.lock();
        try {
            while (queue.size() == capacity) {
                notFull.await();   // wait if buffer is full
            }

            queue.offer(item);
            notEmpty.signal();    // signal waiting consumers
        } finally {
            lock.unlock();
        }
    }

    public T take() throws InterruptedException {
        lock.lock();
        try {
            while (queue.isEmpty()) {
                notEmpty.await(); // wait if buffer is empty
            }

            T item = queue.poll();
            notFull.signal();     // signal waiting producers
            return item;
        } finally {
            lock.unlock();
        }
    }
}

/*
import java.util.*;

public class BoundedBuffer<T> {

    private final Queue<T> queue = new LinkedList<>();
    private final int capacity;

    public BoundedBuffer(int capacity) {
        this.capacity = capacity;
    }

    public synchronized void put(T item) throws InterruptedException {

        // Wait while buffer is full
        while (queue.size() == capacity) {
            wait();   // releases monitor lock
        }

        queue.add(item);
        notifyAll(); // wake up consumers
    }

    public synchronized T take() throws InterruptedException {

        // Wait while buffer is empty
        while (queue.isEmpty()) {
            wait();   // releases monitor lock
        }

        T item = queue.remove();
        notifyAll(); // wake up producers
        return item;
    }
}

 */