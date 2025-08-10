package com.ukrohit.playground.reactive.sec08;

import com.ukrohit.playground.reactive.common.Utils;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;
import reactor.core.publisher.Flux;
import reactor.core.scheduler.Schedulers;

import java.time.Duration;

// Backpressure streategy
// backpressure buffer
// backpressure error
// backpressure buffer with size
// backpressure drop


public class Lec05BackPressureStretegy {

    public static final Logger logger= LoggerFactory.getLogger(Lec05BackPressureStretegy.class);
    public static void main(String[] args) {
        var producr = Flux.create(sink->{
                    for (int i = 1; i < 500 && !sink.isCancelled() ; i++) {

                        logger.info("generating {}",i);
                        sink.next(i);
                        Utils.sleep(1);
                    }
                    sink.complete();
                })

                .cast(Integer.class)
                .subscribeOn(Schedulers.parallel());

        producr
              //  .onBackpressureBuffer()
                //.onBackpressureError()

                //.onBackpressureBuffer(5)
                //.onBackpressureDrop()
                .onBackpressureLatest() // keeps tha last element for the subscriber
                .log()
                .limitRate(5)
                .publishOn(Schedulers.boundedElastic())
                .map(i -> timeConsumingTask(i))
                .subscribe(Utils.subscriber());

        Utils.sleep(60);

    }

    private static int timeConsumingTask(int i) {
        Utils.sleep(2);
        return i;
    }
}
