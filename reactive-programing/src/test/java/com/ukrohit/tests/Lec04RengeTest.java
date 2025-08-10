package com.ukrohit.tests;

import org.junit.jupiter.api.Test;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;

import com.ukrohit.playground.reactive.common.Utils;

import reactor.core.publisher.Flux;
import reactor.test.StepVerifier;

import java.io.Flushable;

public class Lec04RengeTest {

    public static final Logger logger = LoggerFactory.getLogger(Lec04RengeTest.class);

    private Flux<Integer> getFlux() {
        return Flux.range(1, 15)
                .map(i -> i);
    }

    private Flux<Integer> getRandomNumber() {
        return Flux.range(1, 50)
                .map(i -> Utils.faker().number().numberBetween(1, 100))
                .doOnNext(i -> logger.info("Random number: {}", i));
    }

    @Test
    public void test1() {
        StepVerifier.create(getFlux())
                .expectNextCount(15)
                .verifyComplete();
    }

    @Test
    public void test2() {
        StepVerifier.create(getFlux())
                .expectNext(1, 2, 3)
                .expectNextCount(12)
                .verifyComplete();
    }

    @Test
    public void test3() {
        StepVerifier.create(getRandomNumber())
                .expectNextMatches(i -> i >= 1 && i <= 100)
                .expectNextCount(49)
                .verifyComplete();
    }

    @Test
    public void test4() {
        StepVerifier.create(getRandomNumber())
                .thenConsumeWhile(i -> i >= 0 && i <= 100) // this will use for validate all the elemnet should match
                                                           // all the condition.
                .verifyComplete();
    }
}
