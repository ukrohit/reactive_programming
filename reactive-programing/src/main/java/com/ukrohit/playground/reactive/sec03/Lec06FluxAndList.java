package com.ukrohit.playground.reactive.sec03;

import com.ukrohit.playground.reactive.common.Utils;
import com.ukrohit.playground.reactive.sec03.helper.Generator;
import reactor.core.publisher.Flux;

import java.util.List;

public class Lec06FluxAndList {

    public static void main(String[] args) {

        List<String> names = Generator.nameFromList();

        System.out.println(names);

        Flux<String> namesFromFlux = Generator.nameFromFlux();
        namesFromFlux.subscribe(Utils.subscriber());

    }
}
