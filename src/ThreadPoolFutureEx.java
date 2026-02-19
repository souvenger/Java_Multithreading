import java.awt.*;
import java.util.ArrayList;
import java.util.List;
import java.util.concurrent.Callable;
import java.util.concurrent.ExecutorService;
import java.util.concurrent.Executors;
import java.util.concurrent.Future;

public class ThreadPoolFutureEx {
    public static void main(String[] args) {
        ExecutorService executor = Executors.newFixedThreadPool(8);
        List<Future<Integer>> futures = new ArrayList<>();
        for (int i = 0; i < 10; i++) {
            Future<Integer> future=executor.submit(new Mytask()); //it will make one placeholder to store the return value
            futures.add(future);
        }

        //do your unrelated ops

    }

    public static class Mytask implements Callable<Integer> {
        @Override
        public Integer call() {
            System.out.println("Inside Mytask");
            return 1;
        }
    }
}
