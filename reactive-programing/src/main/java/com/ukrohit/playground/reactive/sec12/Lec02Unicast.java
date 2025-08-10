package com.ukrohit.playground.reactive.sec12;

import com.ukrohit.playground.reactive.common.Utils;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;
import reactor.core.publisher.Flux;
import reactor.core.publisher.Sinks;


public class Lec02Unicast {

    public static final Logger logger= LoggerFactory.getLogger(Lec02Unicast.class);

    public static void main(String[] args) {

        Sinks.Many<Object> sink
                = Sinks.many().unicast().onBackpressureBuffer();

        Flux<Object> flux = sink.asFlux();

        flux.subscribe(Utils.subscriber("sam"));
        flux.subscribe(Utils.subscriber("john"));

        sink.tryEmitNext("Hi");
        sink.tryEmitNext("How R U ");
        sink.tryEmitNext("?");

    }
}
