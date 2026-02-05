package com.demo.service;

import com.demo.command.Command;
import com.demo.composite.CartComponent;
import com.demo.decorator.DiscountDecorator;
import com.demo.observer.OrderPlacedEvent;
import com.demo.strategy.PaymentStrategy;
import org.springframework.beans.factory.annotation.Qualifier;
import org.springframework.context.ApplicationEventPublisher;
import org.springframework.stereotype.Service;

@Service
public class PlaceOrderCommand implements Command {

    private final ApplicationEventPublisher publisher;
    private final PaymentStrategy paymentStrategy;
    private final CartService cartService;

    public PlaceOrderCommand(ApplicationEventPublisher publisher,
                             @Qualifier("card") PaymentStrategy paymentStrategy,
                             CartService cartService) {

        this.publisher = publisher;
        this.paymentStrategy = paymentStrategy;
        this.cartService = cartService;
    }

    public void execute() {
        CartComponent discountedCart =
                new DiscountDecorator(cartService.getCart());

        double amount = discountedCart.totalPrice();

        paymentStrategy.pay(amount);
        publisher.publishEvent(new OrderPlacedEvent(amount));

        cartService.clear();
    }
}
