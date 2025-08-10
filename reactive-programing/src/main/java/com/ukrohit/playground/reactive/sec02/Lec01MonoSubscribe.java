package com.ukrohit.playground.reactive.sec02;

import com.ukrohit.playground.reactive.common.DefaultSubscriber;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;
import reactor.core.publisher.Mono;

public class Lec01MonoSubscribe {
public static final Logger logger= LoggerFactory.getLogger(Lec01MonoSubscribe.class);

    public static void main(String[] args) {
        Mono<Integer> mono = Mono.just(1).map(i->i/0);

        mono.subscribe(
                i->logger.info("received {}",i),
                err->logger.error("Error"),
                ()->logger.info("Completed "),
                subscription -> subscription.request(1)

        );

        mono.subscribe(new DefaultSubscriber("int"));
    }
}
