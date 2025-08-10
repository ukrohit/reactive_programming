package com.ukrohit.tests;

import org.junit.jupiter.api.Test;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;

import reactor.core.publisher.Flux;
import reactor.test.StepVerifier;

import java.time.Duration;

public class Lec06VirtualTimeTest {

    private static final Logger logger = LoggerFactory.getLogger(Lec06VirtualTimeTest.class);

    private Flux<Integer> getItem() {
        return Flux.range(1, 5)
                .delayElements(Duration.ofSeconds(2));
    }

    @Test
    public void demo() {
        StepVerifier.create(getItem())
                .expectNext(1, 2, 3)
                .expectNextCount(2)
                .verifyComplete();
    }

    @Test
    public void test() {
        StepVerifier.withVirtualTime(this::getItem)
                .thenAwait(Duration.ofSeconds(30))
                .expectNext(1, 2, 3)
                .expectNextCount(2)
                .verifyComplete();
    }

}
