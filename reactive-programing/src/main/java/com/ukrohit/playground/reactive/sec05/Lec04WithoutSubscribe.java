package com.ukrohit.playground.reactive.sec05;

import com.ukrohit.playground.reactive.common.Utils;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;
import reactor.core.publisher.Flux;

import java.time.Duration;

public class Lec04WithoutSubscribe {

    public static final Logger logger = LoggerFactory.getLogger(Lec04WithoutSubscribe.class);

    public static void main(String[] args) {
        Flux.range(1,10)
                .doOnNext(item->logger.info(" Item received: {}",item))
                .doOnComplete(()->logger.info("Complete"))
                .doOnError(e->logger.error("Error {}",e))
                .subscribe();

        // Delay will request only for 1 item at a time not all the iteam
        // it is not storing all the item in memory 
        Utils.sleep(12);
    }
}