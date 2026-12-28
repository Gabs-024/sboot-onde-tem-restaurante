package com.fiap.ondetemrestaurante.exception;

public class InvalidCredentialsException extends RuntimeException {

    public InvalidCredentialsException() {
        super("Login e/ou senha inválidos");
    }
}