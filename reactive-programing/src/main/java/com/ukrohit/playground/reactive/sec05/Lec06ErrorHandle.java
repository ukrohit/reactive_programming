package com.ukrohit.playground.reactive.sec05;

import com.ukrohit.playground.reactive.common.Utils;
import jdk.jshell.execution.Util;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;
import reactor.core.publisher.Flux;
import reactor.core.publisher.Mono;

import java.lang.management.MonitorInfo;

public class Lec06ErrorHandle {

    public static final Logger logger = LoggerFactory.getLogger(Lec06ErrorHandle.class);

    public static void main(String[] args) {
        Flux.range(1, 10)
                .map(i->i==5?i/0:i)
                // .doOnNext(item -> logger.info(" Item received: {}", item))
                // .doOnComplete(() -> logger.info("Complete"))
                //.doOnError(e -> logger.error("Error {}", e))
                //.onErrorReturn(-1)
                .onErrorContinue((ex,iem)->{})
                .onErrorReturn(ArithmeticException.class,-1)
                .onErrorReturn(-1)

                .subscribe(Utils.subscriber());
    }

    private static void onErrorComplete()
    {
        Flux.error(new RuntimeException())
                .onErrorComplete()
                .subscribe(Utils.subscriber());
    }


    private static void onErrorResume() {
        Flux.error(new RuntimeException())
                .onErrorResume(RuntimeException.class,e->fallback1())
                .onErrorResume(e->fallback2())
                .onErrorReturn(-9)
                .subscribe(Utils.subscriber());

        // Delay will request only for 1 item at a time not all the iteam
        // it is not storing all the item in memory
        // Utils.sleep(12);

    }

    private static void onErrorReturn()

    {
        Flux.range(1, 10)
                .map(i->i==5?i/0:i)
                // .doOnNext(item -> logger.info(" Item received: {}", item))
                // .doOnComplete(() -> logger.info("Complete"))
                //.doOnError(e -> logger.error("Error {}", e))
                //.onErrorReturn(-1)
                .onErrorReturn(RuntimeException.class,-1)
                .onErrorReturn(ArithmeticException.class,-1)
                .onErrorReturn(-1)

                .subscribe(Utils.subscriber());
    }

    private static Mono<Integer> fallback1()
    {
       return Mono.fromSupplier(()->Utils.faker().random().nextInt(10,100));
    }

    private static Mono<Integer> fallback2()
    {
        return Mono.fromSupplier(()->Utils.faker().random().nextInt(100,1000));
    }


}
