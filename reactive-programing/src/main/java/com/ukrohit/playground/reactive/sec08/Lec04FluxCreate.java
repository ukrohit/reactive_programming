package com.ukrohit.playground.reactive.sec08;

import com.ukrohit.playground.reactive.common.Utils;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;
import reactor.core.publisher.Flux;
import reactor.core.scheduler.Schedulers;

import java.time.Duration;

public class Lec04FluxCreate {

    public static final Logger logger= LoggerFactory.getLogger(Lec04FluxCreate.class);
    public static void main(String[] args) {

        var producr = Flux.create(sink->{
                    for (int i = 1; i < 500 ; i++) {
                        
                        logger.info("generating {}",i);
                        sink.next(i);
                        Utils.sleep(Duration.ofMillis(30).toMillis());
                    }
                    sink.complete();
                })
                .cast(Integer.class)
                .subscribeOn(Schedulers.parallel());

        producr
                .onBackpressureBuffer()
                .limitRate(5)
                .publishOn(Schedulers.boundedElastic())
                .map(i -> timeConsumingTask(i))
                .subscribe(Utils.subscriber());

        Utils.sleep(60);

    }

    private static int timeConsumingTask(int i) {
        Utils.sleep(1);
        return i;
    }
}
