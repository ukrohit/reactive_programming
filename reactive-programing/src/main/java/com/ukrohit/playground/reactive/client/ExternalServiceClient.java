package com.ukrohit.playground.reactive.client;

import com.ukrohit.playground.reactive.common.AbstractHttpClient;
import reactor.core.publisher.Mono;

public class ExternalServiceClient extends AbstractHttpClient {

    public Mono<String> getProductName(int productId){
       return this.httpClient.get()
                .uri("/demo01/product/"+productId)
                .responseContent()
                .asString()
               .next();
    };

    /*
    * convert flux to mono we can use the next it will return the mono
    * */

}
