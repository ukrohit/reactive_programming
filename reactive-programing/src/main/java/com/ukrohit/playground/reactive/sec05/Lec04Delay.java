package com.ukrohit.playground.reactive.sec05;

import com.ukrohit.playground.reactive.common.Utils;
import reactor.core.publisher.Flux;

import java.io.Flushable;
import java.time.Duration;

public class Lec04Delay {

    public static void main(String[] args) {
        Flux.range(1,10)
                .log()
                .delayElements(Duration.ofSeconds(1))
                .subscribe(Utils.subscriber());

        // Delay will request only for 1 item at a time not all the iteam
        // it is not storing all the item in memory
        Utils.sleep(12);
    }
}