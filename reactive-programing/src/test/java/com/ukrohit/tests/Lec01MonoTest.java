package com.ukrohit.tests;

import org.junit.jupiter.api.Test;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;
import reactor.core.publisher.Mono;
import reactor.test.StepVerifier;

public class Lec01MonoTest {

    public static final Logger logger = LoggerFactory.getLogger(Lec01MonoTest.class);

    private Mono<String> getProduct(int productId) {
        return Mono.fromSupplier(() -> "prodtuct-" + productId)
                .doFirst(() -> logger.info("do FIrst"));
    }

    @Test
    public void demoFirst() {
        StepVerifier.create(getProduct(1))
                .expectNext("prodtuct-1")
                .expectComplete()
                .verify();

    }

}
