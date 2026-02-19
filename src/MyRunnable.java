public class MyRunnable implements Runnable{
    private Object lock = null;

//    MyRunnable(Object lock){
//        this.lock = lock;
//    }

    private Object myobj = new  Object();



    @Override
    public void run() {
        //Object Myobj = new Object();
        System.out.println(myobj);
    }

}

