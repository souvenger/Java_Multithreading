public class Synchronized {
    private Object monitorObj = null;

    //ensures that if even a single thread is using any of the method no other thread can access it because the instance is synchronized.

    // using synchronized keyword in method
    public synchronized void setMonitorObject(Object monitorObj) {
        this.monitorObj = monitorObj;
    }

    public synchronized Object getMonitorObject() {
        return this.monitorObj;
    }

    //using synchronized block
    public void setMonitorObj(Object monitorObj) {
        synchronized (this) {
            this.monitorObj = monitorObj;
        }
    }
    public Object getMonitorObj() {
        synchronized (this) {
            return this.monitorObj;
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
