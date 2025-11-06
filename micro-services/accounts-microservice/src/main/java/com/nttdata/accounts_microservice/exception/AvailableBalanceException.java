package com.nttdata.accounts_microservice.exception;

public class AvailableBalanceException extends RuntimeException {
    public AvailableBalanceException() {
        super("Saldo no disponible");
    }
}
