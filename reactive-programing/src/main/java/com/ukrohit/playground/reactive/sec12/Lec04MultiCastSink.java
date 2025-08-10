package com.ukrohit.playground.reactive.sec12;

import com.ukrohit.playground.reactive.common.Utils;
import reactor.core.publisher.Flux;
import reactor.core.publisher.Sinks;

public class Lec04MultiCastSink {

    public static void main(String[] args) {
        demo1();

    }

    private static void demo1() {

        // this is the bounded queue
        Sinks.Many<Object> sink
                = Sinks.many().multicast().onBackpressureBuffer();

        Flux<Object> flux = sink.asFlux();

        flux.subscribe(Utils.subscriber("sam"));
        flux.subscribe(Utils.subscriber("john"));

        sink.tryEmitNext("Hi");
        sink.tryEmitNext("How R U ");
        sink.tryEmitNext("?");

        Utils.sleep(2);
        flux.subscribe(Utils.subscriber("joker "));

        sink.tryEmitNext("This is rohit ");

    }
// if no subscriber is their then all the messags are store into the que once first subscriber join then all the message will read

    // warmup behaviour
    private static void demo2() {

        // this is the bounded queue
        Sinks.Many<Object> sink
                = Sinks.many().multicast().onBackpressureBuffer();

        Flux<Object> flux = sink.asFlux();



        sink.tryEmitNext("Hi");
        sink.tryEmitNext("How R U ");
        sink.tryEmitNext("?");

        Utils.sleep(2);
        flux.subscribe(Utils.subscriber("joker "));
        flux.subscribe(Utils.subscriber("sam"));
        flux.subscribe(Utils.subscriber("john"));

        sink.tryEmitNext("This is rohit ");

    }
}
