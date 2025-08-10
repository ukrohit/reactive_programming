package com.ukrohit.playground.reactive.sec08;

import com.ukrohit.playground.reactive.common.Utils;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;
import reactor.core.publisher.Flux;
import reactor.core.scheduler.Schedulers;

public class Lec02LimitRate {

    public static final Logger logger = LoggerFactory.getLogger(Lec02LimitRate.class);

    public static void main(String[] args) {

        var producr = Flux.generate(() -> 1, (state, sink) -> {
                    logger.info("generating {}", state);

                    sink.next(state);
                    return ++state;
                })
                .cast(Integer.class)
                .subscribeOn(Schedulers.parallel());

        producr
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
