package com.ukrohit.playground.reactive.sec05;

import com.ukrohit.playground.reactive.common.Utils;
import reactor.core.publisher.Flux;

import java.time.Duration;

public class Lec09TimeOut {

    public static void main(String[] args) {
// in casse we are not able to get the response from one service with in 2 sec then in this case we will call the fall back service
        getProduct()
                .timeout(Duration.ofSeconds(2), fallBack())
                .subscribe(Utils.subscriber());

        Utils.sleep(10);
    }

    private static Flux<String> getProduct() {
        return Flux.range(1, 10)
                .map(i -> Utils.faker().commerce().productName())
                .delayElements(Duration.ofSeconds(3));
    }

    private static Flux<String> fallBack() {
        return Flux.range(1, 10)
                .map(i -> Utils.faker().commerce().productName())
                .delayElements(Duration.ofSeconds(3));
    }
}
