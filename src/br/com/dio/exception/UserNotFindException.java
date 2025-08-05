package br.com.dio.exception;

public class UserNotFindException extends RuntimeException {

    public UserNotFindException(final String message) {
        super(message);
    }
}
