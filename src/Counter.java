public class Counter {
    private int count = 0;

    public void incCount() {
        synchronized (this){this.count++;}
    }
    public int getCount() {
        synchronized (this){return this.count;}
//        return this.count;
    }
}
