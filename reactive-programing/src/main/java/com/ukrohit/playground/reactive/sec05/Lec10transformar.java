package com.ukrohit.playground.reactive.sec05;

import com.ukrohit.playground.reactive.common.Utils;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;
import reactor.core.publisher.Flux;

import java.util.function.UnaryOperator;

public class Lec10transformar {
    public static final Logger logger = LoggerFactory.getLogger(Lec10transformar.class);

    public static void main(String[] args) {

        /*getCustomer()
                .doOnNext(customner -> logger.info("received: {}", customner))
                .doOnError(e -> logger.error("Error :{}", e))
                .doOnComplete(() -> logger.info("Completed "))
                .subscribe();
        getProduct()
                .doOnNext(product -> logger.info("received: {}", product))
                .doOnError(e -> logger.error("Error :{}", e))
                .doOnComplete(() -> logger.info("Completed "))
                .subscribe();
*/

        getCustomer()
                .transform(logger())
                .subscribe();

        getProduct()
                .transform(logger())
                .subscribe();
    }

    private static Flux<Customer> getCustomer() {
        return Flux.range(1, 4)
                .map(i -> new Customer(i, Utils.faker().name().firstName()));


    }

    private static Flux<Product> getProduct() {
        return Flux.range(1, 6)
                .map(i -> new Product(Utils.faker().commerce().productName(), i, i + 10));


    }

    private static <T> UnaryOperator<Flux<T>> logger()
    {
        return  flux -> flux.doOnNext(customner -> logger.info("received: {}", customner))
                .doOnError(e -> logger.error("Error :{}", e))
                .doOnComplete(() -> logger.info("Completed "));
    }


    record Customer(int id, String name) {
    }

    record Product(String name, int price, int quantity) {
    }


}
