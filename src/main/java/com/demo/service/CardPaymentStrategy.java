package com.demo.service;

import com.demo.strategy.PaymentStrategy;
import org.springframework.stereotype.Service;

@Service("card")
public class CardPaymentStrategy implements PaymentStrategy {

    public void pay(double amount) {

        System.out.println("Paid " + amount + " using Card");
    }

}
