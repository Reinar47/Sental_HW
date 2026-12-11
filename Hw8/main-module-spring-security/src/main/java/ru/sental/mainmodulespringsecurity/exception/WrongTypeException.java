package ru.sental.mainmodulespringsecurity.exception;

import lombok.Getter;

@Getter
public class WrongTypeException extends RuntimeException {

    public WrongTypeException(String message) {
        super(message);
    }
}
