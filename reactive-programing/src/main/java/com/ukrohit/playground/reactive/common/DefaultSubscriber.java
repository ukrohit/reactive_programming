package com.ukrohit.playground.reactive.common;

import org.reactivestreams.Subscriber;
import org.reactivestreams.Subscription;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;

public class DefaultSubscriber<T> implements Subscriber<T> {
    public static final Logger logger = LoggerFactory.getLogger(DefaultSubscriber.class);

    private final String name;
    private Subscription subscription;

    public DefaultSubscriber(String name) {
        this.name = name;
    }

    public Subscription getSubscription() {
        return subscription;
    }

    @Override
    public void onSubscribe(Subscription subscription) {
        subscription.request(Long.MAX_VALUE);
    }

    @Override
    public void onNext(T t) {
        logger.info("{} received : {}",this.name, t);
    }

    @Override
    public void onError(Throwable throwable) {

        logger.error("{} Error",this.name);

    }

    @Override
    public void onComplete() {
        logger.info("{} Completed ", this.name);
    }
}
