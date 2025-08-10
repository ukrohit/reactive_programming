package com.ukrohit.playground.reactive;

public class Sec08 {

    public static void main(String[] args) {

        new Thread(()->{
            for (int i = 1; i <=26; i++) {

                try {
                    Thread.sleep(1);
                } catch (InterruptedException e) {
                    throw new RuntimeException(e);
                }

                System.out.print (i +"-"+  (char) (i + 64) +",") ;

            }
        }).start();


    }
}
