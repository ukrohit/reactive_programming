package com.ukrohit.playground.reactive.sec02;

import com.ukrohit.playground.reactive.common.Utils;
import reactor.core.publisher.Mono;

public class MonoEmptyError {

    public static void main(String[] args) {

        Mono mono = getName(1);
        mono.subscribe(Utils.subscriber("name"));

        Mono empty = getName(2);
        empty.subscribe(Utils.subscriber("empty"));


        Mono ex = getName(3);
        ex.subscribe(Utils.subscriber("ex"));

    }

    private static Mono<String> getName(int userId) {
        return switch (userId) {
            case 1 -> Mono.just("rohit");
            case 2 -> Mono.empty();
            default -> Mono.error(new RuntimeException("Invalid Input "));
        };
    }
}
