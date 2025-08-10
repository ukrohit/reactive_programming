package com.ukrohit.playground.reactive.sec02;

import com.ukrohit.playground.reactive.client.ExternalServiceClient;
import com.ukrohit.playground.reactive.common.Utils;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;

public class Lec11NonBlockingIO {

    public static final Logger logger= LoggerFactory.getLogger(Lec11NonBlockingIO.class);
    public static void main(String[] args) {
        ExternalServiceClient serviceClient = new ExternalServiceClient();

        logger.info("Starting");

        for (int i = 0; i < 5; i++) {
            serviceClient.getProductName(1)
                    .subscribe(Utils.subscriber());
        }

        Utils.sleep(2);

    }
}
