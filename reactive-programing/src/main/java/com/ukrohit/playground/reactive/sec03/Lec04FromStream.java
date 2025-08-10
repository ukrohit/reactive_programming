package com.ukrohit.playground.reactive.sec03;

import com.ukrohit.playground.reactive.common.Utils;
import reactor.core.publisher.Flux;

import java.util.List;
import java.util.stream.IntStream;
import java.util.stream.Stream;

public class Lec04FromStream {

    public static void main(String[] args) {
        List<Integer> integers = List.of(1, 2, 3, 4, 5, 6, 7, 8, 9 );

        Stream<List<Integer>> intStream = Stream.of(integers);

        Flux.fromStream(()->intStream).subscribe(Utils.subscriber("stream"));
        Flux.fromStream(()->intStream).subscribe(Utils.subscriber("stream1"));


    }
}
