package com.ukrohit.playground.reactive.sec04;

import com.ukrohit.playground.reactive.common.Utils;
import com.ukrohit.playground.reactive.sec04.helper.NameGenerator;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;
import reactor.core.publisher.Flux;

import java.util.ArrayList;

public class Lec03FluxSinkThreadSafety {

    private static final Logger logger= LoggerFactory.getLogger(Lec03FluxSinkThreadSafety.class);

    public static void main(String[] args) {

        for (int i = 0; i < 7; i++) {
            demo2();
        }


    }

    private static void demo1()
    {
        var list=new ArrayList<Integer>();

        Runnable runnable=()->{
            for (int i = 0; i < 1000; i++) {
                list.add(i);

            }
        };

        for (int i = 0; i < 10; i++) {
            Thread t=new Thread(runnable);
            t.start();
        }
        Utils.sleep(3);

        logger.info("List size :{}", list.size());
    }

    private static void demo2()
    {

        var list=new ArrayList<String>();
        NameGenerator nameGenerator = new NameGenerator();
        Flux<String> stringFlux = Flux.create(nameGenerator);
        stringFlux.subscribe(list::add);

        Runnable runnable=()->{
            for (int i = 0; i < 1000; i++) {
            nameGenerator.generate();

            }
        };

        for (int i = 0; i < 10; i++) {
            Thread t=new Thread(runnable);
            t.start();
        }
        Utils.sleep(3);

        logger.info("List size :{}", list.size());
    }
}
