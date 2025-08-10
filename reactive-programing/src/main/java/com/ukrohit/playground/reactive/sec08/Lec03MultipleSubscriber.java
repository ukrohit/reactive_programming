package com.ukrohit.playground.reactive.sec08;

import com.ukrohit.playground.reactive.common.Utils;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;
import reactor.core.publisher.Flux;
import reactor.core.scheduler.Schedulers;

public class Lec03MultipleSubscriber {

    public static final Logger logger = LoggerFactory.getLogger(Lec03MultipleSubscriber.class);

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
                .map(Lec03MultipleSubscriber::timeConsumingTask)
                .subscribe(Utils.subscriber("Sub1"));

        producr
                .limitRate(100)
                .publishOn(Schedulers.boundedElastic())
                .subscribe(Utils.subscriber("Sub2"));

        Utils.sleep(60);

    }

    private static int timeConsumingTask(int i) {
        Utils.sleep(1);
        return i;
    }
}
