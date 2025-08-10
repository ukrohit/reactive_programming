package com.ukrohit.playground.reactive.sec03.helper;

import com.ukrohit.playground.reactive.common.Utils;
import reactor.core.publisher.Flux;

import java.util.ArrayList;
import java.util.List;
import java.util.stream.IntStream;

public class Generator {

    public static Flux<String> nameFromFlux()
    {
        return Flux.range(1,10)
                .map(i->nameGenerator());
    }

    public static List<String> nameFromList()
    {
        return IntStream.range(1,10)
                .mapToObj(i->nameGenerator())
                .toList();
    }


    private static String nameGenerator()
    {
        Utils.sleep(1);
        return Utils.faker().name().name();
    }
}
