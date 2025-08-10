package com.ukrohit.playground.reactive.sec12;

import com.ukrohit.playground.reactive.common.Utils;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;
import reactor.core.publisher.Mono;
import reactor.core.publisher.Sinks;

public class Lec01SinkOne {

    public static final Logger logger= LoggerFactory.getLogger(Lec01SinkOne.class);

    public static void main(String[] args) {

        demo3();
    }

    public  static void demo1()
    {
        Sinks.One<Object> sink = Sinks.one();

        Mono<Object> mono = sink.asMono();

        mono.subscribe(Utils.subscriber());

        //sink.tryEmitValue("Ukrohit");
        sink.tryEmitEmpty();
        sink.tryEmitError(new RuntimeException("error"));

    }
    public  static void demo2()
    {
        Sinks.One<Object> sink = Sinks.one();

        Mono<Object> mono = sink.asMono();

        mono.subscribe(Utils.subscriber("sub1"));
        mono.subscribe(Utils.subscriber("sub2"));
        sink.tryEmitValue("Hi");
       // sink.tryEmitEmpty();
        //sink.tryEmitError(new RuntimeException("error"));

    }

    public  static void demo3()
    {
        Sinks.One<Object> sink = Sinks.one();

        Mono<Object> mono = sink.asMono();

        mono.subscribe(Utils.subscriber("sub1"));
        mono.subscribe(Utils.subscriber("sub2"));
       // sink.tryEmitValue("Hi");
        sink.emitValue("hi",((signalType, emitResult) -> {

            logger.info("Hi");
            logger.info(" singal Type : {}",signalType);
            logger.info("Emit Result : {}",emitResult);
            return false;
        }));

        sink.emitValue("Hello",((signalType, emitResult) -> {

            logger.info("Hello");
            logger.info(" singal Type : {}",signalType);
            logger.info("Emit Result : {}",emitResult);
            return false;
        }));
        // sink.tryEmitEmpty();
        //sink.tryEmitError(new RuntimeException("error"));

    }
}
