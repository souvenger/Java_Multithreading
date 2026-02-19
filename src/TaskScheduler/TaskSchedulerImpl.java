package TaskScheduler;

import java.util.concurrent.BlockingQueue;
import java.util.concurrent.LinkedBlockingQueue;

public class TaskSchedulerImpl implements TaskSchedule {

    private final BlockingQueue<Runnable> taskqueue;
    private final Thread[] workers;
    private volatile boolean isShutdown = false;

    public TaskSchedulerImpl(int maxWorkers) {
        taskqueue = new LinkedBlockingQueue<>();
        this.workers = new Thread[maxWorkers];
        for (int i = 0; i < maxWorkers; i++) {
            workers[i] = new Thread(new Worker(),"Worker-" + i);
            workers[i].start();
        }
    }

    @Override
    public void schedule(Runnable task) {
        taskqueue.offer(task);
    }
    @Override
    public void shutdown() {
        isShutdown = true;
        for (Thread worker: workers) {
            worker.interrupt();
        }
    }

    private class Worker implements Runnable {
        @Override
        public void run() {
            while (!isShutdown || !taskqueue.isEmpty()) {
                try {
                    Runnable task = taskqueue.take(); // blocks workers, not clients
                    task.run();
                } catch (InterruptedException e) {
                    // Exit if shutdown
                    if (isShutdown) {
                        break;
                    }
                } catch (Exception e) {
                    // Prevent worker death
                    e.printStackTrace();
                }
            }
        }
    }
}
