package com.ukrohit.playground.reactive.sec08;

import com.ukrohit.playground.reactive.common.Utils;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;
import reactor.core.publisher.Flux;
import reactor.core.scheduler.Schedulers;
import reactor.util.concurrent.Queues;

public class Lec01BackPressureHandeling {

    public static final Logger logger = LoggerFactory.getLogger(Lec01BackPressureHandeling.class);

    public static void main(String[] args) {

        var producr = Flux.generate(() -> 1, (state, sink) -> {
                    logger.info("generating {}", state);

                    sink.next(state);
                    return ++state;
                })
                .cast(Integer.class)
                .subscribeOn(Schedulers.parallel());

        producr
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
