package com.ukrohit.playground.reactive.sec04;

import com.ukrohit.playground.reactive.common.Utils;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;
import reactor.core.publisher.Flux;

public class Lec06FluxGenerator {
    public static final Logger logger = LoggerFactory.getLogger(Lec06FluxGenerator.class);

    public static void main(String[] args) {

        demo3();
    }

    private static void demo1() {
        Flux.generate(synchronousSink -> {
                    logger.info("invoked:");
                    synchronousSink.next(1);
                    //  synchronousSink.next(2); this will emit only single value again and again
                    //   synchronousSink.complete();

                })
                .take(6)
                .subscribe(Utils.subscriber());
    }

    private static void demo2() {
        Flux.generate(synchronousSink -> {

                    var copuntryName = Utils.faker().country().name();
                    logger.info("invoked country :");
                    synchronousSink.next(copuntryName);
                    //  synchronousSink.next(2); this will emit only single value again and again
                    //   synchronousSink.complete();
                    if (copuntryName.equalsIgnoreCase("canada")) {
                        synchronousSink.complete();
                    }
                })
                .subscribe(Utils.subscriber());
    }

    private static void demo3() {
        Flux.<String>generate(synchronousSink -> {

                    var copuntryName = Utils.faker().country().name();
                    logger.info("invoked country :");
                    synchronousSink.next(copuntryName);
                    //  synchronousSink.next(2); this will emit only single value again and again
                    //   synchronousSink.complete();

                })
                .takeUntil(country -> country.equalsIgnoreCase("canada"))
                .subscribe(Utils.subscriber());
    }
}
