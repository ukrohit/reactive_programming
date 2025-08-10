package com.ukrohit.playground.reactive.sec04;

import com.ukrohit.playground.reactive.common.Utils;
import com.ukrohit.playground.webflux.subscriber.SubscriberImpl;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;
import reactor.core.publisher.Flux;

public class Lec04FluxCreateOnDemand {
    public static final Logger logger= LoggerFactory.getLogger(Lec04FluxCreateOnDemand.class);

    public static void main(String[] args) {
        produceOnRequest();
    }

    private static void produceEarly()
    {
        SubscriberImpl subscriber = new SubscriberImpl();

        Flux.<String>create(fluxSink -> {
            for (int i = 0; i < 10; i++) {
                String name= Utils.faker().name().name();
                logger.info("produce : {}",name);
                fluxSink.next(name);
            }
            fluxSink.complete();

        }).subscribe(subscriber);

        subscriber.getSubscription().request(3);

        subscriber.getSubscription().cancel();

        subscriber.getSubscription().request(3);


    }

    private static void produceOnRequest()
    {
        SubscriberImpl subscriber = new SubscriberImpl();

        Flux.<String>create(fluxSink -> {

            fluxSink.onRequest(request->{
                for (int i = 0; i < request && !fluxSink.isCancelled(); i++) {
                    String name= Utils.faker().name().name();
                    logger.info("produce : {}",name);
                    fluxSink.next(name);
                }
            });

        }).subscribe(subscriber);

        subscriber.getSubscription().request(3);

        subscriber.getSubscription().cancel();

        subscriber.getSubscription().request(3);


    }
}
