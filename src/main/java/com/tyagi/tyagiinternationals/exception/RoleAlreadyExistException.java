package com.tyagi.tyagiinternationals.exception;

@SuppressWarnings("serial")
public class RoleAlreadyExistException extends RuntimeException {
    public RoleAlreadyExistException(String message) {
        super(message);
    }
}
