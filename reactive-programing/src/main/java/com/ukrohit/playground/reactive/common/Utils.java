package com.ukrohit.playground.reactive.common;


import net.datafaker.Faker;
import org.reactivestreams.Subscriber;
import reactor.core.publisher.Mono;

public class Utils {

    private static final Faker faker =new Faker();

    public static <T> Subscriber<T> subscriber() {
        return new DefaultSubscriber<T>("");
    }

    public static <T> Subscriber<T> subscriber(String name) {
        return new DefaultSubscriber<T>(name);
    }

    public static void main(String[] args) {
        Mono<Integer> mono = Mono.just(1);

        mono.subscribe(subscriber());
        mono.subscribe(subscriber("subscriber1 "));

    }

    public static Faker faker() {
        return faker;
    }

    public static void sleep(long sec)
    {
        try {
            Thread.sleep(sec*1000);
        } catch (InterruptedException e) {
            throw new RuntimeException(e);
        }
    }
}
