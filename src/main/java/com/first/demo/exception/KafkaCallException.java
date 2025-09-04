package com.first.demo.exception;

public class KafkaCallException extends RuntimeException {
    public KafkaCallException(String message) {
        super(message);
    }
}
