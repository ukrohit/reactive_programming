package com.ukrohit.playground.reactive.sec12;

import com.ukrohit.playground.reactive.common.Utils;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;
import reactor.core.publisher.Flux;
import reactor.core.publisher.Sinks;

import java.util.ArrayList;
import java.util.List;
import java.util.concurrent.CompletableFuture;


public class Lec03SinkThreadSafe {

    public static final Logger logger = LoggerFactory.getLogger(Lec03SinkThreadSafe.class);

    public static void main(String[] args) {

        demo2();


    }

    private static  void demo1()
    {
        Sinks.Many<Object> sink
                = Sinks.many().unicast().onBackpressureBuffer();

        Flux<Object> flux = sink.asFlux();

        List list = new ArrayList();

        flux.subscribe(list::add);

        for (int i = 0; i < 1000; i++) {
            int j = i;
            CompletableFuture.runAsync(() ->
                    {
                        sink.tryEmitNext(j);
                    }
            );

        }
        Utils.sleep(2);
        logger.info("list size: {}", list.size());
    }

    private static  void demo2()
    {
        Sinks.Many<Object> sink
                = Sinks.many().unicast().onBackpressureBuffer();

        Flux<Object> flux = sink.asFlux();

        List list = new ArrayList();

        flux.subscribe(list::add);

        for (int i = 0; i < 1000; i++) {
            int j = i;
            CompletableFuture.runAsync(() ->
                    {
                       sink.emitNext(j,((signalType, emitResult) -> {
                           return  Sinks.EmitResult.FAIL_NON_SERIALIZED.equals(emitResult);
                       }));

                    }
            );

        }
        Utils.sleep(2);
        logger.info("list size: {}", list.size());
    }
}
