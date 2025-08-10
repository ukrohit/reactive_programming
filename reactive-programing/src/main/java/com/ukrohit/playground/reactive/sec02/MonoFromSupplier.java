package com.ukrohit.playground.reactive.sec02;

import com.ukrohit.playground.reactive.common.Utils;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;
import reactor.core.publisher.Mono;

import java.util.List;


public class MonoFromSupplier {

    public static final Logger logger = LoggerFactory.getLogger(MonoFromSupplier.class);

    public static void main(String[] args) {
        List<Integer> list = List.of(1, 2, 3, 4);

        Mono<Integer> justMomno =Mono.just(getSum(list));
        Mono<Integer> integerMono = Mono.fromSupplier(() -> getSum(list));
        integerMono.subscribe(Utils.subscriber());


    }

    private static int getSum(List<Integer> list) {
        return list.stream().mapToInt(a -> a).sum();
    }
}
