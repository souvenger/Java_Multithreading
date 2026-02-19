package TicketBookingSystem;

import java.util.concurrent.Semaphore;

public class TicketService {
    private Semaphore tickets;

    TicketService (int count){
        this.tickets=new Semaphore(count);
    }

    public void bookTicket(String username){
        if(tickets.tryAcquire()){
            System.out.println("Ticket booked for :- "+username);
        }
        else{
            System.out.println("No tickets available Now");
        }
    }
}
