package com.ukrohit.playground.reactive.SEC07;

import com.ukrohit.playground.reactive.common.Utils;
import jdk.jshell.execution.Util;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;
import reactor.core.publisher.Flux;

import java.time.Duration;

public class Lec01DemoBehaviour {

    public static final Logger logger= LoggerFactory.getLogger(Lec01DemoBehaviour.class);
    public static void main(String[] args) {


        Flux<Integer> integerFlux = Flux.create(fluxSink -> {
                    for (int i = 0; i < 5; i++) {
                        fluxSink.next(i);
                    }
                    fluxSink.complete();
                }).cast(Integer.class)
                //.delayElements(Duration.ofSeconds(2))
                .doOnNext(item -> logger.info(" item :{}", item));

        Runnable runnable=()-> integerFlux.subscribe(Utils.subscriber("Sub1"));

        Thread thread=new Thread(runnable);
        thread.start();

       // integerFlux.subscribe(Utils.subscriber());

        Utils.sleep(30);

    }
}
