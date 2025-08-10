package com.ukrohit.playground.reactive.sec02;

import com.ukrohit.playground.reactive.common.Utils;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;
import reactor.core.publisher.Mono;

import java.util.List;


public class MonoFromCallable {

    public static final Logger logger = LoggerFactory.getLogger(MonoFromCallable.class);

    public static void main(String[] args) {
        List<Integer> list = List.of(1, 2, 3, 4);

        Mono.fromSupplier(()-> {
                    try {
                        return getSum(list);
                    } catch (Exception e) {
                        throw new RuntimeException(e);
                    }
                })
                .subscribe(Utils.subscriber());


        Mono<Integer> integerMono = Mono.fromCallable(() -> getSum(list));
        integerMono.subscribe(Utils.subscriber());

        
    }

    private static int getSum(List<Integer> list) throws Exception {
        return list.stream().mapToInt(a -> a).sum();
    }
}
