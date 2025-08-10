package com.ukrohit.playground.reactive.sec05;

import com.ukrohit.playground.reactive.common.Utils;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;
import reactor.core.publisher.Flux;

// halde use as filter +map

/*
* 1-> -2
* 7 -> error
* 4 -> do not send
* everything elese
* */

public class Lec01Handle {

    public static final Logger logger= LoggerFactory.getLogger(Lec01Handle.class);

    public static void main(String[] args) {

        Flux.range(1, 10)
                .handle((item,synchronousSink)->{
                     switch (item)
                     {
                         case 1-> synchronousSink.next(-1);
                         case 2 -> {}
                         case 7 ->synchronousSink.error(new RuntimeException());
                         case 6-> synchronousSink.next(-2);
                         default-> synchronousSink.next(item);
                     }

                })
                .cast(Integer.class)
                .subscribe(Utils.subscriber());
    }
}
