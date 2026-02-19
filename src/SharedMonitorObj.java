public class SharedMonitorObj {
    public Object monitor=null;

    private int count=0;

    SharedMonitorObj(Object monitor) {
        if (monitor==null){
            throw new IllegalArgumentException("Monitor object must not be null");
        }
        this.monitor=monitor;
    }
    public synchronized Object getMonitor() {
        return monitor;
    }
    public void incCount() {
        synchronized(this.monitor) {
            this.count++;
        };
    }
}
