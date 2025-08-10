package com.ukrohit.playground.reactive.common;

import reactor.netty.http.client.HttpClient;
import reactor.netty.resources.LoopResources;

public abstract class AbstractHttpClient {

    public static final String BASE_URL="http://localhost:9898";

    protected final HttpClient httpClient;

    public AbstractHttpClient() {

        LoopResources ukrohit = LoopResources.create("ukrohit", 1, true);

        this.httpClient = HttpClient
                .create()
                .runOn(ukrohit)
                .baseUrl(BASE_URL);


    }
}
