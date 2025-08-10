package com.ukrohit.playground.reactive.sec02.assignment;

import reactor.core.publisher.Mono;

public interface FileService {

    public Mono<String> read(String fileName);

    public Mono<Void> write(String filename, String content);

    public Mono<Void> delete(String fileName);
}
