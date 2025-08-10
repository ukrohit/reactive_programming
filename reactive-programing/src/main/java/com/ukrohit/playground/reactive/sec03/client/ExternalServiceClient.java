package com.ukrohit.playground.reactive.sec03.client;

import com.ukrohit.playground.reactive.common.AbstractHttpClient;
import reactor.core.publisher.Flux;
import reactor.core.publisher.Mono;

public class ExternalServiceClient extends AbstractHttpClient {

    public  Flux<String> getName(){
       return this.httpClient.get()
                .uri("/demo02/name/stream")
                .responseContent()
                .asString();
    };

    public Flux<Integer> getPriceChange(){
        return this.httpClient.get()
                .uri("/demo02/stock/stream")
                .responseContent()
                .asString()
                .map(Integer::parseInt);
    };

    /*
    * convert flux to mono we can use the next it will return the mono
    * */

}
