package com.ukrohit.tests;

import org.junit.jupiter.api.Test;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;
import reactor.core.publisher.Flux;
import reactor.test.StepVerifier;
import reactor.test.StepVerifierOptions;

import java.time.Duration;

public class Lec07ScenarioNameTest {


    private static final Logger logger = LoggerFactory.getLogger(Lec07ScenarioNameTest.class);

    private Flux<Integer> getItem() {
        return Flux.range(1, 5);
    }

    @Test
    public void demo() {

        StepVerifierOptions stepVerifierOptions = StepVerifierOptions.create().scenarioName("1 to 5 test");

        StepVerifier.create(getItem(),stepVerifierOptions)
                .expectNext(1)
                .as("First Item should be 1")
                .expectNext(2,3)
                .as("then 2 and 3 ")
                .expectNextCount(2)
                .expectComplete().verify();
    }


}
