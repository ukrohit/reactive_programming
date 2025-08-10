package com.ukrohit.playground.reactive.sec03;

import com.ukrohit.playground.reactive.common.Utils;
import reactor.core.publisher.Flux;

import java.util.Arrays;
import java.util.List;

public class Lec03FromIterableOrArray {

    public static void main(String[] args) {

        List<Integer> integers = List.of(1, 2, 3, 4, 5, 6, 7, 8, 9 );
        Flux<Integer> integerFlux = Flux.fromIterable(integers);
        integerFlux
                .filter(i->i%2==0)
                .log().subscribe(Utils.subscriber("Iterator"));

       Integer[] arr={1,2,3,4,5};
       Flux.fromArray(arr).subscribe(Utils.subscriber("FromArray"));
    }
}
