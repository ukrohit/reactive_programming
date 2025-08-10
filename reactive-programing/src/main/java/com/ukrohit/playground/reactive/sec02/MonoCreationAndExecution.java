package com.ukrohit.playground.reactive.sec02;

import com.ukrohit.playground.reactive.common.Utils;
import reactor.core.publisher.Mono;

public class MonoCreationAndExecution {

    public static void main(String[] args) {


    }

    private static Mono<String> name()
    {
        // publisher creation is not time consuming but execution is the time consumeing
        return Mono.just(Utils.faker().name().name());
    }


}
