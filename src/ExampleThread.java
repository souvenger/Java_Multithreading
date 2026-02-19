public class ExampleThread {

    //Thread creation by implementing Runnable
    public static class Myrunnable implements Runnable{
        @Override
        public void run() {
            System.out.println("New Thread using Runnable implementation");
        }
    }

    public static void main(String[] args) {
        Thread thread1=new Thread(new Myrunnable());
        thread1.start();

        // Thread Creation using Anonymous class by making instance of anonymous class
        Runnable runnable2=new Runnable() {
            @Override
            public void run() {
                System.out.println("New Thread Using Anonymous Class");
            }
        };
        Thread thread2=new Thread(runnable2);
        thread2.start();
        try {
            Thread.sleep(2000);
        }
        catch (InterruptedException e) {
            e.printStackTrace();
        }

        //Thread creation using Lambda Expression
        Runnable runnable3 = () -> {
            System.out.println("New Thread Using Lambda Expression "+Thread.currentThread().getName());
        };
        Thread thread3=new Thread(runnable3,"My thread");
        thread3.start();
    }
}
