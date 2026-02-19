public class RaceCondition {
    public static void main(String[] args) {
        Counter counter = new Counter();
//        Thread thread = new Thread(()->{
//            for(int i=0;i<100000;i++) {
//                counter.incCount();
//            }
//            System.out.println(counter.getCount());
//        });
//        Thread thread1 = new Thread(()->{
//            for(int i=0;i<100000;i++) {
//                counter.incCount();
//            }
//            System.out.println(counter.getCount());
//        });
//        thread.start();
//        thread1.start();
        Thread t1 = new Thread(IncrementCounter(counter));
        Thread t2 = new Thread(IncrementCounter(counter));
        t1.start();
        t2.start();

    }

    private static Runnable IncrementCounter (Counter counter){
        return  () -> {
            for(int i=0;i<100000;i++) {
                counter.incCount();
            }
            System.out.println(counter.getCount());
        };
    }
}
