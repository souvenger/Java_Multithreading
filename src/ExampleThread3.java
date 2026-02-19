public class ExampleThread3 {
    public static void main(String[] args) {
        Runnable runnable = () -> {
            while (true) {
                try {
                    Thread.sleep(3000);
                }catch (InterruptedException e){
                    e.printStackTrace();
                }
                System.out.println(Thread.currentThread().getName());
            }
        };
        Thread thread1 = new Thread(runnable,"Thread1");
        thread1.setDaemon(true);
        thread1.start();

        Thread thread2 = new Thread(()->{ System.out.println("Thread.currentThread().getName()");});
        thread2.start();

        try {
            Thread.sleep(3000);
        }catch (InterruptedException e){
            e.printStackTrace();
        }
    }
}
