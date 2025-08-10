package com.ukrohit.tests;

import org.junit.jupiter.api.Test;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;
import reactor.core.publisher.Mono;
import reactor.test.StepVerifier;
import reactor.test.StepVerifierOptions;
import reactor.util.context.Context;

public class Lec08ContextTest {

    public static final Logger logger = LoggerFactory.getLogger(Lec08ContextTest.class);

    private Mono<String> getWelcome()
    {
        return Mono.deferContextual(ctx->{
            if(ctx.hasKey("User"))
                return Mono.just("Welcome : "+ctx.get("User"));
            return Mono.error(new RuntimeException("err"));
        });

    }

    @Test
    public void test()
    {
        StepVerifierOptions options = StepVerifierOptions.create().withInitialContext(Context.of("User", "Umesh"));

        StepVerifier.create(getWelcome(),options)
                .expectNext("Welcome : Umesh")
                .expectComplete()
                .verify();

    }

    @Test
    public void test1()
    {
        StepVerifierOptions options = StepVerifierOptions.create().withInitialContext(Context.of("User1", "Umesh"));

        StepVerifier.create(getWelcome(),options)
                .expectError(RuntimeException.class)
                .verify();

    }
}
