package com.ukrohit.playground.reactive.sec04;

import com.ukrohit.playground.reactive.common.Utils;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;
import reactor.core.publisher.Flux;

public class Lec01FluxCreate {

    private static final Logger log = LoggerFactory.getLogger(Lec01FluxCreate.class);

    public static void main(String[] args) {

        Flux.create(fluxSink -> {
            fluxSink.next(1);
            fluxSink.next(2);
            fluxSink.complete();
        }).subscribe(Utils.subscriber());

        Flux.create(fluxSink -> {

            String country;
            do {
                country = Utils.faker().country().name();
                fluxSink.next(country);

            } while (!country.equalsIgnoreCase("india"));
            {
                fluxSink.complete();

            }

        }).subscribe(Utils.subscriber());
    }
}
