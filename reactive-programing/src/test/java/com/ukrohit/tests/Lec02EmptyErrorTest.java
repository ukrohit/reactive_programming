package com.ukrohit.tests;

import org.junit.jupiter.api.Assertions;
import org.junit.jupiter.api.Test;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;
import reactor.core.publisher.Mono;
import reactor.test.StepVerifier;

public class Lec02EmptyErrorTest {

    public static final Logger logger = LoggerFactory.getLogger(Lec02EmptyErrorTest.class);


    private Mono<String> getUserName(int userid) {
        return switch (userid) {
            case 1 -> Mono.just("umesh");
            case 2 -> Mono.empty();
            default -> Mono.error(new RuntimeException("wrong input"));
        };
    }

    @Test
    public void testName() {
        StepVerifier.create(getUserName(1))
                .expectNext("umesh")
                .expectComplete()
                .verify();

    }

    @Test
    public void testEmpty() {
        StepVerifier.create(getUserName(2))
                .expectComplete()
                .verify();

    }


    @Test
    public void testError1() {
        StepVerifier.create(getUserName(3))
                .expectError()
                .verify();
    }


    @Test
    public void testError2() {
        StepVerifier.create(getUserName(3))
                .expectError(RuntimeException.class)
                .verify();
    }

    @Test
    public void testError3() {
        StepVerifier.create(getUserName(3))
                .expectErrorMessage("wrong input")
                .verify();
    }

    @Test
    public void testError4() {
        StepVerifier.create(getUserName(3))
                .consumeErrorWith(ee -> {
                    Assertions.assertEquals(RuntimeException.class, ee.getClass());
                    Assertions.assertEquals("wrong input", ee.getMessage());
                })
                .verify();
    }


}
