package com.ukrohit.playground.reactive.sec03.assignment;

import com.ukrohit.playground.reactive.common.Utils;
import com.ukrohit.playground.reactive.sec03.client.ExternalServiceClient;

public class Lec12Assignment {

    public static void main(String[] args) {
        var client = new ExternalServiceClient();
        var subscriber = new StockPriceObserver();

        client.getPriceChange().subscribe(subscriber);

        Utils.sleep(20);
    }
}
