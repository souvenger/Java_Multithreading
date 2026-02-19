import java.util.concurrent.ExecutorService;
import java.util.concurrent.Executors;

public class ThreadPoolEx {
    public static void main(String[] args) {
        int cpus = Runtime.getRuntime().availableProcessors();
        System.out.println("CPU Count: " + cpus);
        ExecutorService executor = Executors.newFixedThreadPool(cpus);
        ExecutorService executor2 = Executors.newCachedThreadPool(); // threads created and deleted on basis of tasks after some time
        ExecutorService executor3 = Executors.newScheduledThreadPool(cpus); // u can schedule tasks and also give periods
        ExecutorService executor4 = Executors.newSingleThreadExecutor(); // pool with one thread only to ensure task executed sequentially


        //if cpu intesive task then go with no of thread as no of cores -- its ideal
        //if IO ops then u can go with more threads as they can do their ops independently which dont require CPUs

        for (int i = 0; i < 10; i++) {
            executor.execute(() -> {
                System.out.println(Thread.currentThread().getName());
//                new Task();
            });
        }
    }
    static class Task implements Runnable {
        @Override
        public void run() {
            System.out.println("Heeyyy");
        }
    }

}
