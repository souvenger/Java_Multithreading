public class StaticSynchronized {
    //Depends everything on the monitor object

    private static Object monitorObj = null;

    //ensures that if even a single thread is using any of the method no other thread can access it because the instance is synchronized.

    // using synchronized keyword in method
    public static synchronized void setMonitorObject(Object monitorObj) {
        monitorObj = monitorObj;
    }

    public static synchronized Object getMonitorObject() {
        return monitorObj;
    }

    //using synchronized block
    public void setMonitorObj(Object monitorObj) {
        synchronized (StaticSynchronized.class) {
            monitorObj = monitorObj;
        }
    }
    public Object getMonitorObj() {
        synchronized (StaticSynchronized.class) {
            return monitorObj;
        }
    }

    public static void main(String[] args) {
        Synchronized syn = new Synchronized();
        Thread t1 = new Thread(new Runnable() {@Override public void run() {
            for (int i=0;i<10000;i++) {
                syn.setMonitorObject(""+i);
            }
        }});
        Thread t2 = new Thread(new Runnable() {@Override public void run() {
            for (int i=0;i<10000;i++) {
                System.out.println(syn.getMonitorObj());
            }
        }});
        t1.start();
        t2.start();
    }
}
