package dev.flavio.desafio_full_stack_senior.exceptions;

public class BussinessException extends RuntimeException {
    public BussinessException(String message) {
        super(message);
    }

    public BussinessException(String message, Throwable cause) {
        super(message, cause);
    }
}
