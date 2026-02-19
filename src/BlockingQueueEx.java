import java.util.concurrent.ArrayBlockingQueue;
import java.util.concurrent.BlockingQueue;
import java.util.function.Consumer;

public class BlockingQueueEx {
        public static void main(String[] args) throws Exception {
            BlockingQueue blockingQueue = new ArrayBlockingQueue(3);
            Runnable producer = ()->{
                try {
                   while (true){
                       blockingQueue.put("item");
                       Thread.sleep(1000);
                   }

                } catch (InterruptedException e) {}
            };
            Runnable consumer = ()->{
                try{
                    while (true) {
                        System.out.println(Thread.currentThread().getName()+" "+blockingQueue.take());
                    }
                } catch (InterruptedException e) {
                    throw new RuntimeException(e);
                }
            };
            Thread t1 =new Thread(producer);
            Thread t2 =new Thread(consumer," Consumer-1");
            Thread t3 =new Thread(consumer," Consumer-2");
            t1.start();
            t2.start();
            t3.start();

        }

}
