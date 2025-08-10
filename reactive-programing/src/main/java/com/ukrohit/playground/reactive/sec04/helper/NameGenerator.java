package com.ukrohit.playground.reactive.sec04.helper;

import com.ukrohit.playground.reactive.common.Utils;
import reactor.core.publisher.FluxSink;
import reactor.core.publisher.Sinks;

import java.util.function.Consumer;

public class NameGenerator implements Consumer<FluxSink<String>> {

    private FluxSink<String> sink;
    @Override
    public void accept(FluxSink<String> stringFluxSink) {
        this.sink=stringFluxSink;
    }

    public void generate()
    {
        this.sink.next(Utils.faker().name().name());
    }

}
