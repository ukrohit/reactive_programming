package com.ukrohit.playground.reactive.sec04;

import com.ukrohit.playground.reactive.common.Utils;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;
import reactor.core.publisher.Flux;

public class Lec08FluexWithState {

    public static final Logger logger = LoggerFactory.getLogger(Lec08FluexWithState.class);

    public static void main(String[] args) {


        Flux.generate(() -> 0, (counter, synchronousSink) -> {
            counter++;
            var copuntryName = Utils.faker().country().name();
            logger.info("invoked country :");
            logger.info("counter :{}", counter);
            synchronousSink.next(copuntryName);
            if (counter == 10 || copuntryName.equalsIgnoreCase("canada")) {
                synchronousSink.complete();
            }
            return counter;

        }).subscribe(Utils.subscriber());

       /* AtomicInteger count = new AtomicInteger(0);
        Flux.generate(synchronousSink -> {
                    count.getAndSet(count.get() + 1);
                    var copuntryName = Utils.faker().country().name();
                    logger.info("invoked country :");
                    synchronousSink.next(copuntryName);
                    if (count.get() == 10 || copuntryName.equalsIgnoreCase("canada")) {
                        synchronousSink.complete();
                    }
                })
                .subscribe(Utils.subscriber());
*/
    }
}
