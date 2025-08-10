package com.ukrohit.playground.reactive.sec06;

import com.ukrohit.playground.reactive.common.Utils;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;
import reactor.core.publisher.Flux;

import java.time.Duration;

public class Lec04AutoConnectCache {

    public static final Logger logger = LoggerFactory.getLogger(Lec04AutoConnectCache.class);

    public static void main(String[] args) {

        var stockStream=stockStream().replay(1).autoConnect(0);
        Utils.sleep(2);

        stockStream.subscribe(Utils.subscriber("sub1"));


        Utils.sleep(15);

    }

    private static Flux<String> stockStream() {
        return Flux.generate(synchronousSink -> {
            synchronousSink.next(Utils.faker().random().nextInt(10,100));
                })
                .take(10)
                .delayElements(Duration.ofSeconds(1))
                .cast(String.class);
    }
}
