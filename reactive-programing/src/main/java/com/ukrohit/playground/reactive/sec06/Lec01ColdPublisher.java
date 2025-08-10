package com.ukrohit.playground.reactive.sec06;

import com.ukrohit.playground.reactive.common.Utils;
import com.ukrohit.playground.reactive.sec05.Lec10transformar;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;
import reactor.core.publisher.Flux;

import java.time.Duration;

public class Lec01ColdPublisher {
    public static final Logger logger = LoggerFactory.getLogger(Lec10transformar.class);

    public static void main(String[] args) {


        Flux<Object> sink = Flux.create(fluxSink ->
                {
                    for (int i = 0; i < 10; i++) {
                        fluxSink.next(i);

                    }
                    fluxSink.complete();
                }
        );

        sink
                .delayElements(Duration.ofSeconds(2))
                .subscribe(Utils.subscriber("sub1"));

        sink
        .delayElements(Duration.ofSeconds(1))
                .subscribe(Utils.subscriber("sub2"));


        Utils.sleep(40);
    }
}
