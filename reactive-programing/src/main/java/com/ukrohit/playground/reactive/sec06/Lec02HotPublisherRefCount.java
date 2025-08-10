package com.ukrohit.playground.reactive.sec06;

import com.ukrohit.playground.reactive.common.Utils;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;
import reactor.core.publisher.Flux;

import java.time.Duration;

public class Lec02HotPublisherRefCount {

    public static final Logger logger = LoggerFactory.getLogger(Lec02HotPublisherRefCount.class);

    public static void main(String[] args) {

        var movieScene=movies().publish().refCount(1);

        Utils.sleep(1);
        movieScene.subscribe(Utils.subscriber("sub1"));

        Utils.sleep(2);

        movieScene.subscribe(Utils.subscriber("sub2"));

        Utils.sleep(50);


    }

    private static Flux<String> movies() {
        return Flux.generate(() -> {
                    logger.info("received the request");
                    return 1;
                },
                (state, sink) -> {
                    var scene = "movie scene" + state;
                    logger.info("scene {}", scene);
                    sink.next(scene);
                   return ++state;
                })
                .take(5)
                .delayElements(Duration.ofSeconds(1))
                .cast(String.class);
    }
}
