package com.ukrohit.playground.webflux.sec02;

import org.slf4j.Logger;
import org.slf4j.LoggerFactory;

import java.util.stream.Stream;

public class lac01LazyStream {

    public static final Logger logger= LoggerFactory.getLogger(lac01LazyStream.class);

    public static void main(String[] args) {

        Stream.of(1)
                .peek(t->logger.info("received : {}",t))
                .toList();

    }
}
