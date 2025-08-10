package com.ukrohit.playground.reactive.sec03;

import com.ukrohit.playground.reactive.common.Utils;
import reactor.core.publisher.Flux;

public class Lec0FluxRenge {

    public static void main(String[] args) {
        Flux.range(1,10)
                .log("rangeToMap")
                .map(i->i*2)
                .log("mapTosubscriber")
                .subscribe(Utils.subscriber("Sub1"));
    }

}
