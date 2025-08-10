package com.ukrohit.tests;

import java.io.Flushable;
import java.util.Objects;

import org.junit.jupiter.api.Assertions;
import org.junit.jupiter.api.Test;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;

import com.ukrohit.playground.reactive.common.Utils;

import reactor.core.publisher.Flux;
import reactor.test.StepVerifier;

public class Lec05AssertNextTest {

    private static final Logger logger = LoggerFactory.getLogger(Lec05AssertNextTest.class);

    private record Book(int id, String name) {
    }

    private Flux<Book> getBooks() {
        return Flux.range(1, 10)
                .map(i -> new Book(i, Utils.faker().book().title())).doOnNext(book -> logger.info("Book: {}", book));
    }

    @Test
    public void testBooks() {

        // Example of using StepVerifier for testing
        StepVerifier.create(getBooks())
                .assertNext(b -> Assertions.assertTrue(b.id() == 1))
                .thenConsumeWhile(b -> Objects.nonNull(b.name()) && b.name().length() > 0)
                .verifyComplete();

    }

}
