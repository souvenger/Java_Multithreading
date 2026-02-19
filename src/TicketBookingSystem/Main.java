package TicketBookingSystem;

import java.util.concurrent.*;

public class Main {
    public static void main(String[] args) {
        int totalUsers=7;
        TicketService ticketService = new TicketService(5);
        CyclicBarrier cyclicBarrier = new CyclicBarrier(totalUsers);

        ExecutorService executorService = Executors.newFixedThreadPool(totalUsers);

        Runnable Mytask = new Runnable() {
            @Override
            public void run() {
                try {
                    System.out.println("Entered Here");
                    cyclicBarrier.await(); // all thread come to this point
                    ticketService.bookTicket(Thread.currentThread().getName());
                } catch (InterruptedException e) {
                    throw new RuntimeException(e);
                } catch (BrokenBarrierException e) {
                    throw new RuntimeException(e);
                }
            }
        };
        for (int i = 0; i < totalUsers; i++) {
            executorService.execute(Mytask);
        }
        executorService.shutdown();
    }

}
