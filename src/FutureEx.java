import java.awt.*;
import java.util.ArrayList;
import java.util.List;
import java.util.concurrent.*;

public class FutureEx {


    public static void main(String[] args) throws ExecutionException, InterruptedException {
        ExecutorService executor = Executors.newFixedThreadPool(10);
        List<Future<Integer>> futures = new ArrayList<>();
        for(int i=0;i<10;i++){
            Future<Integer> future = executor.submit(new MyTask());
            futures.add(future);
        }

        for(int i=0;i<10;i++){
            Future<Integer> val = futures.get(i); //blocking call
            System.out.println(val.get());
        }

        executor.shutdown();
    }

    static class MyTask implements Callable<Integer> {
        @Override
        public Integer call() throws Exception {
            System.out.println(Thread.currentThread().getName() + "running");
            return 4;
        }
    }
    /*
        Future future = executor.submit(new mytask());
        future.get() -- blocking main threead will not proceed

        Future future = executor.submit(new mytask());
        future.get()

        Future future = executor.submit(new mytask());
        future.get()

        Future future = executor.submit(new mytask());
        future.get()
     */
}
