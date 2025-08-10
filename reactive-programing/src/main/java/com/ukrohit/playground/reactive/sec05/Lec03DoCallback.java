package com.ukrohit.playground.reactive.sec05;

import com.ukrohit.playground.reactive.common.Utils;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;
import reactor.core.publisher.Flux;

public class Lec03DoCallback {

    public static final Logger logger = LoggerFactory.getLogger(Lec03DoCallback.class);
    public static void main(String[] args) {
        Flux.range(1,10)
                .doOnComplete(()-> logger.info("Completed"))
                .doOnNext(item->logger.info("item {}",item))
                .doFirst(()-> logger.info("First"))
                .doOnSubscribe(subscription-> logger.info("subscriber {}",subscription))
                .doOnError(e-> logger.info("subscriber{}",e))
                .doOnCancel(()-> logger.info("subscriber{}"))
                .doOnDiscard(Object.class,o-> logger.info("subscriber{}",o))
                .doOnTerminate(()-> logger.info("term,inate{}"))
                .doFinally(signal-> logger.info("subscriber{}",signal))


                .subscribe(Utils.subscriber());
    }

}
