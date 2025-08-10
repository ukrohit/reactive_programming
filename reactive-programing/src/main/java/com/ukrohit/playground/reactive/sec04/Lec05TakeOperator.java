package com.ukrohit.playground.reactive.sec04;

import com.ukrohit.playground.reactive.common.Utils;
import reactor.core.publisher.Flux;

public class Lec05TakeOperator {

    public static void main(String[] args) {
        takeWhileOperator();
    }

    private static void takeOperator() {
        Flux.range(1, 10)
                .log("take")
                .take(3)
                .log("subscribe")
                .subscribe(Utils.subscriber());

    }

    private static void takeWhileOperator() {
        Flux.range(1, 10)
                .log("take")
                .takeWhile(i -> i < 5) // candel when this will false
                .log("subscribe")
                .subscribe(Utils.subscriber());

    }

    private static void takeUntilOperator() {
        Flux.range(1, 10)
                .log("take")
                .takeWhile(i -> i < 5) // if this is true this will cancel
                .log("subscribe")
                .subscribe(Utils.subscriber());

    }
}
