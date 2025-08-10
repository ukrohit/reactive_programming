package com.ukrohit.playground.reactive.sec04;

import com.ukrohit.playground.reactive.common.Utils;
import com.ukrohit.playground.reactive.sec04.helper.NameGenerator;
import reactor.core.publisher.Flux;

public class Lec02FluxCreateRefector {

    public static void main(String[] args) {

        NameGenerator nameGenerator = new NameGenerator();
        Flux.create(nameGenerator).subscribe(Utils.subscriber());

        for (int i = 0; i < 10; i++) {
            nameGenerator.generate();
        }

    }
}
