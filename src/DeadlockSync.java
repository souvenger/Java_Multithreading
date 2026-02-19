class DeadlockSync{

    private static final Object lockA = new Object();
    private static final Object lockB = new Object();

    public static void main(String[] args) {

        Thread t1 = new Thread(() -> {
            synchronized (lockA) {
                System.out.println("Thread 1: Holding lockA");

                try { Thread.sleep(100); } catch (Exception e) {}

                System.out.println("Thread 1: Waiting for lockB");
                synchronized (lockB) {
                    System.out.println("Thread 1: Acquired lockB");
                }
            }
        });

        Thread t2 = new Thread(() -> {
            synchronized (lockB) {
                System.out.println("Thread 2: Holding lockB");

                try { Thread.sleep(100); } catch (Exception e) {}

                System.out.println("Thread 2: Waiting for lockA");
                synchronized (lockA) {
                    System.out.println("Thread 2: Acquired lockA");
                }
            }
        });

        t1.start();
        t2.start();
    }
}
