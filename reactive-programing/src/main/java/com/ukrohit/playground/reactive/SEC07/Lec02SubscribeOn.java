package com.ukrohit.playground.reactive.SEC07;

import com.ukrohit.playground.reactive.common.Utils;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;
import reactor.core.publisher.Flux;
import reactor.core.scheduler.Scheduler;
import reactor.core.scheduler.Schedulers;

public class Lec02SubscribeOn {

    public static final Logger logger = LoggerFactory.getLogger(Lec02SubscribeOn.class);

    public static void main(String[] args) {


        Flux<Integer> integerFlux = Flux.create(fluxSink -> {
                    for (int i = 0; i < 5; i++) {
                        fluxSink.next(i);
                    }
                    fluxSink.complete();
                }).cast(Integer.class)
                //.delayElements(Duration.ofSeconds(2))
                .doOnNext(item -> logger.info(" item :{}", item));

      Runnable runnable=()->  integerFlux
                .doFirst(()->logger.info("do first "))
                .subscribeOn(Schedulers.boundedElastic())
                .doFirst(()->logger.info("do second "))
                .subscribe(Utils.subscriber());

    new Thread(runnable).start();

        Utils.sleep(3);

    }
}
