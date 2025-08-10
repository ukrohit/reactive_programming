package com.ukrohit.playground.reactive.sec03;

import com.ukrohit.playground.reactive.common.Utils;
import reactor.core.publisher.Flux;

public class Lec02MultipleSubscriber {
    public static void main(String[] args) {

        var flux = Flux.just(1, 2, 3, 4, 5);

        flux
            .log()
            .map(i -> Utils.faker().name().name())
            .log()
            .subscribe(Utils.subscriber("sub1"));

        flux
                .log()
                .map(i -> Utils.faker().name().name())
                .filter(name->name.startsWith("s"))
                .subscribe(Utils.subscriber("sub2"));




    }

}
