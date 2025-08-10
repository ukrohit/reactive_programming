package com.ukrohit.playground.reactive.sec12;

import com.ukrohit.playground.reactive.common.Utils;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;
import reactor.core.publisher.Flux;
import reactor.core.publisher.Sinks;
import reactor.util.concurrent.Queues;

import java.time.Duration;

public class Lec05MultiCastDirectBeastErrot {

    public static final Logger logger= LoggerFactory.getLogger(Lec05MultiCastDirectBeastErrot.class);

    public static void main(String[] args) {

        demo2();

      //  Utils.sleep(100);

    }

    private static void demo1() {

        System.getProperty("reactor.bufferSize.small", "16");


        // this is the bounded queue
        Sinks.Many<Object> sink
                = Sinks.many().multicast().onBackpressureBuffer();

        Flux<Object> flux = sink.asFlux();

        for (int i = 0; i < 100; i++) {
            Sinks.EmitResult emitResult = sink.tryEmitNext(i);

            logger.info("item : {} result : {}",i,emitResult);
        }

        flux.subscribe(Utils.subscriber("sam"));
        flux.delayElements(Duration.ofMillis(200)).subscribe(Utils.subscriber("john"));



    }
// if no subscriber is their then all the messags are store into the que once first subscriber join then all the message will read 

    // warmup behaviour
    private static void demo2() {

        System.getProperty("reactor.bufferSize.small", "16");


        // this is the bounded queue
        Sinks.Many<Object> sink
                = Sinks.many().multicast().directBestEffort();

        Flux<Object> flux = sink.asFlux();

        for (int i = 0; i < 100; i++) {
            Sinks.EmitResult emitResult = sink.tryEmitNext(i);

            logger.info("item : {} result : {}",i,emitResult);
        }

        flux.subscribe(Utils.subscriber("sam"));
        flux.delayElements(Duration.ofMillis(200)).subscribe(Utils.subscriber("john"));



    }
}
