import java.util.concurrent.*;

public class ExecutorServiceExample {
    public static void main(String[] args) throws ExecutionException, InterruptedException {
        //Simple example
        ExecutorService executorService = Executors.newFixedThreadPool(3);
        executorService.execute(new MyRunnable(){
            @Override
            public void run(){
                System.out.println(Thread.currentThread().getName());
            }
        });
//        executorService.shutdown();

        //Submit method and Future object
        Future future1=executorService.submit(new MyRunnable(){
            @Override
            public void run(){
                System.out.println("Submit method 1"+Thread.currentThread().getName());
            }
        });
        Future future=executorService.submit(new MyRunnable(){
            @Override
            public void run(){
                System.out.println("Submit method 2"+Thread.currentThread().getName());
            }
        });
        System.out.println(future.get()+"is Done:-- "+future.isDone());

        //With Callable object as run method of runnable is void but callable can return something
        Future<Integer> future2=executorService.submit(new Callable<Integer>(){
            @Override
            public Integer call() throws Exception {
                System.out.println("Submit method 3"+Thread.currentThread().getName());
                return 22;
            }
        });
        System.out.println("value:-"+ future2.get()+" is Done:-- "+future2.isDone());
        //The Callable interface is similar to the Runnable interface but represents a task that returns a result.

    }
}
