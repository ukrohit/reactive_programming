package com.ukrohit.playground.reactive.sec13;

import com.ukrohit.playground.reactive.common.Utils;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;
import reactor.core.publisher.Mono;
import reactor.util.context.Context;

public class Lec01Context {

    public static final Logger logger= LoggerFactory.getLogger(Lec01Context.class);
    public static void main(String[] args) {
        getWelcome()
                .contextWrite(Context.of("a","b"))

                .contextWrite(Context.of("user","UmeshR"))
                .subscribe(Utils.subscriber());

    }

    private static Mono<String> getWelcome()
    {
      return  Mono.deferContextual(ctx->{

          if(ctx.hasKey("user"))
          {
              logger.info("context:{}",ctx);
              return Mono.fromSupplier(()->"Welcome users "+ ctx.get("user").toString());
          }
          return Mono.error(new RuntimeException("Unauthorised"));


        });

    }
}
