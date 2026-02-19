public class ExampleThread2 {
    public static class StoppableRunnable implements Runnable {

        private boolean isStopped=false;
        public void stop() {
            this.isStopped=true;
        }
        public boolean isStopped() {
            return isStopped;
        }
        @Override
        public void run() {
            while(!isStopped) {
                try {
                    Thread.sleep(1000);
                    System.out.println("...");

                } catch (InterruptedException e) {
                    e.printStackTrace();
                }
            }
        }
    }

    public static void main(String[] args) {
        StoppableRunnable runnable1 = new StoppableRunnable();
        Thread thread1 = new Thread(runnable1);
        System.out.println("Running");
        thread1.start();
        try{
            Thread.sleep(5000);
        }catch (InterruptedException e){
            e.printStackTrace();
        }
        runnable1.stop();
        System.out.println("Stopped");

    }
}
