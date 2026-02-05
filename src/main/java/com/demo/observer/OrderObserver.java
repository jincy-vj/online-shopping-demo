package com.demo.observer;

import org.springframework.context.event.EventListener;
import org.springframework.stereotype.Component;

@Component
public class OrderObserver {

    @EventListener
    public void onOrderPlaced(OrderPlacedEvent event) {
        System.out.println("Order placed for amount: " + event.amount());
    }
}
