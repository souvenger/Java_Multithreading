public class MixedSync {
    private static Object monitor = null;
    private Object monitor2 = null;

    public static synchronized void setMonitor(Object monitor) {
        monitor=monitor;
    }
    public synchronized void setMonitor2(Object monitor2) {
         this.monitor2=monitor2;
    }
    public Object getMonitor() {
        synchronized (this.monitor2){
            return this.monitor2;
        }
    }

    //both have diff monitor objects

}
