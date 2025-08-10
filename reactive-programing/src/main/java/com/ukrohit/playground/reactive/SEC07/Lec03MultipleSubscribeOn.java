package com.ukrohit.playground.reactive.SEC07;

import com.ukrohit.playground.reactive.common.Utils;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;
import reactor.core.publisher.Flux;
import reactor.core.scheduler.Schedulers;

public class Lec03MultipleSubscribeOn {

    public static final Logger logger = LoggerFactory.getLogger(Lec03MultipleSubscribeOn.class);

    public static void main(String[] args) {


        Flux<Integer> integerFlux = Flux.create(fluxSink -> {
                    for (int i = 0; i < 5; i++) {
                        fluxSink.next(i);
                    }
                    fluxSink.complete();
                }).cast(Integer.class)
                .subscribeOn(Schedulers.newParallel("ukr"))
                .doFirst(()->logger.info("do first "))
                .subscribeOn(Schedulers.boundedElastic())
                .doFirst(()->logger.info("do second "))
                //.delayElements(Duration.ofSem))
                .doOnNext(item -> logger.info(" item :{}", item));

      Runnable runnable=()->  integerFlux

                .subscribe(Utils.subscriber("sub1"));

    new Thread(runnable).start();

        Utils.sleep(3);

    }
}
