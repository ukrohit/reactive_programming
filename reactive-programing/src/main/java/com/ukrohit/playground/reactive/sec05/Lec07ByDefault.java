package com.ukrohit.playground.reactive.sec05;

import com.ukrohit.playground.reactive.common.Utils;
import reactor.core.publisher.Flux;
import reactor.core.publisher.Mono;

public class Lec07ByDefault {

    public static void main(String[] args) {

        Flux.empty()
                .defaultIfEmpty(1)
                .subscribe(Utils.subscriber());

        Flux.empty()
                .switchIfEmpty(switchOnDefault())
                .subscribe(Utils.subscriber());
    }


    private static Mono<String> switchOnDefault()

    {
        return Mono.fromSupplier(()->"Hello");
    }
}
