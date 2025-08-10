package com.ukrohit.playground.reactive.sec03;

import com.ukrohit.playground.reactive.common.Utils;
import reactor.core.publisher.Flux;

import java.util.List;

public class Lec01Just {
    public static void main(String[] args) {

        var flux = Flux.just(1, 2, 3, 4, 5);

        flux
            .log()
            .map(i -> Utils.faker().name().name())
            .log()
            .subscribe(Utils.subscriber());

        List<Integer> integers = List.of(1, 2, 3, 4, 5, 6, 7, 8, 9 );
        Flux<Integer> integerFlux = Flux.fromIterable(integers);
        integerFlux
                .filter(i->i%2==0)
                .log().subscribe(Utils.subscriber());


    }

}
