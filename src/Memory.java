public class Memory {
    public static void main(String[] args) {
        // both will create different object in their thread stacks even though runnable is same.
//        Object Myobj = new Object();
        MyRunnable myRunnable = new MyRunnable();
        Thread thread1 = new Thread(myRunnable);
        thread1.start();
        Thread thread2 = new Thread(myRunnable);
        thread2.start();
    }

}
