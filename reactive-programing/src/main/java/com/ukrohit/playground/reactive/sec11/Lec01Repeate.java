package com.ukrohit.playground.reactive.sec11;

import com.ukrohit.playground.reactive.common.Utils;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;
import reactor.core.publisher.Mono;

public class Lec01Repeate {
    public static final Logger logger = LoggerFactory.getLogger(Lec01Repeate.class);

    public static void main(String[] args) {

        Mono<String> stringMono = Mono
                .fromSupplier(() -> Utils.faker().country().name());

        stringMono

                .repeat()
                .takeUntil(c->c.equalsIgnoreCase("canada"))
                .subscribe(Utils.subscriber("Sub1"));
        stringMono
                .subscribe(Utils.subscriber("Sub2"));

        Utils.sleep(5);
// repeate when
        // repeateWhen
        //
    }
}
