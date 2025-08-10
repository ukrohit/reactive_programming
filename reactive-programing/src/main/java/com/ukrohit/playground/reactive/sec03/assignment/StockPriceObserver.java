package com.ukrohit.playground.reactive.sec03.assignment;

import org.reactivestreams.Subscriber;
import org.reactivestreams.Subscription;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;

public class StockPriceObserver implements Subscriber<Integer> {
    public static final Logger logger = LoggerFactory.getLogger(StockPriceObserver.class);

    private int quantity;
    private int balance=1000;

    private Subscription subscription;

    @Override
    public void onSubscribe(Subscription s) {
        s.request(Long.MAX_VALUE);
        this.subscription = subscription;
    }

    @Override
    public void onNext(Integer price) {
      //  logger.info("Price : {}", price);

        if (price < 90 && balance >= price) {
            quantity++;
            balance -= price;

            logger.info("Balanace : {} , Quantity : {} , Price : {}", balance, quantity, price);
        } else if (price > 110 && quantity > 0) {
            quantity--;
            balance = balance + (quantity * price);
            quantity = 0;
            subscription.cancel();
            logger.info("Balance after sell all quantity {}", balance);

        }
    }

    @Override
    public void onError(Throwable throwable) {

        logger.error("error ", throwable);

    }

    @Override
    public void onComplete() {

        logger.info("Comleted");
    }
}
