package com.ukrohit.playground.reactive.sec13;

import java.util.Collections;
import java.util.HashMap;
import java.util.Map;

public class RateLimiter {

    public static final Map<String,Integer> categoryAttampt= Collections.synchronizedMap(new HashMap<>());

    public static void main(String[] args) {

    }
}
