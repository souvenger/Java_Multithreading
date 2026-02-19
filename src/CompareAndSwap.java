/*
public class ProblematicLock {

    private volatile boolean locked = false;

    public void lock() {
        check then act
        while(this.locked) {
            // busy wait - until this.locked == false
        }

        this.locked = true;
    }

    public void unlock() {
        this.locked = false;
    }

}
 */
//To work properly in a multithreaded application (to avoid race conditions),
// check then act operations must be atomic
// simple way to make a block of Java code atomic is to mark it using the synchronized

import java.util.concurrent.atomic.AtomicBoolean;

public class CompareAndSwap {

        private volatile boolean locked = false;
        private AtomicBoolean locked2 = new AtomicBoolean(false);

        public synchronized void lock() {

            while(this.locked) { //op1
                // busy wait - until this.locked == false
            }

            this.locked = true; //op2

            while(!this.locked2.compareAndSet(false,true)); {
                //busy wait
            }
        }

        public void unlock() {
            this.locked = false;
        }


}
