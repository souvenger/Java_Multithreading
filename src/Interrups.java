public class Interrups {
    /*
      Start a task and stop it after 10 min
      Internall executor.shutdown() and future.cancel(true) both do t.interrupt()
     */
    public static void main(String[] args) {
        Thread t = new Thread(() -> {
            // do something

            while(!Thread.currentThread().isInterrupted()){
                // proceed with
            }

        });
        t.start();

        // wait for 10 mins

        t.interrupt();
    }

}
