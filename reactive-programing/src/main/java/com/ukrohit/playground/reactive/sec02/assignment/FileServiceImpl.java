package com.ukrohit.playground.reactive.sec02.assignment;

import org.slf4j.Logger;
import org.slf4j.LoggerFactory;
import reactor.core.publisher.Mono;

import java.io.IOException;
import java.nio.file.Files;
import java.nio.file.Path;


public class FileServiceImpl implements FileService {
    public static final Logger logger= LoggerFactory.getLogger(FileServiceImpl.class);
    public static final Path PATH= Path.of("src/main/resources/sec02");

    @Override
    public Mono<String> read(String fileName) {
        return Mono.fromCallable(()->Files.readString(PATH.resolve(fileName)));
    }

    @Override
    public Mono<Void> write(String filename, String content) {

        return Mono.fromRunnable(()->writeToFile(filename,content));
    }

    @Override
    public Mono<Void> delete(String fileName) {
        return Mono.fromRunnable(()->deleteFile(fileName));
    }

    private void writeToFile(String fileName,String content)  {

        try {
            Files.writeString(PATH.resolve(fileName),content);
        } catch (IOException e) {
            throw new RuntimeException(e);
        }
    };

    private void deleteFile(String fileName)  {

        try {
            Files.delete(PATH.resolve(fileName));
        } catch (IOException e) {
            throw new RuntimeException(e);
        }
    }
}
