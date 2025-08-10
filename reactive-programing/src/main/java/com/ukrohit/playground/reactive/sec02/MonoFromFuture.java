package com.ukrohit.playground.reactive.sec02;

import com.ukrohit.playground.reactive.common.Utils;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;
import reactor.core.publisher.Mono;

import java.util.concurrent.CompletableFuture;

public class MonoFromFuture {
public static final Logger logger= LoggerFactory.getLogger(MonoFromFuture.class);
    public static void main(String[] args) {

        Mono.fromFuture(()->name())
                .subscribe(Utils.subscriber());

        Utils.sleep(1000);
    }

    private static CompletableFuture<String> name()
    {
        return CompletableFuture.supplyAsync(()->{

            logger.info(" Fom Completable Future");
           return Utils.faker().name().name();
        });
    }
}
