public class ThreadLocalExample {

    public static void main(String[] args) {
           ThreadLocal<String> threadLocal = new ThreadLocal<>();
           threadLocal.set("hello");
           System.out.println(threadLocal.get());
           Thread thread =new Thread(()->{
               threadLocal.set("Hello thread 1");
               System.out.println(threadLocal.get());
               threadLocal.remove();
               System.out.println(threadLocal.get());
           });
           thread.start();
           Thread thread1 = new Thread(()->{
               threadLocal.set("Hello thread 2");
               System.out.println(threadLocal.get());
           });
           thread1.start();

    }
}


