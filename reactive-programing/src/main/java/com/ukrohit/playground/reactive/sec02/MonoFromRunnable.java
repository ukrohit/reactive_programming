package com.ukrohit.playground.reactive.sec02;

import com.ukrohit.playground.reactive.common.Utils;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;
import reactor.core.publisher.Mono;

public class MonoFromRunnable {

    public static final Logger logger = LoggerFactory.getLogger(MonoFromRunnable.class);

    public static void main(String[] args) {

        productName(1).
                subscribe(Utils.subscriber());
    }

    private static Mono<String> productName(int productId) {
        if (productId == 1)
            return Mono.fromSupplier(() -> Utils.faker().commerce().productName());
        return Mono.fromRunnable(() -> notifyBusiness(productId));
    }

    private static void notifyBusiness(int productId) {
        logger.info("notify to the business productid {}", productId);
    }

}

