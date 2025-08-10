package com.ukrohit.playground.reactive.sec11;

import com.ukrohit.playground.reactive.common.Utils;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;
import reactor.core.publisher.Mono;
import reactor.util.retry.Retry;

import java.time.Duration;
import java.util.concurrent.atomic.AtomicInteger;

public class Lec02Retry {

    public static final  Logger logger= LoggerFactory.getLogger(Lec02Retry.class);
    public static void main(String[] args) {

        demo2();
    }

    private static void demo1()
    {
        getCountryName()
                .retry()
               /* .retry(1)
                .retry(2)*/
               /* .retryWhen()*/
                .subscribe(Utils.subscriber());

        Utils.sleep(10);
    }


    private static void demo2()
    {
        getCountryName()
                .retryWhen(Retry.fixedDelay(2, Duration.ofMillis(500)))
                .subscribe(Utils.subscriber());

        Utils.sleep(10);
    }

    private static Mono<String> getCountryName()
    {
        var autmicInteger=new AtomicInteger();
             return   Mono.fromSupplier(()->{
                    if(autmicInteger.incrementAndGet()<3)
                        throw new RuntimeException();
                    return Utils.faker().country().name();

                }).doOnError(err->logger.error("err : {}",err.getMessage()));
    }
}
