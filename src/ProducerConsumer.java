import java.util.concurrent.ArrayBlockingQueue;
import java.util.concurrent.BlockingQueue;

public class ProducerConsumer {
    public static void main(String[] args){

//        BlockingQueue<String> queue = new ArrayBlockingQueue<String>(10);
        MYBlockingQueue<String> queue = new MYBlockingQueue<>(10);
        Runnable producer = () -> {
            try {
                while(true){
                    System.out.println("Producing element by "+Thread.currentThread().getName());
                    queue.put("1");
                    Thread.sleep(1000);
                }
            } catch (InterruptedException e) {
                e.printStackTrace();
            }
        };
        Thread t1 = new Thread(producer, "Producer-1");
        Thread t2 = new Thread(producer, "Producer-2");
        t1.start();
        t2.start();

        Runnable consumer = () -> {
            while(true){
                try {
                    System.out.println("Consuming "+queue.take()+"using"+Thread.currentThread().getName());
                    Thread.sleep(1000);
                } catch (InterruptedException e) {}
            }
        };
        Thread t3 = new Thread(consumer, "Consumer-1");
        Thread t4 = new Thread(consumer, "Consumer-2");
        t3.start();
        t4.start();
    }
}
