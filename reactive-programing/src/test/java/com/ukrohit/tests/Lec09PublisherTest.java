package com.ukrohit.tests;

import com.ukrohit.playground.reactive.common.Utils;
import org.junit.jupiter.api.Test;
import reactor.core.publisher.Flux;
import reactor.core.publisher.Mono;
import reactor.test.StepVerifier;
import reactor.test.publisher.TestPublisher;

import java.util.function.UnaryOperator;

public class Lec09PublisherTest {

    UnaryOperator<Mono<String>> processor() {
        return flux -> flux
                .filter(s -> s.length() > 1)
                .map(s -> s.toUpperCase())
                .map(s -> s + ":" + s.length());
    }

    @Test
    public void demo() {
        TestPublisher<Object> publisher = TestPublisher.create();

        Flux<Object> flux = publisher.flux();

        flux.subscribe(Utils.subscriber());
//
//        publisher.next("a","B");
//        publisher.complete();

        publisher.emit("abc");





    }

    @Test
    public void test() {
        TestPublisher<String> publisher = TestPublisher.create();

        Flux<String> flux = publisher.flux();

        publisher.emit("hi","hello");

    }
}

