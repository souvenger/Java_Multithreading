import java.util.concurrent.ConcurrentHashMap;

public class RaceCondintionEx2 {
    public static void main(String[] args) {
        ConcurrentHashMap concurrentHashMap = new ConcurrentHashMap();

        Thread t1=new Thread(MyTask(concurrentHashMap));
        Thread t2 = new Thread(MyTask(concurrentHashMap));
        t1.start();
        t2.start();
    }
    private static Runnable MyTask(ConcurrentHashMap concurrentHashMap) {
        return () -> {
            for (int i = 1; i <= 100000; i++) {
                if(concurrentHashMap.containsKey("key")){

                    String val= concurrentHashMap.remove("key").toString();
                    if(val==null){
                        System.out.println("key is null"+i);
                    }
                }
                else{
                    concurrentHashMap.put("key","value");
                }
            }
        };
    }
}
