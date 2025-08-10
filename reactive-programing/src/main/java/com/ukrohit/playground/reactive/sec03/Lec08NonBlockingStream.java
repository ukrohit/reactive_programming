package com.ukrohit.playground.reactive.sec03;

import com.ukrohit.playground.reactive.common.Utils;
import com.ukrohit.playground.reactive.sec03.client.ExternalServiceClient;

public class Lec08NonBlockingStream {

    public static void main(String[] args) {

        var client = new ExternalServiceClient();
        client.getName().subscribe(Utils.subscriber());

        Utils.sleep(5);
    }
}
