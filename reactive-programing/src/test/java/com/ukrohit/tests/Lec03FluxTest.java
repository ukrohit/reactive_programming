package com.ukrohit.tests;

import org.junit.jupiter.api.Test;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;
import reactor.core.publisher.Flux;
import reactor.test.StepVerifier;

public class Lec03FluxTest {

    public static final Logger logger = LoggerFactory.getLogger(Lec03FluxTest.class);

    private Flux<String> getEmpName() {
        return Flux.just("Umesh", "Rohit", "Test")
                .log();
    }

    @Test
    public void flusTest()
    {
        StepVerifier.create(getEmpName())
                .expectNextCount(3)
                .verifyComplete();
    }

    @Test
    public void flusTest0()
    {
        StepVerifier.create(getEmpName())
                .expectNext("Umesh")
                .thenCancel()
                .verify();
    }

    @Test
    public void flusTest1()
    {
        StepVerifier.create(getEmpName())
                .expectNext("Umesh")
                .expectNext("Rohit")
                .expectNext("Test")
                .verifyComplete();
    }

    @Test
    public void flusTest2()
    {
        StepVerifier.create(getEmpName())
                .expectNext("Umesh","Rohit","Test")
                .verifyComplete();
    }
}
