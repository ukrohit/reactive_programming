package com.ukrohit.playground.webflux.sec02;

import reactor.core.publisher.Mono;

import java.util.Arrays;
import java.util.List;
import java.util.stream.Collectors;
import java.util.stream.IntStream;

public class MonoJustdemo {

    public static void main(String[] args) {

        Mono.just("");

        Mono.empty();

        int sum = IntStream.rangeClosed(1, 10)
                .parallel()
                .sum();

        int[] arr = {1, 2, 3, 4, 5, 6, 7, 1, 2, 3, 4, 5};

        System.out.println(arr);

        List<Integer> intArray = Arrays.stream(arr).mapToObj(i -> i).distinct().collect(Collectors.toList());

        System.out.println(intArray);

        System.out.println("Sum :" + sum);

    }
}
