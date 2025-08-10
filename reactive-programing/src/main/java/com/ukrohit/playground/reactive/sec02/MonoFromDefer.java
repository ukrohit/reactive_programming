package com.ukrohit.playground.reactive.sec02;

import com.ukrohit.playground.reactive.common.Utils;

import java.util.List;

public class MonoFromDefer {

    public static void main(String[] args) {
        List<Integer> list = List.of(1, 2, 3, 4);


    }


    private static int getSum(List<Integer> list) {
        Utils.sleep(3);
        return list.stream().mapToInt(a -> a).sum();
    }
}
