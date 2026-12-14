package org.example.Singleton;

import java.util.concurrent.atomic.AtomicInteger;

// lazy
public class TicketCounter {
    private static volatile TicketCounter instance;
    private final AtomicInteger ticketId = new AtomicInteger(0);

    private TicketCounter() {}

    public static TicketCounter getInstance() {
        if(instance == null) {
            synchronized (TicketCounter.class) {
                if (instance == null) {
                    instance = new TicketCounter();
                }
                return instance;
            }
        }
        return instance;
    }

    public Integer nextTicket() {
        return ticketId.incrementAndGet();
    }
}
