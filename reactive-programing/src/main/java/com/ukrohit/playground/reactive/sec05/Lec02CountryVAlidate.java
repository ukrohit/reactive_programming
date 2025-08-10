package com.ukrohit.playground.reactive.sec05;

import com.ukrohit.playground.reactive.common.Utils;
import reactor.core.publisher.Flux;

public class Lec02CountryVAlidate {

    public static void main(String[] args) {

        Flux.generate(synchronousSink ->
        {
            synchronousSink.next(Utils.faker().country().name());
        }).handle((item,sink)->{

            if (item.equals("canada")
            ) {
            sink.complete();
            }

        }).subscribe(Utils.subscriber()); ;
    }
}
